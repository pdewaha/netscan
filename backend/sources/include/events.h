// (C) Patric de Waha 1998
// events.h
#ifndef events_h
#define events_h

class events_class	: public abstract_class	{
	protected:
	  // Contains the descriptions for each mountable event
		eventdescription EventDescriptionTable[10];

	  // Contains all active events which are waiting to be handeled at
	  // a given time
		eventitem * EventTable[MAXEVENTSRUNNING];

	  // This variable contains the amount of active events
		int cEvents;

	  // Needed by lookup functions
		int LastEvent;
		int LastEvent2;
		eventdescription pDesc;
		eventdescription pDesc2;



	public:
	  // IF events are enabled this variable is set to TRUE
		BOOL eventsenabled;

		events_class();

	  // Returns a event description in "dd/mm hh:mm event description" format of the next active event in the eventtable
		eventdescription * getNextEvent();

	  // Returns a event description in "dd/mm hh:mm event description" format
	  // of the next active event for the next given host
		eventdescription * getNextEvent(ipstr * pIpstr);

	  // Returns a specified event description without date and time
		eventdescription * getEvent(int pWhich);

	  // Check if an event or more events need to be treated
		int pollEvents();

	  // Returns the amount of active events waiting
		int getAmountofevents();

	  // Delete a specific event
		int deleteEvent(int pWhich);

	  // Add a new event to the eventtable
		int mountEvent(ipstr * pHost,int pEvent,int pMonth,int pDay,int pHour, int pMinute);

	  // Sets the lookup function variables back to the beginning
		void reQuery();

	  // Execute a given event
		void execEvent(int pEventIndex);
};



#endif