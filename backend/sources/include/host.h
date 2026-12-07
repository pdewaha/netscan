// (C) Patric de Waha 1998
// host.h
#ifndef host_h
#define host_h

class host_class : public abstract_class	{
   	public:
		  // Character string containing the probable operating system
			os ProbableOs;

		  // Contains the hosts hostname
			hname 	HostName;

		  // The hosts ip in xxx.xxx.xxx.xxx format
			ipstr Ipstr;

		  // The hosts ip in byte code
			ip		Ip;

		  // If this variable is TRUE then this host answers to icmp pings
			BOOL Reachable;

		  // This variable contains the amount of services available from the scanned services
			int cPorts;

		  // This is a dynamic allocated array of services available
			long * PortList;

		  // This variable contains the amount of exports this host provides
			int cTrusts;

		  // This is a dynamic allocated array of exports this host provides
			exportitem * TrustList;

		  // This variable contains the amount of active events for this host
			int cEvents;

		  // This is a dynamic allocated array of descriptions of all events for this host
			eventdescription * EventList;

		  // This functions writes the host information to a given file
			int AppendToFile(FILE * f);

		  // This functions reads the host information from a given file
			int ReadFromFile(FILE *f);

		  // This constructor reads the host information from a file
			host_class(FILE * f)	{ ReadFromFile(f);	}

		  // This constructor scans the host information
			host_class(scanjob pScanmode, ip pIp);

			~host_class();
};
#endif