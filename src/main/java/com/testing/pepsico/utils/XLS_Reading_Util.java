package com.testing.pepsico.utils;

import java.util.Hashtable;
public class XLS_Reading_Util {
    public static Object[][] getData1(String sheetName,Xls_Reader xls, String testName){

        int testStartRowNum=1;
        while(!xls.getCellData(sheetName, 0, testStartRowNum).equals(testName)){
            testStartRowNum++;
        }
        //System.out.println("Test starts from row - "+ testStartRowNum);
        int colStartRowNum=testStartRowNum+1;
        int dataStartRowNum=testStartRowNum+2;
        int rows=0;
        while(!xls.getCellData(sheetName, 0, dataStartRowNum+rows).equals("")){
            rows++;
        }

        int cols=0;
        while(!xls.getCellData(sheetName, cols, colStartRowNum).equals("")){
            cols++;
        }

        Object[][] data = new Object[rows][1];
        int dataRow=0;
        Hashtable<String,String> table=null;
        for(int rNum=dataStartRowNum;rNum<dataStartRowNum+rows;rNum++){
            table = new Hashtable<String,String>();
            for(int cNum=0;cNum<cols;cNum++){
                String key=xls.getCellData(sheetName,cNum,colStartRowNum);
                String value= xls.getCellData(sheetName, cNum, rNum);
                table.put(key, value);
            }
            data[dataRow][0] =table;
            dataRow++;
        }
        return data;
    }

}
