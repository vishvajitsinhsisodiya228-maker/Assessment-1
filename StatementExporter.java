package com.tops.wallet;
import java.io.*;
public class StatementExporter {
    public void export(String data,String file) throws Exception{
        BufferedWriter bw=new BufferedWriter(new FileWriter(file));
        bw.write(data);
        bw.close();
    }
}
