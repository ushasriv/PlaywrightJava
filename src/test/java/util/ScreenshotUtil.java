package util;

import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.microsoft.playwright.Page;

public class ScreenshotUtil {

	public static String takeScreenshot(Page page, String testName)
	{
		String timestamp = new SimpleDateFormat("dd.MM.yyyy_HH.mm.ss").format(new Date());
		String projectPath = System.getProperty("user.dir")+"\\test-output\\screenshots\\" + testName + "-" + timestamp + ".png";
		page.screenshot(new Page.ScreenshotOptions().setPath(Paths.get(projectPath)).setFullPage(false));
		return projectPath;
	}
}
