/*
 * Decompiled with CFR 0.152.
 */
package Netscan;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Protocol {
    String[] Names = new String[999];
    long[] PortNum = new long[999];
    int Amount;

    public Protocol() {
        String pDirectory = "";
        Long Zuel = new Long(0L);
        String pFilename = "protocol.dat";
        BufferedReader ProtFile = null;
        FileReader FileInStream = null;
        boolean Go = true;
        String TempString = new String("");
        this.Amount = 0;
        if (pDirectory != null && pFilename != null) {
            try {
                FileInStream = new FileReader(String.valueOf(pDirectory) + pFilename);
            }
            catch (IOException iOException) {
                System.err.println("IO exception error while opening ClientServer file (reading) " + pDirectory + pFilename);
                return;
            }
            ProtFile = new BufferedReader(FileInStream);
            try {
                while (Go) {
                    TempString = ProtFile.readLine();
                    if (TempString == null) {
                        Go = false;
                        continue;
                    }
                    this.Names[this.Amount] = new String(TempString);
                    this.PortNum[this.Amount] = Long.parseLong(ProtFile.readLine());
                    ++this.Amount;
                }
            }
            catch (IOException iOException) {
                System.err.println("IO exception error while reading configuration file " + pDirectory + pFilename);
            }
        }
    }

    public String buildString(long pProt) {
        String TempString = new String();
        String TempString2 = new String();
        int I = 0;
        while (this.PortNum[I] != pProt) {
            ++I;
        }
        TempString = this.Names[I];
        TempString2 = "               (" + pProt + ")";
        return TempString.concat(TempString2.substring(TempString.length(), TempString2.length()));
    }

    public int getAmount() {
        return this.Amount;
    }

    public long getServiceInDatabase(int pService) {
        if (pService > this.Amount) {
            return -1L;
        }
        return this.PortNum[pService];
    }
}
