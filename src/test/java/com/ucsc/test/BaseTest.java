package com.ucsc.test;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import utils.FileIO;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class BaseTest {


    protected  String dataSourcePath;

    @DataProvider
    public Object[][] commonDataProvider(Method method) throws Exception {



 //       System.out.println(method.getAnnotation(Test.class).description());
//        Class<?>[] paramtypes = method.getParameterTypes();
        Class<?> paramType = Arrays.stream(method.getParameterTypes()).findFirst().get();

 //       System.out.println(paramType);
 //       System.out.println(dataSourcePath);

        List<Map<String, String>> SourceData = FileIO.readExcelData(dataSourcePath, method.getAnnotation(Test.class).description());
        ObjectMapper objectMapper =  new ObjectMapper();
        Object[][] returnObject = new Object[SourceData.size()][1];

        IntStream.range(0, SourceData.size()).forEach(index -> {
            returnObject[index][0]  = objectMapper.convertValue(SourceData.get(index),paramType);
        });
        return returnObject;
    }
}
