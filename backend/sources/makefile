.SUFFIXES: .c .cpp .o
VERSION=1.0
# Compiler
CC=g++
# Compiler options
OPTIONS=
# Source files directory
SOURCES=./sources
# Header files directory
INCLUDES=./include

../netscan	:	main.o job.o abstract.o host.o server.o tcpip.o socket.o socketif.o socksrv.o events.o
		@echo "-------- Linking netscan ------------------------"
		$(CC) $? -o $@

.cpp.o	: 
		@echo "-------- Compiling $<"
		$(CC) -I $(INCLUDES) -c $<

clean	:
		@echo "Cleaning up"
		@rm -f *.o
		@rm -f *.bak
		@rm -f netscan

touch	:
		@echo "Touching source files"
		@touch *.cpp
		@touch include/*.h

about	: 
		@echo "Netscan Ver $(VERSION) by Patric de Waha 1998"