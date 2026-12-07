// (C) Patric de Waha 1998
// socket.h
#ifndef socket_h
#define socket_h

class socket_class	:	public abstract_class	{
	protected:
	  // Port number
		short portno;

	  // Internet address
		struct sockaddr_in addr;

	  // Basic local socket
		int sock;

	  // Buffered local socket which we use for the complete communication
		FILE * Socket;
	  // This variable tells us if we have binary or text connection
		BOOL	Mode;

	public:
	  // This variable tells us if we have etablished connection running
		BOOL Connection;

		socket_class();
	  // This functions sets the remote port
		void setport(short pPortno);

	  // Flushs the buffers
		BOOL flush();

	  // Returns true if we are connected to a foreign machine
		BOOL Connected();

	  // Returns the buffered socket
		FILE * getFile();

	  // Reads a line from the buffered socket
		char * readln();

	  // Reads an array of characters from the buffered socket
		int read(char * pBuffer, unsigned int pSize);

	  // Writes a string with new line to the buffered socket
		int writeln(char * pString);

	  // Writes a string with no new line to the buffered socket
		int write(char * pString);

	  // Writes an array of characters to the bufferd socket
		int write(char * pBuffer, unsigned int pSize);
};

#endif