
// (C) Patric de Waha 1998
// job.h
#ifndef job_h
#define job_h

class job_class	: public abstract_class	{

	protected:
	public:
	  // Starting and ending ip address
		long Start, Stop;

	  // A dynamic allocated array of dynamic allocatable hosts
		host_class ** HostList;

	  // Current host we are working on
		int CurrentHost;

	  // Last completed host
		int LastUpdated;

	  // File to read from and write to to communicate between parent and child
		FILE * f;

	  // This structure contains the scanoptions
		scanjob Scanmode;

	  // Contains the child process id (needed by parent process)
		pid_t Child;

	  // Loads the database from the child (called from parent process)
		int loadDatabase();

	  // Constructor (called from parent process)
		job_class(scanjob pScanmode);

	  // Returns next host which has not been reed yet (called from parent process)
		host_class * getNextHost();

	  // Returns the host given by the parameter
		host_class * getHost(int pWhich);

	  // Returns the id of the process
		pid_t getPid();

	  // Sets last reed host to the parameter
		int setLastUpdated(int pToWhat);

	  // Starts scanning (in this function the fork is being called)
		int Work();
};


#endif