package practice.testng;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateContactUsingdataProvider_test {
	@Test(dataProvider="getData")
	public void createContactTest(String firstName,String lastName, long phoneNumber) {
		System.out.println("FirstName :"+ firstName + ",LastName:" +lastName +",phoneNumber:"+phoneNumber);
	}
	@DataProvider
	public Object[][] getData(){
		Object[][] ObjArr=new Object[3][3];
		ObjArr[0][0]="deepak";
		ObjArr[0][1]="hr";
		ObjArr[0][2]=1452365894;
		
		ObjArr[1][0]="sam";
		ObjArr[1][1]="sh";
		ObjArr[1][2]=587456982;
		
		ObjArr[2][0]="jhon";
		ObjArr[2][1]="smith";
		ObjArr[2][2]=712365895;
		
		return ObjArr;
		
		
		
	}

}
