// (C) Patric de Waha 1998
// abstract.h
#ifndef abstract_h
#define abstract_h

class abstract_class	{
	protected:
	  // Buffer where error message is saved
		char ERROR[99];

	public:
	  // Returns an set error
		char * getError();

	  // Sets an error
		void * setError(char * pMsg);
};

#endif
