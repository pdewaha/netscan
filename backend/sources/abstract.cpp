////////////////////////////////////////////////////////////////////////
// This is the abstract file					                   			 //
//																							 //
//  Description:                                                      //
//		Provides basic functions to all classes  								 //
//                                                                    //
// (C) Patric de Waha                                                 //
// Date: 20/09/1998                                                   //
// Time: 4:44 pm                                                      //
//                                                                    //
////////////////////////////////////////////////////////////////////////


#define abstract_cpp

#include <nshead.h>

///////////////////////////////////////////////
//	char * getError()
char * abstract_class::getError()	{
 return (char *) &ERROR;
}

///////////////////////////////////////////////
//	void * setError(char * pMsg)
void * abstract_class::setError(char * pMsg)	{
	strcpy((char *)&ERROR,pMsg);
}
