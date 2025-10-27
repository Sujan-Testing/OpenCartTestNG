package utilities;


import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility 
{
	public XSSFWorkbook wb;
	public XSSFSheet ws;
	public XSSFRow row;
	public XSSFCell cell;
	String path;
	ExcelUtility(String path)
	{
		this.path=path;
	}
	
	public int getRowCount() throws IOException
	{
		FileInputStream fi=new FileInputStream(path);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet("Sheet1");
		int rowcount=ws.getLastRowNum();
		wb.close();
		fi.close();
		return rowcount;
	}
	
	public int  getColumnCount() throws IOException
	{
		FileInputStream fi=new FileInputStream(path);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet("Sheet1");
		row=ws.getRow(0);
		int columnNumber=row.getLastCellNum();
		wb.close();
		fi.close();
		return columnNumber;
	}
	
	public String getDataFromExcel(int r, int c) throws IOException
	{
		FileInputStream fi=new FileInputStream(path);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet("Sheet1");
		row=ws.getRow(r);
		cell=row.getCell(c);
		String data=cell.toString();
		return data;
	}
}
