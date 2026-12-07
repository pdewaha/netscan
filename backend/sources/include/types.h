// (C) Patric de Waha 1998
// types.h
	#ifndef types_h
	#define types_h


		// Boolean type
		 typedef int BOOL;

		// Ip address in xxx.xxx.xxx.xxx (e.g.: 192.168.1.1) format
		 typedef char ipstr[15];

		// Byte coded ip address
		 typedef struct in_addr ip;

		// Hostname e.g.: www.evolution.net
		 typedef char hname[MAXHNAMELEN];

		// String which stores information about an NFS export
		 typedef char exportitem[MAXEITEMLEN];

		// String which stores the operating system
		 typedef char os[MAXOSNAMELEN];

		// String which stores information about one event
		 typedef char eventdescription[99];

		// Structure which stores information about one event
		 typedef struct event_struct	{ ipstr Destination;
												  int EventNo;
												  int Month, Day, Hour, Minute;
												} eventitem;

		// Structure which stores information about a scan
		 typedef struct scanmode_struct {	BOOL Hostname;
														BOOL Reachable;
														BOOL Ports;
														BOOL Trusts;

														BOOL AllPorts;
														int cPorts;
														long * Portlist;
												  } scanmode;

		// Structure which stores information about a scanjob
		 typedef	struct scanjob_struct {	ipstr Start, Stop;
													scanmode Mode;
												 } scanjob;
	#endif

