////////////////////////////////////////////////////////////////////////
// This is the socket server file 						                   //
//																							 //
//  Description:                                                      //
//		Sets up a server (waits on a specific port for connections) 	 //
//                                                                    //
// (C) Patric de Waha                                                 //
// Date: 20/09/1998                                                   //
// Time: 4:49 pm                                                      //
//                                                                    //
////////////////////////////////////////////////////////////////////////



#define socksrv_cpp

#include <nshead.h>

////////////////////////////////////////////////
// socketsrv_class(short pPortno, BOOL pType)
socketsrv_class::socketsrv_class(short pPortno,BOOL pType) {
	setport(pPortno);
	Mode=pType;
}


////////////////////////////////////////////////
// int Init()
int socketsrv_class::Init()	{
	int i =sizeof(sockaddr);
		if((sock=socket(AF_INET,SOCK_STREAM,0))<0)	{
			setError("Opening socket");
			return _ERROR;
		}

		bzero((char *) &addr,sizeof(addr));

		addr.sin_addr.s_addr=htonl(0L);
		addr.sin_family=AF_INET;
		addr.sin_port=htons(portno);

		bind(sock,(sockaddr *)&addr,i);
 return _NOERROR;
}

////////////////////////////////////////////////
// int StopListen()
int socketsrv_class::StopListen() {
	close(sock);
 return _NOERROR;
}

////////////////////////////////////////////////
// int Listen()
int socketsrv_class::Listen()	{
		listen(sock,5);
		fcntl(sock, F_SETFL, O_NONBLOCK);
 return _NOERROR;
}

////////////////////////////////////////////////
// int Wait()
int socketsrv_class::Wait()	{
	int i =sizeof(sockaddr);

	isock=accept(sock,(sockaddr *) &addr,&i);

	if ((isock==-1) && (errno==EBADF))	{
		setError("Socket acception failed");
		return _ERROR;
	}

	if ((isock==-1) && (errno==EWOULDBLOCK))	{
		setError("Queue empty");
		return _ERROR;
	}


	if (Mode==TEXT)	if ((Socket=fdopen(isock,"r+t"))==NULL)	{
								setError("Socket to file failed");
								return _ERROR;
							}	else
							if ((Socket=fdopen(isock,"r+b"))==NULL)	{
								setError("Socket to file failed");
								return _ERROR;
							}
	fcntl(isock, F_SETFL, O_NONBLOCK);
 Connection=TRUE;
 return _NOERROR;
}

////////////////////////////////////////////////
// ip getremotehost()
ip socketsrv_class::getremotehost()	{
	int Addrlen=sizeof(struct sockaddr);
	sockaddr_in sockit;
	getpeername(isock, (struct sockaddr *) &sockit,(int *) &Addrlen);
	return (ip) sockit.sin_addr;
}

////////////////////////////////////////////////
// short getremoteport()
short socketsrv_class::getremoteport()	{
	int Addrlen=sizeof(struct sockaddr);
	sockaddr_in sockit;
	getpeername(isock, (struct sockaddr *) &sockit,(int *) &Addrlen);
	return (short) sockit.sin_port;
}

///////////////////////////////////////////////
//	BOOL Waiting()
BOOL socketsrv_class::Waiting()	{
	int Result;
	if ((Result=fgetc(Socket))==EOF)	{
		return FALSE;
	}	else	{
		ungetc(Result,Socket);
		return TRUE;
	}
}



///////////////////////////////////////////////
//	char * Wreadln()
char * socketsrv_class::Wreadln()	{
	while (Waiting()==FALSE)	{	}
	return this->readln();
}

///////////////////////////////////////////////
//	int Close()
int socketsrv_class::Close()		{
	Connection=FALSE;
	flush();
	close(isock);
 return _NOERROR;
}

