////////////////////////////////////////////////////////////////////////
// This is the job								                   			 //
//																							 //
//  Description:                                                      //
//		Handles the background scanning											 //
//                                                                    //
// (C) Patric de Waha                                                 //
// Date: 09/11/1998                                                   //
// Time: 5:13 pm                                                      //
//                                                                    //
////////////////////////////////////////////////////////////////////////



#define job_cpp

#include <nshead.h>

static BOOL Abortscan=FALSE;


///////////////////////////////////////////////
// job_class(scanjob pScanmode)
job_class::job_class(scanjob pScanmode)	{
	LastUpdated=-1;
	CurrentHost=0;
	Abortscan=FALSE;
	Scanmode=pScanmode;
	Start=ntohl(inet_addr(Scanmode.Start));
	Stop=ntohl(inet_addr(Scanmode.Stop));
	HostList = (host_class **) calloc (Stop-Start, sizeof(host_class *));
}

////////////////////////////////////////////////
// static void sig_Daddytoldtoexit(int)
static void sig_Daddytoldtoexit(int)	{
	Abortscan=TRUE;
}

////////////////////////////////////////////////
// int Work()
int job_class::Work()	{
	ip CurrentIp;
	struct in_addr Count;
	host_class * Working;
	int I;
	if ((Child=fork())==0)	{
	f=fopen("Job.dat","wt");
	if (signal(SIGUSR1, sig_Daddytoldtoexit) == SIG_ERR)	{	setError("SIGNAL ERROR"); return _ERROR;	}
	I = Start;
	while (I < Stop+1)	{
		if (((I&0xFF)==255)||((I&0xFF)==0)) I++;
		if (((I&0xFF)==255)||((I&0xFF)==0)) I++;

		CurrentIp.s_addr=htonl(I);
		if (Tcpip.getnamebyip(CurrentIp)!=NULL)	{
			Working = new host_class(Scanmode,CurrentIp);
			Working->AppendToFile(f);
			delete Working;
		}
		I++;
	}
	fclose(f);
	kill(getppid(),SIGUSR1);
	exit (0);
	}	else	{	f=fopen("Job.dat","rt");	}
	return Child;
}

////////////////////////////////////////////////
// host_class * getNextHost()
host_class * job_class::getNextHost()	{
	if (LastUpdated==(CurrentHost-1))	{
		return NULL;
	}	else	{
		LastUpdated++;
		return getHost(LastUpdated);
	}
}

////////////////////////////////////////////////
// host_class * getHost(int pWhich)
host_class * job_class::getHost(int pWhich)	{
	if (HostList==NULL)	{
		setError("No hostlist");
		return NULL;
	}
	if (CurrentHost > pWhich)	return HostList[pWhich];
	if (CurrentHost == pWhich)	{
		setError("Host is still scanned");
		return NULL;
	}
	if (CurrentHost < pWhich)	{
		setError("Host has not been scanned yet");
		return NULL;
	}
}

////////////////////////////////////////////////
// int setLastUpdated(int pToWhat)
int job_class::setLastUpdated(int pToWhat)	{
	LastUpdated=pToWhat;
 return _NOERROR;
}

////////////////////////////////////////////////
// pid_t getPid()
pid_t job_class::getPid()	{
 return Child;
}


////////////////////////////////////////////////
// int loadDatabase()
int job_class::loadDatabase()	{
	while (feof(f)==0)	{
		HostList[CurrentHost]=new host_class(f);
		CurrentHost++;
	}
 return _NOERROR;
}


