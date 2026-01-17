package day48_mypractice;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelDataREading {

	public static void main(String[] args) throws Throwable {
		FileInputStream file = new FileInputStream(".//testdata//data.xlsx");
		
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		
		XSSFSheet sheet= workbook.getSheetAt(0);
		
		int totalrows= sheet.getLastRowNum();
		int totalcol=sheet.getRow(0).getLastCellNum();
		
		System.out.println("total no of rows are: "+ totalrows);
		System.out.println("total no of columns are: "+totalcol);
		
		for(int r=0; r<=totalrows; r++)
		{
			XSSFRow currentRow=sheet.getRow(r);
			{
				for(int c=0; c<totalcol; c++)
				{
					XSSFCell cell=currentRow.getCell(c);
					System.out.print(cell.toString()+"\t");
				}
				System.out.println();
			}
		}
		
		workbook.close();
		file.close();
	}

}
