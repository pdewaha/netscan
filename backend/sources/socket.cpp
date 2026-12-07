////////////////////////////////////////////////////////////////////////
// This is the socket file 						                   		 //
//																							 //
//  Description:                                                      //
//		Provides basic variables and functions for socket functions		 //
//                                                                    //
// (C) Patric de Waha                                                 //
// Date: 20/09/1998                                                   //
// Time: 4:44 pm                                                      //
//                                                                    //
////////////////////////////////////////////////////////////////////////



#define socket_cpp

#include <nshead.h>

static char Buffer[99];

///////////////////////////////////////////////
//	socket_class()
socket_class::socket_class()	{
	bzero(&addr,sizeof(struct sockaddr_in));
	Connection=FALSE;
}


///////////////////////////////////////////////
//	char * readln()
char * socket_class::readln()	{
	if (Connection==TRUE)	{
		if (fscanf(Socket,"%[^\n]s",&Buffer)==EOF)	{
			setError("Not connected");
			Connection=FALSE;
			return NULL;
		}
		if (fgetc(Socket)==EOF)	{
			setError("Not connected");
			Connection=FALSE;
		}
	}	else	{	setError("Not connected");
					return NULL;	}
	Buffer[strlen(Buffer)-1]=0;
 return (char *) &Buffer;
}

/////////////////////////////////////////////////
//	int read(char * pBuffer, unsigned int pSize)
int socket_class::read(char * pBuffer, unsigned int pSize)	{
	if (Connection==TRUE)
		return fread(pBuffer,1,pSize,Socket);
	else	{
		setError("Not connected");
		return _ERROR;
		}
}

///////////////////////////////////////////////
//	int writeln(char * pString)
int socket_class::writeln(char * pString)	{
	if (Connection==TRUE)
		return fprintf(Socket,"%s\15\12",pString);
	else	{
		setError("Not connected");
		return _ERROR;
	}
}

///////////////////////////////////////////////
//	int write(char * pString)
int socket_class::write(char * pString)	{
 return write(pString, strlen(pString));
}

//////////////////////////////////////////////////
//	int write(char * pBuffer, unsigned int pSize)
int socket_class::write(char * pBuffer, unsigned int pSize)	{
	if (Connection==TRUE)
		return fwrite(pBuffer,1,pSize,Socket);
	else	{
		setError("Not connected");
		return _ERROR;
		}
}

///////////////////////////////////////////////
//	void setport(short pPortno)
void socket_class::setport(short pPortno)	{
	portno=(short) pPortno;
}

///////////////////////////////////////////////
//	BOOL flush()
BOOL socket_class::flush()	{
	fflush(Socket);
}

///////////////////////////////////////////////
//	BOOL Connected()
BOOL socket_class::Connected()	{
	if ((feof(Socket)==0) && (Connection==TRUE))	{
		return TRUE;
	}	else	{
		return FALSE;
	}
}

///////////////////////////////////////////////
//	FILE * getFile()
FILE * socket_class::getFile()	{
	return Socket;
}

