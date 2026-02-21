package test;

import java.io.IOException;

import org.testng.annotations.Test;

import base.Bases;

import page.Pagess;

public class Tests extends Bases {
	@Test
	public void tt() throws IOException {
		Pagess ob= new Pagess(driver);
		ob.title();
		//ob.tab();
		ob.enroll();
		ob.fill("Abhinav", "pm", "abhinav@gmail.com", "98373242", "ekm", "thanku");
		ob.drop();
		ob.url();
		ob.screen();
		
	
	
		
	}

}
