package utils;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtilis {

	private static Workbook workbook;
	private static Sheet sheet;
	
	public ExcelUtilis(String excelPath,String sheetName) {
		try {
			FileInputStream fis=new FileInputStream(excelPath);
			workbook=new XSSFWorkbook(fis);
			sheet=workbook.getSheet(sheetName);
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public static Object[][] getSheetData(String path,String sheetName){
		
		ExcelUtilis excel=new ExcelUtilis(path,sheetName); 
		int rowCount=excel.getRowCount();
		int colCount=excel.getColCount();
		
		Object[][] data = new Object[rowCount-1][colCount];
		
		for(int i=1;i<rowCount;i++) {
			for(int j=0;j<colCount;j++) {
				data[i-1][j]=excel.getCellData(i, j);
			}
		}
		return data;
	}
	public int getRowCount() {
		return sheet.getPhysicalNumberOfRows();
	}
	
	public int getColCount() {
		return sheet.getRow(0).getPhysicalNumberOfCells();
	}
	public String getCellData(int rowNum,int colNum) {
		Cell cell=sheet.getRow(rowNum).getCell(colNum);
		return formatCell(cell);
		
	}
	private String formatCell(Cell cell) {
		DataFormatter formatter=new DataFormatter();
		return formatter.formatCellValue(cell);
	}
}
