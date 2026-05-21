    package api.utilities;

	import java.awt.Desktop;
	import java.io.File;
	import java.io.IOException;
	import java.text.SimpleDateFormat;
	import java.util.Date;
	import java.util.List;

	import org.testng.ITestContext;
	import org.testng.ITestListener;
	import org.testng.ITestResult;

	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.ExtentTest;
	import com.aventstack.extentreports.Status;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;
	import com.aventstack.extentreports.reporter.configuration.Theme;



	public class ExtentRepoatUtility implements ITestListener {
	  public ExtentSparkReporter spartReporter;
	  public ExtentReports extent;
	  public ExtentTest test;
	  String repName;
	  @Override
	  public void onStart(ITestContext textcontext)
	  {
		  String timestamp=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		  repName="Test-report"+timestamp+".html";
		  spartReporter=new ExtentSparkReporter(".//reports//"+repName);
		  spartReporter.config().setDocumentTitle("RestAssuredAutomationProject");
		  spartReporter.config().setReportName("Pet Store Users API");
		  spartReporter.config().setTheme(Theme.DARK);
		  extent=new ExtentReports();
		  extent.attachReporter(spartReporter);
		  extent.setSystemInfo("Application","Pet Store Users API");
		  extent.setSystemInfo("User Name",System.getProperty("user.name"));
		  extent.setSystemInfo("Environment","QA");
		  String os=textcontext.getCurrentXmlTest().getParameter("os");
		  extent.setSystemInfo("operating system",os);
		  String browser=textcontext.getCurrentXmlTest().getParameter("brwser");
		  extent.setSystemInfo("Browser name", browser);
		  List<String> includedGroups=textcontext.getCurrentXmlTest().getIncludedGroups();
		  if(!includedGroups.isEmpty())
		  {
			  extent.setSystemInfo("Groups name",includedGroups.toString()); 
		  }
	  }
	  @Override
	  public void onTestSuccess(ITestResult result)
	  {
		  test=extent.createTest(result.getName());
		  test.assignCategory(result.getMethod().getGroups());
		  test.log(Status.PASS,result.getName()+"got succefully executed");
	  }
	  @Override
	  public void onTestFailure(ITestResult result)
	  {
		  test=extent.createTest(result.getName());
		  test.assignCategory(result.getMethod().getGroups());
		  test.log(Status.FAIL,result.getName()+"got failed");
		  test.log(Status.INFO, result.getThrowable().getMessage());
		  //String filePath=new BaseTest().captureScreenshot(result.getName());
		//  test.addScreenCaptureFromPath(filePath);
	  }
	  @Override
	  public void onTestSkipped(ITestResult result)
	  {
		  test=extent.createTest(result.getTestClass().getName());
		  test.assignCategory(result.getMethod().getGroups());
		  test.log(Status.SKIP,result.getName()+"got skipped");
		  test.log(Status.INFO,result.getThrowable().getMessage());
	  }
	  @Override
	  public void onFinish(ITestContext testcontext)
	  {
		  extent.flush();
		  String filepath=System.getProperty("User.dir")+"//reports//"+repName;
		  File extentpath=new File(filepath);
		  try {
			Desktop.getDesktop().browse(extentpath.toURI());
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		  }
	}

