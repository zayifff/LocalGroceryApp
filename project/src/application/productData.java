package application;

public class productData {
	private int product_id;
	private String product_name;
	private String product_Type;
	private String Image_Url;
	private double price;
	private double stock;	
	private double threshold;
	private String ProductID;
	private String ProductStatus;
	
	public productData(int product_id,String product_name,String product_Type,String Image_Url,double price,double stock,double threshold,String ProductID,String ProductStatus) {
		this.setProduct_name(product_name);
		this.setProduct_Type(product_Type);
		this.setImage_Url(Image_Url);
		this.setPrice(price);
		this.setStock(stock);
		this.setThreshold(threshold);
		this.setProductID(ProductID);
		this.setProductStatus(ProductStatus);
	}

	public String getProduct_name() {
		return product_name;
	}

	public void setProduct_name(String product_name) {
		this.product_name = product_name;
	}

	public String getProduct_Type() {
		return product_Type;
	}

	public void setProduct_Type(String product_Type) {
		this.product_Type = product_Type;
	}

	public String getImage_Url() {
		return Image_Url;
	}

	public void setImage_Url(String image_Url) {
		Image_Url = image_Url;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public double getStock() {
		return stock;
	}

	public void setStock(double stock) {
		this.stock = stock;
	}

	public double getThreshold() {
		return threshold;
	}

	public void setThreshold(double threshold) {
		this.threshold = threshold;
	}

	public int getProduct_id() {
		return product_id;
	}

	public void setProduct_id(int product_id) {
		this.product_id = product_id;
	}

	public String getProductID() {
		return ProductID;
	}

	public void setProductID(String productID) {
		ProductID = productID;
	}

	public String getProductStatus() {
		return ProductStatus;
	}

	public void setProductStatus(String productStatus) {
		ProductStatus = productStatus;
	}
}
