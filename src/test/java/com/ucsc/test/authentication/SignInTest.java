package com.ucsc.test.authentication;

import models.Login;
import org.testng.annotations.Test;

public class SignInTest extends AuthBaseTest{

    @Test(description = "TC_001", dataProvider = "commonDataProvider")
    public void verifyUserCanLoginWithCorrectUsernameAndPassword(Login login){

        System.out.println(login.getUsername() + " - " + login.getPassword());

    }
}
