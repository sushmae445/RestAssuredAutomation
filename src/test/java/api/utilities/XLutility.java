package api.utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XLutility {
	public XSSFRow row;
	public XSSFCell cell;
	public String path;
	public XSSFSheet sheet;
	public XSSFWorkbook workbook;
	public FileInputStream fi;
	public FileOutputStream fo;
	
	public XLutility (String path)
	{
		this.path=path;
	}
	public int rowCount(String sheetName) throws IOException
	
	{
        fi=new FileInputStream(path);
        workbook=new XSSFWorkbook(fi);
        sheet=workbook.getSheet(sheetName);
		int Numberofrow=sheet.getPhysicalNumberOfRows();
		return Numberofrow;
	}
    public int cellCount(String sheetName,int rowNum) throws IOException
	
	{
        fi=new FileInputStream(path);
        workbook=new XSSFWorkbook(fi);
        sheet=workbook.getSheet(sheetName);
		row=sheet.getRow(rowNum);
		int cellnum=row.getPhysicalNumberOfCells();
		return cellnum;
	 }

	public String getcellData(String Sheet,int rownum,int cellNum) throws IOException {
		
		
        fi=new FileInputStream(path);
        workbook=new XSSFWorkbook(fi);
	    sheet =workbook.getSheet(Sheet); 
	    row=sheet.getRow(rownum);
	    cell=row.getCell(cellNum);
	    String value="";

				if(cell.getCellType()==CellType.STRING)
				{
					String cellVal=cell.getStringCellValue();
			value= cellVal;
				}
				else if(cell.getCellType()==CellType.NUMERIC)
				{
					if(DateUtil.isCellDateFormatted(cell))
					{
						SimpleDateFormat sf=new SimpleDateFormat("dd-MM-yyyy");
						value=sf.format(cell.getDateCellValue());
					}
					else
					{
					value= Long.toString((long)cell.getNumericCellValue());
					}
				}
	return value;
	}

}
