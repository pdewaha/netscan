// (C) Patric de Waha 1998
// socketif.h
#ifndef socketif_h
#define socketif_h

class socketif_class : public socket_class	{
	protected:
     // Byte coded ip address of the foreign host
		ip HostIp;

	public:
		socketif_class(ip pIp, short pPortno, BOOL pType);

	  // Drops the connection to the foreign host
		int Close();

	  // Changes the ip address of the target machine
		void sethost(ip pIp);

	  // Starts the connection sequence
		int Connect();
};

#endif