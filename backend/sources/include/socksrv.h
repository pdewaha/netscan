// (C) Patric de Waha 1998
// socksrv.h
#ifndef socksrv_h
#define socksrv_h

class socketsrv_class : public socket_class	{
	protected:
		int isock; 
	public:
		socketsrv_class(short pPortno,BOOL pType);

	  // Drops the connection to the foreign host
		int Close();

	  // Prepares socket for listening
		int Init();

	  // After this function has been called this server is listening
		int Listen();

	  // After this function has been called this server stops listening
		int StopListen();

	  // Accepts incoming connections if there any
		int Wait();

	  // Returns TRUE if queue is not empty
		BOOL Waiting();

	  // Reads a line from the socket. This funtion blocks
		char * Wreadln();

	  // Returns a byte coded ip address of the foreign host
		ip getremotehost();

	  // Returns the port of the host the connection came from
		short getremoteport();
};


#endif