package POJOClass;

import java.util.List;

public class Courses {

	private List<WebAutomation> WebAutomation;
	private List<api> api;
	private List<mobile> mobile;
	
	public List<POJOClass.WebAutomation> getWebAutomation() {
		return WebAutomation;
	}
	public void setWebAutomation(List<POJOClass.WebAutomation> webAutomation) {
		this.WebAutomation = webAutomation;
	}
	public List<POJOClass.api> getApi() {
		return api;
	}
	public void setApi(List<POJOClass.api> api) {
		this.api = api;
	}
	public List<POJOClass.mobile> getMobile() {
		return mobile;
	}
	public void setMobile(List<POJOClass.mobile> mobile) {
		this.mobile = mobile;
	}

}
