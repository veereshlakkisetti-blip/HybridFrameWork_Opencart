package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders 


{

	//DataProvider 1
	
	@DataProvider(name="LoginData")
	public String [][] getData() throws IOException

	{
		String path=System.getProperty("user.dir") +"/testData/OpencardLoginData.xlsx"; //taking XLfile  from data
		ExcelUtilities xlutil=new ExcelUtilities(path);// Creating an object for XLutilities
		
		int totalrows=xlutil.getRowCount("sheet1");
		
		int totalcols=xlutil.getCellCount("sheet1", 1);
		
		String logindata [][]=new String [totalrows][totalcols]; //Created for two dimentional array
		for(int i=1;i<=totalrows;i++)  //1 // Read the data from  excel and storing in two dimentiona array
		{
			for(int j=0;j<totalcols;j++)  // i is row j is col
				{
				
				logindata[i-1][j]= xlutil.getCellData("sheet1", i, j); // 1,0
			}
		}
		return logindata;// returninng two dimentinoal array
	}
	
}
