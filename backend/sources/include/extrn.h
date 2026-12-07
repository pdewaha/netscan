// (C) Patric de Waha 1998
// extrn.h
	#ifndef extrn_h

			extern int h_errno;
		#ifndef LATER
			#ifndef DONE
			#define DONE
				#ifndef main_cpp
					extern Printlog(char * pMsg);
				#endif
			#endif
		#endif

		#ifdef LATER
		#define extrn_h
			#ifndef main_cpp
				extern server_class		Server;
				extern tcpip_class 		Tcpip;
				extern events_class		EventHandler;
			#endif
		#endif

	#endif

