////////////////////////////////////////////////////////////////////////
// This is the socket interface file 					                   //
//																							 //
//  Description:                                                      //
//		Handles connections trough the internet and makes the socket	 //
//    handling more abstract														 //
//                                                                    //
// (C) Patric de Waha                                                 //
// Date: 20/09/1998                                                   //
// Time: 4:46 pm                                                      //
//                                                                    //
////////////////////////////////////////////////////////////////////////


#define socketif_cpp

#include <nshead.h>


/////////////////////////////////////////////////////////
// socketif_class(ip pIp, short pPortno, BOOL pType)
socketif_class::socketif_class(ip pIp, short pPortno, BOOL pType)	{
	bzero(&addr,sizeof(struct sockaddr_in));
	sethost(pIp);
	setport(pPortno);
	Mode=pType;
}

////////////////////////////////////////////////
// int Close()
int socketif_class::Close()		{
	close(sock);
	Connection=FALSE;
 return _NOERROR;
}

////////////////////////////////////////////////
// void sethost(ip pIp)
void socketif_class::sethost(ip pIp)	{
	HostIp=pIp;
}

////////////////////////////////////////////////
// int Connect()
int socketif_class::Connect()	{

		if((sock=socket(AF_INET,SOCK_STREAM,0))<0)	{
			setError("Opening socket");
			return _ERROR;
		}

		bzero((char *) &addr,sizeof(addr));

		addr.sin_addr=HostIp;
		addr.sin_family=AF_INET;
		addr.sin_port=htons(portno);

		if ((connect(sock,(sockaddr *)&addr,sizeof(sockaddr)))==-1)	{
			setError("Connecting");
			close(sock);
			return _ERROR;
		}
		if (Mode==TEXT)		if ((Socket=fdopen(sock,"r+t"))==NULL)	{
											setError("Socket to File failed");
											return _ERROR;
									}	else
									if ((Socket=fdopen(sock,"r+b"))==NULL) {
											setError("Socket to File failed");
											return _ERROR;
									}
		Connection=TRUE;
 return _NOERROR;
}

