package resources;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class Utility {
	public static PrintStream stream ;
	public static RequestSpecification requestSpec ;
	public static String getGlobalData(String key) {
		try {
			Properties p = new Properties();
			String path = System.getProperty("user.dir") + "\\src\\test\\java\\resources\\GlobalData.properties";
			File fl = new File(path);
			FileInputStream fin = new FileInputStream(fl);
			p.load(fin);

			return p.getProperty(key);
		} catch (IOException e) {
			e.printStackTrace();
			return null; // or throw a RuntimeException
		}
	}

	public static RequestSpecification getRequestSpecification(String form,String Token) throws IOException {
	
		stream = new PrintStream(new FileOutputStream(new File(".//Reports//report.text"), true));
		if (!form.equals("FormType")) 
		{
		
			requestSpec = new RequestSpecBuilder().setBaseUri(getGlobalData("baseURI"))
					.setContentType(ContentType.JSON).addFilter(RequestLoggingFilter.logRequestTo(stream))
					.addFilter(ResponseLoggingFilter.logResponseTo(stream)).build();

			return requestSpec;
		} 
		else 
		{
	
			 requestSpec = new RequestSpecBuilder().setBaseUri(getGlobalData("baseURI"))
					.addHeader("Authorization",Token).addFilter(RequestLoggingFilter.logRequestTo(stream))
					.addFilter(ResponseLoggingFilter.logResponseTo(stream)).build();

			return requestSpec;
		}
		
		}
		
		
	

	public static String getJsonPathData(Response res, String key) {

		JsonPath jp = new JsonPath(res.asString());

		return jp.getString(key);
	}

}
