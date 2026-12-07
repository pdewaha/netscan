////////////////////////////////////////////////////////////////////////
// This is the server file						                   			 //
//																							 //
//  Description:                                                      //
//		This is the main part of netscan, handling all the server stuff //
//                                                                    //
// (C) Patric de Waha                                                 //
// Date: 20/09/1998                                                   //
// Time: 4:44 pm                                                      //
//                                                                    //
////////////////////////////////////////////////////////////////////////


#define server_cpp

#include <nshead.h>



///////////////////////////////////////////////
// server_class()
server_class::server_class()	{
	CChannel=new socketsrv_class(CPORT,TEXT);
	DChannel=new socketsrv_class(DPORT,TEXT);
	JobFinished=FALSE;
	JobRunning=FALSE;
	JobLeeched=TRUE;
}

///////////////////////////////////////////////
// void static sig_Childwantstogiveup(int)

void static sig_Childwantstogiveup	(int)	{
	int I = 0;
	int Status;
	pid_t Child;
	Child=wait(&Status);
	if (signal(SIGUSR1, sig_Childwantstogiveup) == SIG_ERR)	{
		Printlog("Error couldn't link the server signalhandler");
		exit(1);
	}
	Server.Job->loadDatabase();
	Server.JobFinished=TRUE;
	Server.JobRunning=FALSE;
	Server.JobLeeched=FALSE;
}


///////////////////////////////////////////////
// int Work(BOOL pEnable)
int server_class::Work(BOOL pEnable)	{
	if (signal(SIGUSR1, sig_Childwantstogiveup) == SIG_ERR)	{
		Printlog("Error couldn't link the server signalhandler");
		exit(1);
	}
	if (pEnable==TRUE)	Catch();
	if (Shutdown==TRUE)	return _NOERROR;

}

///////////////////////////////////////////////
// int Catch()
int server_class::Catch()	{
		CChannel->Init();
		CChannel->Listen();
		DChannel->Init();
  		DChannel->Listen();
		Shutdown=FALSE;
		while (Shutdown==FALSE)	{
			if (CChannel->Wait()==_NOERROR)	Talk();
			if (EventHandler.eventsenabled==TRUE)	EventHandler.pollEvents();
			sleep(1);
		}
}


