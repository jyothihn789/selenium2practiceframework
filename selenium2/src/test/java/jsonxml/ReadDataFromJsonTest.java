package jsonxml;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadDataFromJsonTest {

	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		
		//step1:parse Json physical file into java object using json parse class
		JSONParser parser=new JSONParser();	
		Object obj = parser.parse(new FileReader("./configAppData/appCommonData.json.txt"));
		//step2:Convert java object into json object using downcasting
		JSONObject map=(JSONObject)obj;
		//step:3 get the value from json file using key
		System.out.println(map.get("url"));
		System.out.println(map.get("browser"));
		System.out.println(map.get("username"));
		System.out.println(map.get("password"));
		System.out.println(map.get("timeout"));
		
		
		
		
		
		
	}

}
