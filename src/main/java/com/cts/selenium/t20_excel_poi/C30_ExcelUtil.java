package com.cts.selenium.t20_excel_poi;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class C30_ExcelUtil {
    public static void readExcelData(String testCaseName){
        //try with resource
        try(FileInputStream fis=new FileInputStream("testdata/purchaseapp.testdata.xlsx")){
            Workbook wb= WorkbookFactory.create(fis);
            Sheet s=wb.getSheet("Sheet1");
            //wb.getSheetAt(0);   ->  This also works instead of the above line.
            //Sheet s=wb.getSheetAt(0);
            int rowCount=s.getPhysicalNumberOfRows();
            for(int eachRow=1; eachRow<rowCount; eachRow++){
                Row r=s.getRow(eachRow);
                int cellCount=r.getPhysicalNumberOfCells();
                String tcn=r.getCell(2).getStringCellValue().trim().replaceAll(" ","").toLowerCase();
                String tcnrunStatus=r.getCell(3).getStringCellValue().trim().toLowerCase();
                if(tcn.equalsIgnoreCase(testCaseName.toLowerCase()) && tcnrunStatus.equalsIgnoreCase("y")){
                    for(int eachCell=4; eachCell<cellCount; eachCell++){
                        String celldata=r.getCell(eachCell).getStringCellValue();
                        System.out.println(celldata+"\t");
                    }
                    System.out.println();
                }
            }


        }
        catch (IOException e) {
            throw new RuntimeException(e);
        }

    }
    public static void main(String args[]){
        C30_ExcelUtil.readExcelData("verifyHomePageTitle");
    }

}
