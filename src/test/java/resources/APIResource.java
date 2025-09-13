package resources;

public enum  APIResource{
	
	LoginAPI(Utility.getGlobalData("LoginAPIuri")),
	CreateProductAPI(Utility.getGlobalData("CreateProductAPIuri")),
	CreateOrderAPI(Utility.getGlobalData("CreateOrderAPIuri")),
	ViewOrderAPI(Utility.getGlobalData("ViewOrderAPIuri")),
	DeleteProductAPI(Utility.getGlobalData("DeleteProductAPIuri")),
	DeleteOrderAPI(Utility.getGlobalData("DeleteOrderAPIuri"));
	
	
	private String Resource;

	APIResource(String Resource) 
	{
		this.Resource=Resource;

	}

	public String getResource() {
		return Resource;
	}

	

}
