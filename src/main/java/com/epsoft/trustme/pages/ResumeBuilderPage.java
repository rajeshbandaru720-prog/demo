package com.epsoft.trustme.pages;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Map;

import com.epsoft.trustme.excelUtils.ExcelDataProvider;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;


public class ResumeBuilderPage extends BasePage {
	public static Map<String, String> row = ExcelDataProvider.getResumeBuilderData().get(0);
	 
    private final String resumeBuilder = "Resume Builder";
    private final String copyLinkBtn   = "Copy link";
    private final String successMsg    = "Link copied to clipboard!";
    private final String resumeFile = row.get(ExcelDataProvider.COL_RESUME_FILE);
    private final String viewResumeHistoryBtn     = "View Resume History";
    private final String deleteText               = "Delete";
    private final String confirmDeleteBtn         = "Yes, Delete";
    private final String backButton               = "Back";
    private final String ellipsisIcon             = "span[aria-label='ellipsis']";
    private final String uploadBtn                = "upload";
    private final String uploadResumeBtn          = "Upload Resume";
    private final String continueBtn              = "Continue";
    private final String overrideResumeCheckbox   = "Override existing resume data";
    private final String fileUploadInput          = "input[type='file']";
    private final String uploadSuccessMsg         = "Resume uploaded successfully";
    private final String resumeLimitMsg           = "resume count";
    private final String cancelUploadBtn = ".btn-cancel-custom";
    private final String publishBtn = "Publish";
    private final String publishSuccessMsg = "Resume published successfully";
    private final String publishLimitMsg =
            "The published resume count is reached at most. Please remove a resume and publish again.";
    private final String previewBtn = "eye";
    private final String downloadPdfBtn = "file-pdf Download PDF";
    private final String downloadSuccessMsg = "Resume downloaded successfully!";
    private final String resumePreviewUrl = "resume-preview";
    
    public ResumeBuilderPage(Page page) {
        super(page);
    }
    public void clickResumeBuilder() {
        page.getByText(resumeBuilder).click();
    }
 
    public void clickShareIcon() {
        page.locator("svg[data-icon='share-alt']").click();
    }
 
    public void clickCopyLink() {
        page.getByRole(AriaRole.BUTTON,
                new Page.GetByRoleOptions().setName(copyLinkBtn)).click();
    }
 
    public void validateCopyLinkSuccess() {
 
        try {
            page.waitForSelector("text=Link copied to clipboard!",
                    new Page.WaitForSelectorOptions().setTimeout(5000));
 
            boolean isDisplayed = page.getByText(successMsg).isVisible();
 
            if (!isDisplayed) {
                throw new RuntimeException("Copy link success message not displayed");
            }
 
        } catch (Exception e) {
            throw new RuntimeException("Copy link success message not displayed");
        }
    }
 
    public void closeSharePopup() {
        page.locator("button[aria-label='Close']").click();
    }
    
	public void deleteLastResumeFromHistory() {

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(viewResumeHistoryBtn)).click();

		page.waitForTimeout(2000);

		page.locator(ellipsisIcon).last().click();
		page.waitForSelector("text=" + deleteText);
		page.getByText(deleteText).click();

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(confirmDeleteBtn)).click();

		page.waitForTimeout(2000);

		page.getByRole(AriaRole.IMG, new Page.GetByRoleOptions().setName(backButton)).click();
	}

	public void closeUploadModal() {


		page.locator(cancelUploadBtn).locator(":visible").click();

		page.waitForSelector(".ant-modal-wrap", new Page.WaitForSelectorOptions()
				.setState(com.microsoft.playwright.options.WaitForSelectorState.HIDDEN).setTimeout(15000));

		page.waitForTimeout(1000);
	}

	public void uploadResume() {

		performUpload();

		page.waitForFunction(
				"() => document.body.innerText.includes('Resume uploaded successfully') || "
						+ "document.body.innerText.toLowerCase().includes('resume count')",
				null, new Page.WaitForFunctionOptions().setTimeout(20000));

		boolean isSuccess = page.locator("text=" + uploadSuccessMsg).count() > 0;

		boolean isLimit = page.locator("text=" + resumeLimitMsg).count() > 0;

		if (isSuccess) {
			return;
		}

		if (isLimit) {
			closeUploadModal();
			deleteLastResumeFromHistory();

			page.waitForTimeout(2000);

			performUpload();

			page.waitForSelector("text=" + uploadSuccessMsg, new Page.WaitForSelectorOptions().setTimeout(20000));
			return;
		}

		throw new RuntimeException("Upload failed");
	}

	private void performUpload() {

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(uploadBtn).setExact(true)).click();

		Path filePath = Paths.get(resumeFile.trim());

		if (!filePath.toFile().exists()) {
			throw new RuntimeException("Resume file not found: " + filePath);
		}

		page.locator(fileUploadInput).setInputFiles(filePath);

		page.getByRole(AriaRole.CHECKBOX, new Page.GetByRoleOptions().setName(overrideResumeCheckbox)).check();

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(uploadResumeBtn)).click();

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(continueBtn)).click();
	}

	public void validateResumeUploadSuccess() {

		page.waitForSelector("text=" + uploadSuccessMsg, new Page.WaitForSelectorOptions().setTimeout(5000));

		if (!page.getByText(uploadSuccessMsg).isVisible()) {
			throw new RuntimeException("Resume upload failed");
		}
	}
	
	private void attemptPublish() {

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("cloud-upload Publish")).click();

		page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(publishBtn).setExact(true)).click();
	}

	public void publishResumeWithValidation() {

		attemptPublish();

		page.waitForFunction(
				"() => document.body.innerText.includes('Resume published successfully') || "
						+ "document.body.innerText.includes('The published resume count is reached at most')",
				null, new Page.WaitForFunctionOptions().setTimeout(20000));

		boolean isSuccess = page.locator("text=" + publishSuccessMsg).count() > 0;

		boolean isLimit = page.locator("text=" + publishLimitMsg).count() > 0;

		if (isSuccess) {
			return;
		}

		if (isLimit) {

			deleteLastResumeFromHistory();

			page.waitForTimeout(2000);

			attemptPublish();

			page.waitForSelector("text=" + publishSuccessMsg, new Page.WaitForSelectorOptions().setTimeout(20000));

			return;
		}

		throw new RuntimeException("Publish failed");
	}
	
	public void previewAndDownloadResume() {

		Page previewPage = page.waitForPopup(() -> {

			page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(previewBtn)).click();
		});

		previewPage.waitForURL("**" + resumePreviewUrl + "**");

		previewPage.waitForLoadState();

		previewPage.waitForTimeout(3000);

		previewPage.waitForDownload(() -> {

			previewPage.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(downloadPdfBtn)).click();
		});

		previewPage.waitForSelector("text=" + downloadSuccessMsg, new Page.WaitForSelectorOptions().setTimeout(10000));

		if (!previewPage.getByText(downloadSuccessMsg).isVisible()) {

			throw new RuntimeException("Resume download failed");
		}
		previewPage.close();

		page.waitForTimeout(1000);
	}

}
