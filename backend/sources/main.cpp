////////////////////////////////////////////////////////////////////////
// This is the root file for the netscan backend                      //
//                                                                    //
// (C) Patric de Waha                                                 //
// Date: 20/09/1998                                                   //
// Time: 4:42 pm                                                      //
//                                                                    //
////////////////////////////////////////////////////////////////////////


#define main_cpp

#include <nshead.h>


tcpip_class			Tcpip; 	//	Static class available to every source file
									//	via external declaration in file extrn.h

server_class		Server;  //	Static class available to every source file
									//	via external declaration in file extrn.h

events_class		EventHandler;	//	Static class available to every source file
											//	via external declaration in file extrn.h


FILE * Log;

Printlog(char * pMsg)	{	if (Log)	{ fprintf(Log,pMsg);	fprintf(Log,"\n"); }	}

// Static function available to every source file via extrn.h

int main (int argc, char ** argv)	{
	if ((Log=fopen(LOGFILENAME,"wt"))==NULL) 	fprintf(stderr,"Log file failed\n");
	Server.Work(TRUE);	
 return _NOERROR;
}

