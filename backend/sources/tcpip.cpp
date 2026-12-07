////////////////////////////////////////////////////////////////////////
// This is the tcpip file 						                   			 //
//																							 //
//  Description:                                                      //
//		Provides basic tcpip functions (like lookup)							 //
//                                                                    //
// (C) Patric de Waha                                                 //
// Date: 20/09/1998                                                   //
// Time: 4:44 pm                                                      //
//                                                                    //
////////////////////////////////////////////////////////////////////////



#define tcpip_cpp

#include <nshead.h>

///////////////////////////////////////////////
// tcpip_class()
tcpip_class::tcpip_class()	{
	nameidx=0;
	addridx=0;
}

///////////////////////////////////////////////
// int loadhost(char * pHost)
int tcpip_class::loadhost(char * pHost)	{
	struct in_addr IP;
	struct hostent * Host;
	if (inet_addr(pHost)==-1)	{
		if ((Host=gethostbyname(pHost))!=NULL)	{
			bcopy(Host,&hostinfo,sizeof(hostent));
		}	else	{	strcpy((char *) &ERROR,"Lookup failed (HName parmed)");
						return _ERROR;	}
	}	else	{
		inet_aton(pHost,&IP);
		if ((Host=gethostbyaddr((char *)&IP.s_addr,sizeof(IP),AF_INET))!=NULL)	{
			bcopy(Host,&hostinfo,sizeof(hostent));
		}	else {	strcpy((char *) &ERROR,"Lookup failed (IP parmed)");
						return _ERROR;	}
	}
	nameidx=0;
	addridx=0;
 return _NOERROR;
}

///////////////////////////////////////////////
// ipstr  * getipstrbyname(char * pHostname)
ipstr * tcpip_class::getipstrbyname(char * pHostname)	{
	struct in_addr HostIP;
	if (this->loadhost((char *)pHostname)==_ERROR)	return NULL;
	bcopy(hostinfo.h_addr_list[0],&HostIP.s_addr,hostinfo.h_length);
 return (ipstr *) inet_ntoa(HostIP);
}

///////////////////////////////////////////////
// ip getipbyname(char * pHostname)
ip tcpip_class::getipbyname(char * pHostname)	{
	struct in_addr HostIP;
	if (this->loadhost((char *)pHostname)==_ERROR)	return (ip){0};
	bcopy(hostinfo.h_addr_list[0],&HostIP.s_addr,hostinfo.h_length);
 return (ip) HostIP;
}

///////////////////////////////////////////////
// ipstr  * getnextipstr()
ipstr * tcpip_class::getnextipstr()	{
 return (ipstr *) inet_ntoa(getnextip());
}

///////////////////////////////////////////////
// ip	getnextip()
ip	tcpip_class::getnextip()	{
	struct in_addr HostIP;
	bcopy(hostinfo.h_addr_list[addridx],&HostIP.s_addr,hostinfo.h_length);
	addridx+=hostinfo.h_length;
 return (ip) HostIP;
}

///////////////////////////////////////////////
// hname	 * getnamebyipstr(char * pIp)
hname * tcpip_class::getnamebyipstr(char * pIp)	{
	if ((this->loadhost(pIp))== _NOERROR)
		return (hname *) hostinfo.h_name;
	else
		return NULL;
}

///////////////////////////////////////////////
//	hname	 * getnamebyip(ip    pIp)
hname * tcpip_class::getnamebyip(ip pIp)	{
	if (this->loadhost(inet_ntoa(pIp))==_NOERROR)
		return (hname *) hostinfo.h_name;
	else
		return NULL;
}

///////////////////////////////////////////////
//	hname  * getnexthname()
hname * tcpip_class::getnexthname()	{
	if ((hname *) hostinfo.h_aliases[++nameidx]!=NULL)
		return (hname *) hostinfo.h_aliases[nameidx];
	else
		return (hname *) "";
}

///////////////////////////////////////////////
//	ipstr  * getipstrbyip(ip pIp)
ipstr * tcpip_class::getipstrbyip(ip pIp)	{
 return (ipstr *)inet_ntoa(pIp);
}

///////////////////////////////////////////////
//	ip getipbyipstr(ipstr pIp)
ip tcpip_class::getipbyipstr(ipstr * pIpstr)	{
	struct in_addr Ip;
	inet_aton((char *) pIpstr,&Ip);
 return (ip)Ip;
}

///////////////////////////////////////////////
//	BOOL ping(pIp)
BOOL tcpip_class::ping(ip pIp)	{
	char TempString[2*MAXHNAMELEN];
	sprintf((char *)&TempString,"ping -c 1 %s > /dev/null",inet_ntoa(pIp));
	if (system(TempString)==256)
		return FALSE;
	else
		return TRUE;
 return TRUE;
}