///////////////////////////////////////////////
// int Talk()
int server_class::Talk()	{
		int I;
		eventdescription * Ev;
		scanjob Scanmode;
		int Result;
		host_class * th;
		long * TempBuffer=NULL;
		char Temp[99];
		char * Password;
		BOOL QUIT=FALSE;
		BOOL HOPE=TRUE;
		int Trys;
		int Jobstatus;
		int What;
		pid_t Child;
		Job=NULL;

		sprintf((char *) &Temp,"%s %s","Welcome",Tcpip.getipstrbyip(CChannel->getremotehost()));
		CChannel->writeln("Netscan backend Ver 1.0");
		CChannel->writeln("report bugs to patric@tauworks.org\n");
		CChannel->writeln((char *) &Temp);
		Printlog((char *) &Temp);
		CChannel->write("Password: ",10);
		Password=CChannel->Wreadln();
		if (strcmp(PASSWORD,Password))	{
			CChannel->writeln("ACCESS DENIED\n");
			CChannel->Close();
			setError("Wrong password");
			return _ERROR;
		}
		CChannel->writeln("ACCESS GRANTED");
		while (QUIT==FALSE)	{
			Temp[0]=0;
			while ((CChannel->Connected()==TRUE) && (CChannel->Waiting()==FALSE)) { }
			if ((DChannel->Connected()==FALSE) && (DChannel->Connection==TRUE))	DChannel->Close();
			if (CChannel->Connected()==FALSE)	{
				if (DChannel->Connected()==TRUE) DChannel->Close();
				QUIT=TRUE;
			}	else	{
			strcpy((char *) &Temp, CChannel->readln());


			if (!strcmp((char *) &Temp,DLG_SCAN))	{
							  CChannel->write("Enter start ip in xxx.xxx.xxx.xxx format: ");
							  strcpy((char *) &Scanmode.Start, CChannel->Wreadln());
							  CChannel->write("Enter stop ip in xxx.xxx.xxx.xxx format: ");
							  strcpy((char *) &Scanmode.Stop, CChannel->Wreadln());
							  CChannel->write("Should I lookup hostname? :");
							  if (!strcmp(CChannel->Wreadln(),"YES"))
										Scanmode.Mode.Hostname=TRUE;
							  else
										Scanmode.Mode.Hostname=FALSE;
							  CChannel->write("Should I check if host is reachable? :");
							  if (!strcmp(CChannel->Wreadln(),"YES"))
										Scanmode.Mode.Reachable=TRUE;
							  else
										Scanmode.Mode.Reachable=FALSE;
							  CChannel->write("Should I check for trusts? :");
							  if (!strcmp(CChannel->Wreadln(),"YES"))
										Scanmode.Mode.Trusts=TRUE;
							  else
										Scanmode.Mode.Trusts=FALSE;
							  CChannel->write("Should I scan ports? :");
							  if (!strcmp(CChannel->Wreadln(),"YES"))	{
										Scanmode.Mode.Ports=TRUE;
										Scanmode.Mode.AllPorts=FALSE;
										TempBuffer=(long *)calloc(10000,sizeof(long));
										Scanmode.Mode.cPorts=0;
										while (1)	{
											CChannel->write("TRANSMIT LINE per LINE the portnumbers ending with END! :");
											strcpy((char *) &Temp, CChannel->Wreadln());
											if (!strcmp((char *)&Temp,"END"))
												break;
											else	{
												sscanf((char *) &Temp, "%ld",(int *)&TempBuffer[Scanmode.Mode.cPorts]);
												Scanmode.Mode.cPorts+=1;
											}
										}
										if(Scanmode.Mode.Portlist!=0)	{
												Scanmode.Mode.Portlist=(long *)calloc(Scanmode.Mode.cPorts+1,sizeof(long));
												bcopy(TempBuffer,Scanmode.Mode.Portlist, sizeof(int)*Scanmode.Mode.cPorts);
										}
										free(TempBuffer);
							  }	else	Scanmode.Mode.Ports=FALSE;
										Job= new job_class(Scanmode);
										CChannel->writeln("Job allocated");
			}

			if (!strcmp((char *) &Temp,DLG_START))	{
							  if (Job->Work()==_ERROR)	{
										CChannel->writeln(Job->getError());
							  }
							  CChannel->writeln("Starting job.. (forking)");
							  JobFinished=FALSE;
							  JobRunning=TRUE;
			}

			if (!strcmp((char *) &Temp,DLG_QUIT))	{
							  CChannel->writeln("ciao!");
							  if (DChannel->Connected()==TRUE) DChannel->Close();
							  CChannel->Close();
							  QUIT=TRUE;
			}

			if (!strcmp((char *) &Temp,DLG_ABORT))	{
							  if (JobRunning==FALSE)
										CChannel->writeln("There is no job");
							  else	{	CChannel->writeln("!!!ABORTING SCAN!!!");
											Child=Job->getPid();
											kill (Child,SIGUSR1);
											waitpid(Child,&Jobstatus,0);
											delete Job;
											Job=NULL;
											CChannel->writeln("JOB successfully stopped");
											JobRunning=FALSE;
							  }
			}

			if (!strcmp((char *) &Temp,DLG_PID))		{
							  sprintf((char *) &Temp,"%d",getpid());
							  CChannel->writeln((char *) &Temp);
			}

			if (!strcmp((char *) &Temp,DLG_JOBPID))	{
							  if (Job!=NULL)	{
										sprintf((char *) &Temp,"%d", Job->getPid());
										CChannel->writeln((char *) &Temp);
							  }	else	{
										CChannel->writeln("No such job");
							  }
			}

			if (!strcmp((char *) &Temp,DLG_PING))		{ 	CChannel->writeln("PONG");	}

			if (!strcmp((char *) &Temp,DLG_DCHRQST))	{
							  CChannel->writeln("DATA CHANNEL WAITING");
							  CChannel->flush();
							  Trys=0;
							  do {	Trys+=1;
										sleep(1);
										Result=DChannel->Wait();
							  } while((Trys < 7) && (Result == _ERROR));
							  if (Result==_ERROR)
										CChannel->writeln("Socket couldn't be connected");
							  if (Result==_NOERROR)
										CChannel->writeln("Socket connected");
			}

			if (!strcmp((char *) &Temp,DLG_HALT))		{
								CChannel->writeln("Ok.");
								CChannel->writeln("ciao!");
								if (DChannel->Connected()==TRUE)	DChannel->Close();
								CChannel->Close();
								QUIT=TRUE;
								Shutdown=TRUE;
			}

			if (!strcmp((char *) &Temp,DLG_DISCDCH))		{
								if (DChannel->Connected()==TRUE)	{
										CChannel->writeln("OK");
										DChannel->Close();
								}	else	{
										CChannel->writeln("NOT CONNECTED");
								}
			}

			if (!strcmp((char *) &Temp,DLG_JOBFIN))		{
								 if (JobFinished==TRUE)	{
										CChannel->writeln("YES");
								 } else	{
										CChannel->writeln("NO");
								 }
			}

			if (!strcmp((char *) &Temp,DLG_SENDHOST))		{
								 if (DChannel->Connected()==TRUE)	{
										if ((th=Job->getNextHost())==NULL)	{
											CChannel->writeln("REACHED END");
											JobLeeched=TRUE;
											JobRunning=FALSE;
										}	else	{
											CChannel->writeln("OK");
											th->AppendToFile(DChannel->getFile());
											DChannel->flush();
										}
								 }	else	{
										CChannel->writeln("DATACHANNEL NOT CONNECTED");
								}
			}

			if (!strcmp((char *) &Temp,DLG_JOBACT))		{
								 if (JobRunning==TRUE)	{
										CChannel->writeln("YES");
								 }	else	{
										CChannel->writeln("NO");
								 }
			}

			if (!strcmp((char *) &Temp,DLG_JOBDOWN))		{
								 if (JobLeeched==TRUE)	{
										CChannel->writeln("YES");
								 }	else	{
										CChannel->writeln("NO");
								 }
			}

			if (!strcmp((char *) &Temp,DLG_GETEVENTS))	{
								 if (EventHandler.eventsenabled==TRUE)	{
										CChannel->writeln("OK");
										for (I=0;I<(EventHandler.getAmountofevents()-1);I++)
											CChannel->writeln((char *)EventHandler.getEvent(I));
										CChannel->writeln("END");
								}	else	{
										CChannel->writeln("EVENTS NOT ALLOWED");
								}
			}

			if (!strcmp((char *) &Temp,DLG_MNTEVENT))	{
								 if (EventHandler.eventsenabled==TRUE)	{
										CChannel->writeln("OK");
										int Hour, Minute, Month, Day, Event;
										ipstr Destination;
										CChannel->write("Enter destination machine in xxx.xxx.xxx.xxx format: ");
										strcpy((char *) &Destination, CChannel->Wreadln());
										CChannel->write("Enter event number to mount: ");
										sscanf(CChannel->Wreadln(),"%d\n",&Event);
										CChannel->write("Enter the month in which the event should take place: ");
										sscanf(CChannel->Wreadln(),"%d\n",&Month);
										CChannel->write("Enter the day in which the event should take place: ");
										sscanf(CChannel->Wreadln(),"%d\n",&Day);
										CChannel->write("Enter the hour the event should take place: ");
										sscanf(CChannel->Wreadln(),"%d\n",&Hour);
										CChannel->write("Enter the minute the event should take place: ");
										sscanf(CChannel->Wreadln(),"%d\n",&Minute);
										if (EventHandler.mountEvent((ipstr*)&Destination,Event,Month,Day,Hour,Minute)==_NOERROR) {
											CChannel->writeln("SUCCESS");
										}	else	{
											CChannel->writeln("ERROR WHILE MOUNTING");
										}
									}	else	{	CChannel->writeln("EVENTS NOT ALLOWED");	}
			}

			if (!strcmp((char *) &Temp,DLG_RUNEVENTS))	{
									if (EventHandler.eventsenabled==TRUE)	{
										CChannel->writeln("OK");
										EventHandler.reQuery();
										while ((Ev=EventHandler.getNextEvent())!=NULL)	{	CChannel->writeln((char *)Ev);	}
										CChannel->writeln("END");
									}	else	{
										CChannel->writeln("EVENTS NOT ALLOWED");
									}
			}

			if (!strcmp((char *) &Temp,DLG_DELEVENT))	{
									CChannel->write("Which: ");
									sscanf(CChannel->Wreadln(),"%d\n",&What);
									if (EventHandler.deleteEvent(What)==_NOERROR)	{
										  CChannel->writeln("DELETED");
									}	else	{
										  CChannel->writeln("FAILED");
									}
			}




			}
		}
}

