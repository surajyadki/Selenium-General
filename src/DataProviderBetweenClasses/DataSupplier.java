package DataProviderBetweenClasses;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class DataSupplier {

	@DataProvider(name = "excelData")
	public String[][] testData() throws IOException {
		FileInputStream fis = new FileInputStream("./TestData/testData.xlsx");
		XSSFWorkbook book=new XSSFWorkbook(fis);
		XSSFSheet sheet = book.getSheet("Sheet1");
		int lastrow=sheet.getLastRowNum();
		short lastColumn = sheet.getRow(0).getLastCellNum();
		String cred[][] =new String[lastrow+1][lastColumn];
		for(int r=0;r<=lastrow;r++) {
			XSSFRow row=sheet.getRow(r);
			for(int c=0;c<lastColumn;c++)
			{
				XSSFCell cell=row.getCell(c);
				String val=cell.getStringCellValue();
				cred[r][c]=val;
				System.out.println(cred[r][c]);
			}
		}
		book.close();
		fis.close();
		return cred;
	}
}
