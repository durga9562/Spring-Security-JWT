package com.security.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Product {

    private int productId;
    private String name;
    private int qty;
    private double price;
    
    public Product() {
		super();
	}
	
	
	public Product(int productId, String name, int qty, double price) {
		super();
		this.productId = productId;
		this.name = name;
		this.qty = qty;
		this.price = price;
	}
	
	
	private Product(Builder builder) {
        this.productId = builder.productId;
        this.name = builder.name;
        this.qty = builder.qty;
        this.price = builder.price;
    }


	public int getProductId() {
		return productId;
	}
	public void setProductId(int productId) {
		this.productId = productId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getQty() {
		return qty;
	}
	public void setQty(int qty) {
		this.qty = qty;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
    
	
	  
	    // Static Builder Class
	    public static class Builder {
	        private int productId;
	        private String name;
	        private int qty;
	        private int price;

	        public Builder productId(int productId) {
	            this.productId = productId;
	            return this;
	        }

	        public Builder name(String name) {
	            this.name = name;
	            return this;
	        }

	        public Builder qty(int qty) {
	            this.qty = qty;
	            return this;
	        }

	        public Builder price(int price) {
	            this.price = price;
	            return this;
	        }

	        public Product build() {
	            return new Product(this);
	        }
	    }

}
