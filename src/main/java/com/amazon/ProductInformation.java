package com.amazon;

import org.openqa.selenium.WebElement;

public class ProductInformation {

	private String productName;
	private String price;
	private WebElement productLink;
	private WebElement addToCartButton;

	public ProductInformation(String productName, String price, WebElement productLink, WebElement addToCartButton) {
		super();
		this.productName = productName;
		this.price = price;
		this.productLink = productLink;
		this.addToCartButton = addToCartButton;
	}

	@Override
	public String toString() {
		return "ProductInformation [productName=" + productName + ", price=" + price + ", productLink=" + productLink
				+ ", addToCartButton=" + addToCartButton + "]";
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public WebElement getProductLink() {
		return productLink;
	}

	public void setProductLink(WebElement productLink) {
		this.productLink = productLink;
	}

	public WebElement getAddToCartButton() {
		return addToCartButton;
	}

	public void setAddToCartButton(WebElement addToCartButton) {
		this.addToCartButton = addToCartButton;
	}

}
