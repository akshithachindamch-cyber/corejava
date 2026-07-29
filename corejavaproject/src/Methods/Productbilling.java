package Methods;

public class Productbilling {
	String productname;
	Double price;
	int quantity;
	int total;
	Productbilling(){
		this("laptop",55000.0);
	}
	Productbilling(String productname,Double price){
       this(productname,price,2);	
	}
	Productbilling(String productname,Double price,int quantity){
	   double total=quantity*price;
		this.productname=productname;
		this.price=price;
		this.quantity=quantity;
		
	}
	void show() {
		 System.out.println("Product name:"+this.productname);
		 System.out.println("Price:"+this.price);
		 System.out.println("Quantity:"+this.quantity);
		 System.out.println("Totalcost:"+this.total);
		 
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
