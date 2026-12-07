// (C) Patric de Waha 1998
// nshead.h
	#ifndef nshead_h
	#define nshead_h

		#include "commands.h"
		#include "cookies.h"
		#include "types.h"

		#include <stdio.h>
		#include <stdlib.h>
		#include <iostream.h>
		#include <string.h>
		#include <sys/types.h>
		#include <sys/socket.h>
		#include <netinet/in.h>
		#include <netdb.h>
		#include <arpa/inet.h>
		#include <netinet/in.h>
		#include <unistd.h>
		#include <sys/wait.h>
		#include <signal.h>
		#include <fcntl.h>
		#include <time.h>

		#include "extrn.h"

		#include "abstract.h"
		#include "tcpip.h"
		#include "socket.h"
		#include "socketif.h"
		#include "socksrv.h"
		#include "host.h"
		#include "job.h"
		#include "events.h"
		#include "server.h"

		#define LATER
		#include "extrn.h"

	#endif