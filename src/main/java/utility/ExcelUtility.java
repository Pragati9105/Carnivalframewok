package utility;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

	public static final String FILE_PATH = System.getProperty("user.dir" + "/src/main/resources/LoginData1.xlsx");
	
	public static String getTestData(String testCaseName, String columnName) 
	{
		try(	FileInputStream fis = new FileInputStream(FILE_PATH);
				XSSFWorkbook workbook = new XSSFWorkbook((fis)) 
				{
					XSSFSheet sheet = workbook.getSheet("LoginData");
					if(sheet==null) {
						throw new RuntimeException("Sheet 'LoginData' not found");
					}
				}
				
	
	
		//EXCEL -> Workbook -> sheets -> rows and colums
		
	}
}
