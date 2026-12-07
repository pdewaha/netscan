// (C) Patric de Waha 1998
// tcpip.h

#ifndef tcpip_h
#define tcpip_h

class tcpip_class	: public abstract_class	{

	protected:
		struct hostent hostinfo;	// hostent is the result structur given by most of the inet functions.

		int nameidx;	// pointer to the current item in the namelist (Hostinfo).
		int addridx;   // pointer to the current item in the addrlist (Hostinfo).

	public:

	  // ipstr has the format: xxx.xxx.xxx.xxx e.g.: 192.168.1.1
	  // hname has the format:  e.g.: www.evolution.net

		tcpip_class();

	  // Loads a host by ipstr or hostname
		int 		loadhost(char * pHost);

	  // Returns an ipstr in function of a given name
		ipstr  * getipstrbyname(char * pHostname);

	  // Returns a byte coded ip in function of a ipstr or hname
		ip		   getipbyname(char * pHostname);

	  // Returns the next ip of a multihoming host in ipstr format
		ipstr  * getnextipstr();

	  // Returns the next ip of a multihoming host in byte coded ip format
		ip			getnextip();

	  // Returns a hname in function of a ipstr
		hname	 * getnamebyipstr(char * pIp);

	  // Returns a hname in function of a byte coded ip
		hname	 * getnamebyip(ip pIp);

	  // Returns the next hname for hosts with aliases
		hname  * getnexthname();

	  // Returns an ipstr in function of byte coded ip
		ipstr	 *	getipstrbyip(ip pIp);

	  // Returns a byte coded ip in function of a ipstr
		ip		 	getipbyipstr(ipstr * pIpstr);

	  // Returns TRUE if the host given by the parameter is reachable by an icmp ping
		BOOL		ping(ip pIp);
};
#endif
