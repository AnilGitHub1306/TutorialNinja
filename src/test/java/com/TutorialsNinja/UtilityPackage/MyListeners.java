package com.TutorialsNinja.UtilityPackage;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.TutorialsNinja.BasePackage.BaseClass;

public class MyListeners extends BaseClass implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		log.info("Execution started for test: "+result.getMethod().getMethodName());
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		log.info("Test pass for test: "+result.getMethod().getMethodName());
	}

	@Override
	public void onTestFailure(ITestResult result) {
		log.info("Test failed for test: "+result.getMethod().getMethodName());
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		log.info("Test skipped for test: "+result.getMethod().getMethodName());
	}

	@Override
	public void onStart(ITestContext context) {
		log.info("----- Test execution started -----");
	}

	@Override
	public void onFinish(ITestContext context) {
		log.info("----- Test execution finished -----");
	}

}
