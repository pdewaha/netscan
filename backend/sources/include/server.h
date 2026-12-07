// (C) Patric de Waha 1998
// server.h
#ifndef server_h
#define server_h

class server_class : public abstract_class	{
	protected:

	  // CChannel manages the command channel
		socketsrv_class * CChannel;

	  // DChannel manages the data channel
		socketsrv_class * DChannel;

	  // If this variable is set to TRUE then the server exits back to os
		BOOL Shutdown;

	public:

	  // If this variable is set to TRUE then a current job is finished and needs a reaction
		BOOL JobFinished;

	  // If this variable is TRUE then the current job is still running
		BOOL JobRunning;

	  // IF this variable is TRUE then the last job has been downloaded and doesn't need any reaction anymore
		BOOL JobLeeched;

	  // Job handels the scan
		job_class		 * Job;

		server_class();

	  // Sets the port CCh should listen on
		void setCPort(short pPortno)	{	CChannel->setport(pPortno);	};

	  // Sets the port DCh should listen on
		void setDPort(short pPortno)	{	DChannel->setport(pPortno);	};

	  // Main loop where the complete daemon is implemented
		int Work(BOOL pEnable);

	  // Accepts an incoming connection
		int Catch();

	  // Handles the protocol between backend and frontend
		int Talk();
};
#endif