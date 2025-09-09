package org.pojo;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindAll;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.ama.Baseclass;

public class Flipkartpojo extends Baseclass {
	public Flipkartpojo() {
	PageFactory.initElements(driver, this);
	}
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//span[text()='Electronics']"),
		@FindBy(xpath="//img[@alt='Electronics']")
	})private WebElement Electronic;
	
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//a[text()='Laptop and Desktop']"),
		@FindBy(xpath="//a[@class='_1BJVlg_11MZbx']")

	})private WebElement lapdesElectronic;
	
	public WebElement getLapdesElectronic() {
		return lapdesElectronic;
	}
	
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//div[text()='Popularity']")
		

	})private WebElement Popularity;
	
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//img[@alt='Acer Aspire 3 Intel Celeron Dual Core - (8 GB/128 GB SSD/Windows 11 Home) A311-45 Thin and Light Lapto...']"),
		@FindBy(xpath="//div[text()='Acer Aspire 3 Intel Celeron Dual Core - (8 GB/128 GB SSD/Windows 11 Home) A311-45 Thin and Light Lapto...']"),
		@FindBy(xpath="//div[text()='₹₹14,990']")

	})private WebElement Samsunglappopular;
	
	@CacheLookup
	@FindAll({
		//@FindBy(xpath="//input[@placeholder='Enter Delivery Pincode']"),
		@FindBy(id="pincodeInputId")
		

	})private WebElement Deliverypin;
	
	@CacheLookup
	@FindAll({
	@FindBy(xpath="//span[text()='Check']")
	

})private WebElement Check;

	
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//div[text()='Delivery by']"),
		@FindBy(xpath="//span[text()='20 Aug, Wednesday']")
		
})private WebElement Deliveryby;
	
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//button[@class='QqFHMw vslbG+ In9uk2 JTo6b7']"),
		@FindBy(xpath="//button[@class='QqFHMw vslbG+ In9uk2']"),
		@FindBy(xpath="//button[text()='Add to cart']")
		
})private WebElement Addtocart;
	
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//div[text()='Product is now out of stock.']")

})private WebElement msgwarAddquatity;
	

	public WebElement getMsgwarAddquatity() {
		return msgwarAddquatity;
	}
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//button[text()='+']"),
		@FindBy(xpath="//div[@class='atHedL']")

})private WebElement Addquatity;
	 
	
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//div[@class='eIDgeN']")

})private WebElement Msgaddquatity;
	
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//div[text()='Save for later']")

})private WebElement Saveforlater;
	
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//div[@class='vgqc5l']")

})private WebElement Msgsaveforlater;
	
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//div[text()='Remove']")

})private WebElement Remove;
	
	@CacheLookup
	@FindAll({
		@FindBy(xpath="(//div[text()='Remove'])[1]")

})private WebElement IndexRemove;
	
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//div[@class='kPozUL'")

})private WebElement MsgRemove;
	
	@CacheLookup
	@FindAll({
		@FindBy(xpath="//div[text()='Missing Cart items?']"),
		@FindBy(xpath="@FindBy(xpath=\"//div[text()='Missing Cart items?']\")")
		
	})private WebElement FinalMsg;

	public WebElement getElectronic() {
		return Electronic;
	}

	public WebElement getPopularity() {
		return Popularity;
	}

	public WebElement getSamsunglappopular() {
		return Samsunglappopular;
	}

	public WebElement getDeliverypin() {
		return Deliverypin;
	}

	public WebElement getCheck() {
		return Check;
	}

	public WebElement getDeliveryby() {
		return Deliveryby;
	}

	public WebElement getAddtocart() {
		return Addtocart;
	}

	public WebElement getAddquatity() {
		return Addquatity;
	}

	public WebElement getMsgaddquatity() {
		return Msgaddquatity;
	}

	public WebElement getSaveforlater() {
		return Saveforlater;
	}

	public WebElement getMsgsaveforlater() {
		return Msgsaveforlater;
	}

	public WebElement getRemove() {
		return Remove;
	}

	public WebElement getIndexRemove() {
		return IndexRemove;
	}

	public WebElement getMsgRemove() {
		return MsgRemove;
	}

	public WebElement getFinalMsg() {
		return FinalMsg;
	}


	}



