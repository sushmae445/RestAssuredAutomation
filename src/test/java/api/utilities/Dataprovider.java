package api.utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;


public class Dataprovider {
	 @DataProvider(name="Data")
		public String[][] getAllData() throws IOException
		{
	    	String path=".//testdata//userdata.xlsx";
			XLutility excelutil=new XLutility(path);
			int rowCount= excelutil.rowCount("Sheet1");
			int cellCount=excelutil.cellCount("Sheet1", 1);
			String apidata[][]=new String[rowCount][cellCount];
			for(int i=1;i<=rowCount;i++)
			{
				for(int j=0;j<cellCount;j++)
				{
					apidata[i-1][j]=excelutil.getcellData("Sheet1",i,j);
				}
			}
			return apidata;
		}
	 
	 
	 @DataProvider(name="userNames")
		public String[] getuserNames() throws IOException
		{
	    	String path=".//testdata//userdata.xlsx";
			XLutility excelutil=new XLutility(path);
			int rowCount= excelutil.rowCount("Sheet1");
			String apidata[]=new String[rowCount];
			for(int i=1;i<=rowCount;i++)
			{
				
					apidata[i-1]=excelutil.getcellData("Sheet1",i,1);
				
			}
			return apidata;
		}
}
