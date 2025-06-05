package listernusingtakscreenshot;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class Screeshotfailedtestcases extends Baseclass implements ITestListener
{

	@Override
	public void onTestFailure(ITestResult result) {
		System.out.println(result.getTestContext().getName()+"_"+result.getMethod().getMethodName());
		Screenshotmethod(result.getTestContext().getName()+"_"+result.getMethod().getMethodName()+".jpg");
	}

}
