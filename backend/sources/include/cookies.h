// (C) Patric de Waha 1998
// cookies.h
	#ifndef cookies_h
	#define cookies_h

		//--------------------------------------------------------------------
		// These values can be changed for personal configuration
		// If you have made updates, do not forget to recompile netscan

		  // Default settings for both command port and data port
			#define DPORT 999
			#define CPORT 666

		  // Password
			#define PASSWORD "LOCKED"

		  // Name of the log file
			#define LOGFILENAME "netscan.log"

		  // Maximum events waiting at the same time
			#define MAXEVENTSRUNNING 20
		//--------------------------------------------------------------------


		//--------------------------------------------------------------------
		// These values *MUSTN'T* be changed unless you know what you are doing

		  // Used for boolean variable
			#define TRUE 0
			#define FALSE -1
			#define UNKNOWN 666

		  // Return values for functions
			#define _NOERROR 0
			#define _ERROR -1

		  // For sockets
			#define BIN 0
			#define TEXT -1


		  // Maximum length for hname (hostnames)
			#define MAXHNAMELEN 50

		  // Maximum length an event item
			#define MAXEITEMLEN 99

		  // Maximum length for a os description
			#define MAXOSNAMELEN 30

		//--------------------------------------------------------------------
	#endif

