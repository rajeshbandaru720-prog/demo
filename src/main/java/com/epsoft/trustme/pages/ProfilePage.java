package com.epsoft.trustme.pages;

import java.util.Map;

import com.epsoft.trustme.excelUtils.ExcelDataProvider;
import com.microsoft.playwright.Page;

public class ProfilePage extends BasePage{

	public static Map<String, String> row = ExcelDataProvider.getLoginData().get(0);
	
	
  private final String EditProfileSumaryButton = "Edit";

	public ProfilePage(Page page) {
		super(page);
	}
	
	public void update_Profile_Summary() {
		//clickButtonByIMG(EditProfileSumaryButton);
		
		
	}

}
