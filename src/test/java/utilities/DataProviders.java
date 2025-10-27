package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="LoginData")
	public String[][] getData() throws IOException
	{
		String path=".\\testData\\Opencart_LoginData.xlsx";
		ExcelUtility ex=new ExcelUtility(path);
		int totalrows=ex.getRowCount();
		int totalcolumn=ex.getColumnCount();
		String data[][]=new String[totalrows][totalcolumn];
		for(int i=1;i<=totalrows;i++)
		{
			for(int j=0;j<totalcolumn;j++)
			{
				data[i-1][j]=ex.getDataFromExcel(i, j);
			}
		}
		return data;
	}
}
