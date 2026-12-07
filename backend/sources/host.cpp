////////////////////////////////////////////////////////////////////////
// This is the host file						                   			 //
//																							 //
//  Description:                                                      //
//		Describes an internet host					  								 //
//                                                                    //
// (C) Patric de Waha                                                 //
// Date: 20/09/1998                                                   //
// Time: 4:44 pm                                                      //
//                                                                    //
////////////////////////////////////////////////////////////////////////


#define host_cpp

#include <nshead.h>

////////////////////////////////////////////////
// host_class(scanjob pScanmode, ip pIp)
host_class::host_class(scanjob pScanmode, ip pIp)	{
	long J, I;
	hname * TempName;
	ipstr * TempIpstr;
	socketif_class * Tester= new socketif_class(pIp,0,TEXT);
	memset(this,0,sizeof(host_class));
	Ip=pIp;
	strcpy(Ipstr,(char *)Tcpip.getipstrbyip(pIp));

	if ((pScanmode.Mode.Hostname==TRUE))	{
		if((TempName=(hname *)Tcpip.getnamebyip(pIp))==NULL)	{
			strcpy(HostName,"(no DNS entry)");
		}	else	{
			strcpy(HostName,(char *) TempName);
		}
	}

	if ((pScanmode.Mode.Reachable==TRUE) || (pScanmode.Mode.Trusts==TRUE))	{
		Reachable=Tcpip.ping(pIp);
	}

	if (pScanmode.Mode.Ports==TRUE)		{
		if (pScanmode.Mode.cPorts>0)	{
			PortList=new long[pScanmode.Mode.cPorts];
			for (cPorts=0,I=0;I<pScanmode.Mode.cPorts;I++)	{
				Tester->setport(pScanmode.Mode.Portlist[I]);
				if (Tester->Connect()==_NOERROR)	{
					PortList[cPorts++]=pScanmode.Mode.Portlist[I];
					Tester->Close();
				}
			}
		}
	}

	Tester->setport(23);
	if (Tester->Connect()==_NOERROR)	{
		strcpy((char *)&ProbableOs,"UNIX");
		Tester->Close();
	}	else	{
		strcpy((char *)&ProbableOs,"WINDOWS");
	}

	if ((pScanmode.Mode.Trusts==TRUE) && (Reachable==TRUE))		{
		int Test;
		FILE * fp;
		char TempString[2*MAXHNAMELEN];
		exportitem TempExport;
		cTrusts=0;
		Tester->setport(111);
		if (Tester->Connect()==_NOERROR)	{
      Tester->Close();
		sprintf((char *)&TempString,"showmount -e %s > rpc.results",inet_ntoa(pIp));
		if ((Test=system(TempString))!=0)	{
			cTrusts=1;
			TrustList=(exportitem *) new exportitem;
			strcpy((char *)&TrustList[0],"RPC mapper failed\n");
		}	else	{
			if ((fp=fopen("rpc.results","rt"))!=NULL)	{
					TrustList=new exportitem[999];
					fgets((char *)&TempExport,sizeof(exportitem),fp);
					while (fgets((char *)&TempExport,sizeof(exportitem),fp)!=NULL)	{
						strcpy(TrustList[cTrusts++],(char *)&TempExport);
					}
					fclose(fp);
			}
		}
		}	else	{
			cTrusts=1;
			TrustList=(exportitem *) new exportitem;
			strcpy((char *)&TrustList[0],"No rpc running\n");
		}
	}

	EventHandler.reQuery();
	cEvents=0;
	EventList= new eventdescription[MAXEVENTSRUNNING];
	eventdescription * TempDesc;
	while ((TempDesc=EventHandler.getNextEvent((ipstr *)Tcpip.getipstrbyip(pIp)))!=NULL)	{
		strcpy((char *)&EventList[cEvents++],(char *)TempDesc);
	}

}
////////////////////////////////////////////////
// ~host_class()
host_class::~host_class()	{
	if (PortList!=NULL) delete PortList;
	if (TrustList!=NULL) delete TrustList;
	if (EventList!=NULL) delete EventList;
}


///////////////////////////////////////////////
// int AppendToFile(FILE *f)

int host_class::AppendToFile(FILE * f)	{
 int I;
	fprintf(f,"%s\n",(char *)&HostName);
	fprintf(f,"%s\n",(char *) &Ipstr);
	fprintf(f,"%ld\n",Ip);
	fprintf(f,"%ld\n",Reachable);
	fprintf(f,"%s\n",(char *) &ProbableOs);
	fprintf(f,"%d\n",cPorts);
	if (cPorts>0)	for (I=0;I<cPorts;I++)	fprintf(f,"%ld\n",PortList[I]);
	fprintf(f,"%d\n",cTrusts);
	if (cTrusts>0)	for (I=0;I<cTrusts;I++)	fprintf(f,"%s",&TrustList[I]);
	fprintf(f,"%d\n",cEvents);
	if (cEvents>0)	for (I=0;I<cEvents;I++)	fprintf(f,"%s",EventList[I]);

 return _NOERROR;
}

///////////////////////////////////////////////
// int ReadFromFile(FILE * f)
int host_class::ReadFromFile(FILE * f)	{
	int I;
	fscanf(f,"%s\n",&HostName);
	fscanf(f,"%s\n",&Ipstr);
	fscanf(f,"%ld\n",&Ip);
	fscanf(f,"%ld\n",&Reachable);
	fscanf(f,"%s\n",&ProbableOs);
	fscanf(f,"%d\n",&cPorts);
	PortList=(long *)calloc(sizeof(long),cPorts);
	if (cPorts>0)	for (I=0;I<cPorts;I++)	fscanf(f,"%ld\n",&PortList[I]);
	fscanf(f,"%d\n",&cTrusts);
	TrustList=(exportitem *)calloc(sizeof(exportitem),cTrusts);
	if (cTrusts>0)	for (I=0;I<cTrusts;I++)	fgets((char *)&TrustList[I],sizeof(exportitem),f);
	fscanf(f,"%d\n",&cEvents);
	EventList=(eventdescription *)calloc(sizeof(eventdescription),cEvents);
	if (cEvents>0)	for (I=0;I<cEvents;I++)	fgets((char *)&EventList[I],sizeof(eventdescription),f);


 return _NOERROR;
}

