package com.utililities;

import java.io.File;
	import java.io.IOException;
	import java.nio.file.Files;
	import java.nio.file.StandardCopyOption;
	import java.text.SimpleDateFormat;
	import java.util.Date;

	import org.openqa.selenium.OutputType;
	import org.openqa.selenium.TakesScreenshot;
	import org.openqa.selenium.WebDriver;

	public class ScreenShotUtils {

	    public static String captureScreenshot(WebDriver driver, String testName) {

	        if (driver == null) {
	            throw new RuntimeException("WebDriver is null. Cannot capture screenshot.");
	        }

	        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

	        String path = System.getProperty("user.dir")
	                + "/screenshots/"
	                + testName
	                + "_"
	                + timestamp
	                + ".png";

	        File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

	        File destination = new File(path);

	        try {
	            Files.copy(source.toPath(), destination.toPath(),
	                    StandardCopyOption.REPLACE_EXISTING);

	        } catch (IOException e) {
	            e.printStackTrace();
	        }

	        return path;
	    }
	}


