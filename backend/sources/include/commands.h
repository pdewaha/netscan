// (C) Patric de Waha 1998
// commands.h

	#ifndef commands_h
	#define commands_h
	  //--------------------------------------------------------------------
	  // These are the command sent from frontend to speak with backend
	  // You *MUSTN'T* change these values

			#define DLG_PING "PING"
			#define DLG_SCAN "SCAN"
			#define DLG_START "STARTSCAN"
			#define DLG_ABORT "ABORT"

			#define DLG_DCHRQST "DATACHANNEL"
			#define DLG_SENDHOST "TRANSMITHOST"
			#define DLG_DISCDCH "DISCDCH"

			#define DLG_PID	"PID"
			#define DLG_JOBPID "JOBPID"

			#define DLG_HALT "HALT"
			#define DLG_QUIT "CIAO"

			#define DLG_JOBACT "JOBACTIVE?"
			#define DLG_JOBDOWN "JOBLEECHED?"
			#define DLG_JOBFIN "JOBFINISHED?"

			#define DLG_GETEVENTS "POSSIBLEEVENTS?"
			#define DLG_MNTEVENT "MOUNTEVENT"
			#define DLG_RUNEVENTS "RUNNINGEVENTS?"
			#define DLG_DELEVENT "DELETEACTIVEEVENT"

	  //--------------------------------------------------------------------
	#endif
