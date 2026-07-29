package Methods;
public class Product {
	int productid;
	String productname;
	Double price;
	
	Product(int i,String n,Double p){
		productid=i;
		productname=n;
		price=p;
	}
	void show() {
		System.out.println("ProductId:" +productid);
		System.out.println("Product Name:" +productname);
		System.out.println("Price:" +price);
	}
	

	public static void main(String[] args) {
		Product p=new Product(1,"Galaxy",3000.00);
		Product p1=new Product(2,"IPhone",30000.00);
		Product p2=new Product(3,"Vivo",40000.00);
		p.show();
		p1.show();
		p2.show();
		
		
		
		// TODO Auto-generated method stub

	}

}
