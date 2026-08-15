package com.demoblaze.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.demoblaze.base.BaseClass;
import com.demoblaze.utils.ScreenshotUtils;

public class TestListener implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {

	    System.out.println(
	            "TEST FAILED: " + result.getName());

	    Object testInstance = result.getInstance();

	    if (testInstance instanceof BaseClass) {

	        BaseClass baseClass =
	                (BaseClass) testInstance;

	        System.out.println(
	                "Capturing screenshot for: "
	                        + result.getName());

	        ScreenshotUtils.attachScreenshotToAllure(
	                baseClass.getDriver(),
	                result.getName());

	        System.out.println(
	                "Screenshot processing completed for: "
	                        + result.getName());
	    }
	}

    @Override
    public void onTestSuccess(ITestResult result) {

        System.out.println(
                "TEST PASSED: " + result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        System.out.println(
                "TEST SKIPPED: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {

        System.out.println(
                "TEST SUITE STARTED: "
                        + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {

        System.out.println(
                "TEST SUITE FINISHED: "
                        + context.getName());
    }
}