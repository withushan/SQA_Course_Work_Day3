package com.ucsc.test.authentication;

import com.ucsc.test.BaseTest;
import org.testng.annotations.BeforeClass;

public class AuthBaseTest extends BaseTest {

    @BeforeClass
    public void readDataSourcePath(){
        dataSourcePath = "D:\\SQA_COURSE_Work\\SQA_Course_Work_Day3\\src\\test\\resources\\TestData\\Authentication.xlsx";

    }
}
