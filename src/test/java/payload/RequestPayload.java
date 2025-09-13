package payload;

public class RequestPayload {
	
	public static String LoginAPIPayload() {
		
		return "{\r\n"
				+ "    \"userEmail\": \"itssanjeev2012@yahoo.com\",\r\n"
				+ "    \"userPassword\": \"Moksh@123\"\r\n"
				+ "}";
	}
	public static String CreateOrderAPIPayload(String ProductID) {
		
		return "{\r\n"
				+ "    \"orders\": [\r\n"
				+ "        {\r\n"
				+ "            \"country\": \"India\",\r\n"
				+ "            \"productOrderedId\": \""+ProductID+"\"\r\n"
				+ "        }\r\n"
				+ "    ]\r\n"
				+ "}";
	}
	

}
