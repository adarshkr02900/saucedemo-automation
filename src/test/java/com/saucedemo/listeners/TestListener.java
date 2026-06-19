package com.saucedemo.listeners;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.saucedemo.base.BaseTest;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        if (BaseTest.extent != null) {
            BaseTest.test = BaseTest.extent
                .createTest(result.getMethod()
                    .getMethodName());
        }
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        if (BaseTest.test != null) {
            BaseTest.test.pass("PASS");
        }
    }

    @Override
    public void onTestFailure(ITestResult result) {
        if (BaseTest.test == null && BaseTest.extent != null) {
            BaseTest.test = BaseTest.extent
                .createTest(result.getMethod()
                    .getMethodName());
        }

        if (BaseTest.test != null) {
            BaseTest obj = (BaseTest) result.getInstance();
            if (obj.driver != null) {
                String ss = ((TakesScreenshot) obj.driver)
                    .getScreenshotAs(OutputType.BASE64);
                BaseTest.test.fail(
                    result.getThrowable().getMessage(),
                    MediaEntityBuilder
                        .createScreenCaptureFromBase64String(ss)
                        .build());
            } else {
                BaseTest.test.fail(
                    result.getThrowable().getMessage());
            }
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (BaseTest.test != null) {
            BaseTest.test.skip("SKIP");
        }
    }

    @Override public void onStart(ITestContext c) {}
    @Override public void onFinish(ITestContext c) {}
}