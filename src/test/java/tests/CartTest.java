package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.CartPage;
import pages.ProductDetails;
import pages.ProductsPage;

public class CartTest extends BaseTest{
	
ProductDetails pdetails;
ProductsPage product;
CartPage cart;
	
	@DataProvider(name="Cart")
	public Object[][] cartData() {
		return new Object[][] {
				{1, true},
				{2, true},
		        {5, true},
		        {0, false},
		        {-1, false}
		};
	}


	@BeforeMethod
	public void init() {
		
		pdetails= new ProductDetails(driver);
		cart=new CartPage(driver);
		product=new ProductsPage(driver);
		driver.get("https://automationexercise.com/products");
		
	}
	
	
	@Test(dataProvider="Cart")
		public void addToCart(int quantity,boolean shouldSucceed) {
		
		product.openFirstProduct();
		
		pdetails.setQuantity(quantity);
		pdetails.addToCart();
		int cartQty=0;
		int unitPrice;
		int cartTotal;
		
		
		if(quantity>0) {
			
			
			Assert.assertTrue(pdetails.isAddtoCartSuccess(),
                    "Add to cart failed for quantity: " + quantity);
			
			pdetails.viewCart();
			
			cartQty=cart.getQuantity();
			unitPrice=cart.getPrice();
			cartTotal=cart.getTotal();
			
			
			System.out.println("Cart Values  |"+"Actual");
			
			System.out.println(cartQty+" "+quantity);
			System.out.println(cartTotal+" "+unitPrice * cartQty);
			
			Assert.assertEquals(cartQty, quantity,"CArt Quantity mismatch");
			
			Assert.assertEquals(cartTotal, unitPrice * cartQty,
	                    "Total price calculation incorrect");
					
			cart.clearCart();
			
		}else {
			
			
			 Assert.assertTrue(cartQty > 0,
		                "Bug: Cart accepted invalid quantity: " + quantity);
		    }
		
		
	}

	
	

}
