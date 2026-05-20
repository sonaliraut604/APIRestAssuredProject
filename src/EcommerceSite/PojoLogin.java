package EcommerceSite;

public class PojoLogin {

	private String userEmail;
	private String userPassword;
	
	
	public void setuseremail(String userEmail)
	{
		this.userEmail=userEmail;
	}
	
	public String getuserEmail()
	{
		return userEmail;
	}
	
	public void setuserPassword(String userPassword)
	{
		this.userPassword=userPassword;
	}
	
	public String getuserPassword()
	{
		return userPassword;
	}
}
