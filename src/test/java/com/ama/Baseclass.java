package com.ama;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Baseclass {
	public static WebDriver driver;
	public static JavascriptExecutor j;
	public static Alert b;
	public static TakesScreenshot ts;
	public static File ss;
	public static File ssdestination;
	public static Set<String> allwindowid;
	public static Select s;
	public static WebElement element;
	public static WebElement dropDown;
	public static WebDriverWait w;
	public static WebElement location;
	public static Actions a;
	public static Robot r;
	public static FileInputStream is;
	public static Workbook wb;
	public static Row ro;
	public static Cell c;
	public static Sheet sh;
	
	public static void alaunchedgebowser() {
		 driver = new EdgeDriver();
	}
	public static void alaunchchromebowser() {
		driver = new ChromeDriver();
	}
	public static void alaunchfirefoxbowser() {
		driver = new FirefoxDriver();
	}
	public static void alaunchinternetexplorerbowser() {
		driver = new InternetExplorerDriver();
	}
	public static void apassurl(String url) {
		driver.get(url);
	}
	public static void amax() {
		driver.manage().window().maximize();
	}
	public static void asendkeys(WebElement element, String input) {
		element.sendKeys(input);
	}
	public static void asendkeyswithexceldata(WebElement element,int row, int cell) throws IOException {
		element.sendKeys(aexcel(row, cell));
	}
	public static void aclick(WebElement element) {
		element.click();
	}
	public static void aclose() {
		driver.close();
	}
	public static void aquit() {
		driver.quit();
	}
	public static void agettitle(String input) {
		driver.get(input);
	}	
	public static void agetcurrenturl(String currenturl) {
		driver.getCurrentUrl();
	}
	public static void agettext(WebElement printtext) {
	String text = printtext.getText();
	System.out.println(text);
	}
	public static void anavigateto(String url) {
		driver.navigate().to(url);
	}
	public static void arefresh() {
		driver.navigate().refresh();
	}
	public static void aback() {
		driver.navigate().back();
	}
	public static void aforward() {
		driver.navigate().forward();
	}
	public static void agettagname(WebElement element,String input) {
		element.getTagName();
	}
	
	public static void ajavascriptexecutor(WebElement element,String input) {
		j.executeScript(input, element);
	}
	public static  void ajavascriptexecutorclick(WebElement element,String input) {
		j.executeScript(input,element);
	} 
	public static void asimplealert() {
		b=driver.switchTo().alert();
	}
	public static void asimpleacceptalert() {
		b.accept();
	}
	public static void asimpleconformpromptdismissalert() {
		b.dismiss();
	}
	public static void apromptalert() {
		b=driver.switchTo().alert();
	}
	public static void apromptalertsendkeys(String input) {
		b.sendKeys(input);
	}
	public static void apromptalertaccept() {
		b.accept();
	}
	public static void atakescreenshot() {
		ts=(TakesScreenshot) driver;
	}
	public static void agetScreenshottype() {
		ss= ts.getScreenshotAs(OutputType.FILE);
	}
	public static void afilepath(String input) {
		ssdestination=new File(input);
	}
	public static void acopyfile() throws IOException {
		
	}
	public static void aframe(WebElement element) {
		driver.switchTo().frame(element);
	}
	public static void aframeinput(String input) {
		driver.switchTo().frame(input);
	}
	public static void aframeindex() {
		driver.switchTo().frame(0);
	}
	public static void awindow() {
		driver.getWindowHandle();
	}
	public static void aallwindowid() {
		allwindowid=driver.getWindowHandles();
	}
	public static void awindowurl(String url) {
		driver.switchTo().window(url);
	}
	public static void awindowtitle(String title) {
		driver.switchTo().window(title);
	}
	public static void awindowshandles() {
		String parentwindowid = driver.getWindowHandle();
		Set<String> allwindowid = driver.getWindowHandles();
		for (String windowid : allwindowid) {
			if (!parentwindowid.equals(windowid)) {
				driver.switchTo().window(windowid);
			}
			
		}
	}
	public static void atimedelay(int values) throws InterruptedException {
		Thread.sleep(values);
	}
	public static void aselect(WebElement element) {
		s=new Select(element);
	}
	public static void aselectbyvisibletext(String locator) {
		s.selectByVisibleText(locator);
	}
	public static void aselectbyvalue(String locator) {
		s.selectByValue(locator);
	}
	public static void aselectbcontainsyvisibletext(String locator) {
		s.selectByContainsVisibleText(locator);
	}
	public static void aselectbyindex() {
		s.selectByIndex(0);
	}
	public static void aismultiple() {
		s.isMultiple();
	}
	public static void agetoptions() {
		s.getOptions();
	}
	public static void agetallselectedoptions() {
		s.getAllSelectedOptions();
	}
	public static void agetFirstselectedoptions() {
		s.getFirstSelectedOption();
	}
	public static void adeselectbycontainsvisibletext(String locator) {
		s.deSelectByContainsVisibleText(locator);
	}
	public static void adeselectbyIndex(String locator) {
		s.deselectByIndex(0);
	}
	public static void adeselectbyvalue(String locator) {
		s.deselectByValue(locator);
	}
	public static void adeselectbyvisibletext(String locator) {
		s.deselectByVisibleText(locator);
	}
	public static void adeselectall() {
		s.deselectAll();
		}
	public static void aimplycitlywaits(int values) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(values));
	}
	public static void aexplicitwaits(String input) {
		w= new WebDriverWait(driver,Duration.ofSeconds(10));
		location.sendKeys(input);
	}
	public static void aactions(WebElement element, WebDriver driver) {
		a=new Actions(driver);
		a.moveToElement(element).click().perform();
	}
	public static void adraganddrop(WebElement element) {
		a.dragAndDrop(element, element).perform();
	}
	public static void acontextclick(WebElement element) {
		a.contextClick().perform();
	}
	public static void adoubleclick(WebElement element) {
		a.doubleClick().perform();
	}
	public static void arobot() throws AWTException {
		r=new Robot();
	}
	public static void aenter(WebElement a) {
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		a.click();
	}
	public static void aup(WebElement a) {
		r.keyPress(KeyEvent.VK_UP);
		r.keyRelease(KeyEvent.VK_UP);
		a.click();
	}
	public void adown(WebElement a) {
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		a.click();
	}
	public static void aleft(WebElement a) {
		r.keyPress(KeyEvent.VK_LEFT);
		r.keyRelease(KeyEvent.VK_LEFT);
		a.click();
	}
	public static void aright(WebElement a) {
		r.keyPress(KeyEvent.VK_RIGHT);
		r.keyRelease(KeyEvent.VK_RIGHT);
		a.click();
	}
	public static void aalt(WebElement a) {
		r.keyPress(KeyEvent.VK_ALT);
		r.keyRelease(KeyEvent.VK_ALT);
		a.click();
	}
	public static void acontrol(WebElement a) {
		r.keyPress(KeyEvent.VK_CONTROL);
		r.keyRelease(KeyEvent.VK_CONTROL);
		a.click();
	}
	public static void ashift(WebElement a) {
		r.keyPress(KeyEvent.VK_SHIFT);
		r.keyRelease(KeyEvent.VK_SHIFT);
		a.click();
	}
	public static void acapslock(WebElement a) {
		r.keyPress(KeyEvent.VK_CAPS_LOCK);
		r.keyRelease(KeyEvent.VK_CAPS_LOCK);
		a.click();
	}
	public static void atab(WebElement a) {
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
		a.click();
	}
	public static void afileinputsteam() throws FileNotFoundException {
		is = new FileInputStream(ssdestination);
	}
	public static void aworkbook() throws IOException {
		wb = new XSSFWorkbook(is);
	}
	public static void asheet(String input) {
		sh= wb.getSheet(input);
	}
	public static void arow(int i) {
		ro = sh.getRow(i);
	}
	public static void acell(int i) {
		c = ro.getCell(i);
	}
	public static void aprintline() {
		System.out.println(c);
	}
	public static String aexcel(int row, int cell) throws IOException{
		File file= new File(System.getProperty("user.dir")+"\\Data\\Database1.xlsx");
		FileInputStream n = new FileInputStream(file);
		Workbook w= new XSSFWorkbook(n);
		Sheet s = w.getSheet("Login");
		Row r = s.getRow(row);
		Cell c = r.getCell(cell);
		int cellType = c.getCellType();
		String value;
		if (cellType==1) {
			value=c.getStringCellValue();
		}
		else if (DateUtil.isCellDateFormatted(c)) {
			Date date = c.getDateCellValue();
			SimpleDateFormat sim= new SimpleDateFormat("dd/MM/yyyy");
			value= sim.format(date);
		}
		else {
			double dd = c.getNumericCellValue();
			long l=(long)dd;
			value = String.valueOf(l);
		}
		return value;
	}
}
