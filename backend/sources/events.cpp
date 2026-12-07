////////////////////////////////////////////////////////////////////////
// This is the event file 						                   			 //
//																							 //
//  Description:                                                      //
//		Handles the events for each host..										 //
//                                                                    //
// (C) Patric de Waha                                                 //
// Date: 10/01/1999                                                   //
// Time: 7:44 pm                                                      //
//                                                                    //
////////////////////////////////////////////////////////////////////////


#define events_cpp

#include <nshead.h>

////////////////////////////////////////////////
// events_class()
events_class::events_class()	{
	FILE * f;
	int I;
	cEvents=0;
	LastEvent=0;
	LastEvent2=0;
	if ((f=fopen("events.dat","rt"))!=NULL)	{
		eventsenabled=TRUE;
		while ((fgets((char *) &EventDescriptionTable[cEvents++],sizeof(eventdescription),f))!=NULL)	{
			if (EventDescriptionTable[cEvents-1][strlen((char *)&EventDescriptionTable[cEvents-1])-1]=='\n')
						EventDescriptionTable[cEvents-1][strlen((char *)&EventDescriptionTable[cEvents-1])-1]=0;

		}
	}	else	eventsenabled=FALSE;
	fclose(f);
	for (I=0;I<MAXEVENTSRUNNING;I++) EventTable[I]=NULL;
}

////////////////////////////////////////////////
// eventdescription * getEvent(int pWhich)
eventdescription * events_class::getEvent(int pWhich)	{
	return &EventDescriptionTable[pWhich];
}

////////////////////////////////////////////////
// int getAmountofevents()
int events_class::getAmountofevents()	{
	return cEvents;
}


////////////////////////////////////////////////////////////////////////////////////////
// int mountEvent(ipstr * pHost,int pEvent,int pMonth,int pDay,int pHour, int pMinute)
int events_class::mountEvent(ipstr * pHost,int pEvent,int pMonth,int pDay,int pHour, int pMinute)	{
	int I=0;
	while ((EventTable[I]!=NULL) && (I<MAXEVENTSRUNNING))	{	I++;	}
	if (I<MAXEVENTSRUNNING)	{
		EventTable[I]=new eventitem;
		strcpy((char *)&EventTable[I]->Destination,(char *)pHost);
		EventTable[I]->EventNo=pEvent;
		EventTable[I]->Month=pMonth;
		EventTable[I]->Day=pDay;
		EventTable[I]->Hour=pHour;
		EventTable[I]->Minute=pMinute;
	}	else	{
		setError("Eventtable full");
		return _ERROR;
	}
 return _NOERROR;
}

////////////////////////////////////////////////
// int pollEvents()
int events_class::pollEvents()	{
	int I;
	struct tm * RealDateTime;
	time_t MillionsofSeconds;
	MillionsofSeconds=time(NULL);
	RealDateTime=localtime(&MillionsofSeconds);
	for (I=0;I<MAXEVENTSRUNNING;I++)	{
		if (EventTable[I]!=NULL)	{
			if ((EventTable[I]->Month <= (RealDateTime->tm_mon+1)) &&
				 (EventTable[I]->Day <= (RealDateTime->tm_mday)) &&
				 (EventTable[I]->Hour <= (RealDateTime->tm_hour)) &&
				 (EventTable[I]->Minute <= (RealDateTime->tm_min))) 	{
					 execEvent(I);
					 delete EventTable[I];
					 EventTable[I]=NULL;
			}
		}
	}
 return _NOERROR;
}

////////////////////////////////////////////////
// int execEvent(int pEventIndex)
void events_class::execEvent(int pEventIndex)	{
		char TempString[99];
		sprintf((char *) &TempString,"%s%d %s","./eventshells/eventshell",
				  pEventIndex+1,(char *)&EventTable[pEventIndex]->Destination);
		system((char *)&TempString);
}


////////////////////////////////////////////////
// eventdescription * getNextEvent()

eventdescription * events_class::getNextEvent()	{
	int I;
	eventitem * pEvent;
	for (I=LastEvent2+1;I<MAXEVENTSRUNNING;I++)	{
		if (EventTable[I]!=NULL)	{
				pEvent=EventTable[I];
				sprintf((char *) &pDesc2,"%s %d/%d %d:%d %s",&pEvent->Destination,pEvent->Day,pEvent->Month,
						  pEvent->Hour,pEvent->Minute,EventDescriptionTable[pEvent->EventNo]);
				LastEvent2=I;
				return (eventdescription *) &pDesc2;
		}
	}
	return NULL;
}

///////////////////////////////////////////////////
// eventdescription * getNextEvent(ipstr *pIpstr)


eventdescription * events_class::getNextEvent(ipstr * pIpstr)	{
	int I;
	eventitem * pEvent;
	for (I=LastEvent+1;I<MAXEVENTSRUNNING;I++)	{
		if (EventTable[I]!=NULL)	{
			if (!strcmp((char *)&EventTable[I]->Destination,(char *) pIpstr))	{
				pEvent=EventTable[I];
					sprintf((char *) &pDesc,"%d/%d %d:%d %s\n",pEvent->Day,
					pEvent->Month,pEvent->Hour,pEvent->Minute,EventDescriptionTable[pEvent->EventNo]);
					LastEvent=I;
					return (eventdescription *) &pDesc;
			}
		}
	}
	return NULL;
}

////////////////////////////////////////////////
// void reQuery()
void events_class::reQuery()	{
	LastEvent=-1;
	LastEvent2=-1;
}

////////////////////////////////////////////////
// int deleteEvent(int pWhich)
int events_class::deleteEvent(int pWhich)	{
	int I;
	int C;
	for (I=0,C=-1;I<MAXEVENTSRUNNING;I++)	{
			if (EventTable[I]!=NULL)	{
				C++;
				if (C==pWhich)	{
					delete EventTable[I];
					EventTable[I]=NULL;
					return _NOERROR;
				}
			}
	}
	setError("Event not found");
 return _ERROR;
}
