package org.tech;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.Test;
import org.pojo.Flipkartpojo;

import com.ama.Baseclass;

public class Junitflipkart extends Baseclass {
	
	@BeforeClass
	public static void beforeRunAllTest() {
		
		alaunchedgebowser();
		amax();
		apassurl("https://www.flipkart.com/");
	}
	@AfterClass
	public static void afterRunAllTest() {

	} 
	
	@After
	public void afterruneachtest() throws InterruptedException {
		atimedelay(3000);
	}
	Flipkartpojo f= new Flipkartpojo();
	@Test
	public void Tc1() throws InterruptedException {
		aactions(f.getElectronic(), driver);
		aactions(f.getLapdesElectronic(), driver);
		aclick(f.getPopularity());
		aclick(f.getSamsunglappopular());
		awindowshandles();
		atimedelay(3000);
		aclick(f.getDeliverypin());
		asendkeys(f.getDeliverypin(), "606604");
		agettext(f.getDeliveryby());
		aclick(f.getAddtocart());
		agettext(f.getMsgwarAddquatity());
		aclick(f.getAddquatity());
		agettext(f.getMsgaddquatity());
		aclick(f.getSaveforlater());
		agettext(f.getMsgsaveforlater());
		aclick(f.getRemove());
		agettext(f.getMsgRemove());
		agettext(f.getFinalMsg());
	}
	
	
	
	
}
