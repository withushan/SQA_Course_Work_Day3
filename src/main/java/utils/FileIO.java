package utils;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class FileIO {

    public static List<Map<String, String>> readExcelData(String path, String sheetname) throws IOException {


        List<Map<String, String>> returnDataList = new ArrayList<>();
        List<String> headers = new ArrayList<>();
        XSSFWorkbook xssfWorkbook = new XSSFWorkbook(path);
        XSSFSheet xssfSheet = xssfWorkbook.getSheet(sheetname);


        IntStream.range(0, xssfSheet.getLastRowNum() + 1).forEach((index) -> {
//            System.out.println(index);
            XSSFRow xssfRow = xssfSheet.getRow(index);
            if (index == 0) {

                IntStream.range(0, xssfRow.getLastCellNum()).forEach((colIndex) -> {
                    ;
                    XSSFCell xssfCell = xssfRow.getCell(colIndex);
//                    System.out.print(xssfCell.getStringCellValue() + " ");
                    headers.add(xssfCell.getStringCellValue());
                });
            } else {
                Map<String, String> rowData = new HashMap<>();
                IntStream.range(0, xssfSheet.getLastRowNum()).forEach(colIndex -> {
                    IntStream.range(0, xssfRow.getLastCellNum()).forEach((cellIn) -> {
                        ;
                        XSSFCell xssfCell = xssfRow.getCell(cellIn);
//                    System.out.print(xssfCell.getStringCellValue() + " ");
                        rowData.put(headers.get(cellIn), xssfCell.getStringCellValue());
                    });
                });
                returnDataList.add(rowData);
            }
        });

        return returnDataList;
    }

    public static void main(String[] args) throws IOException {
        FileIO.readExcelData("D:\\SQA_COURSE_Work\\SQA_Course_Work_Day3\\src\\test\\resources\\TestData\\Authentication.xlsx","Sheet1");
    }
}
