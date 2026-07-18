 class product {
    
    String name;
    double price;
    int quantity;

      product(String n,double  p,int q) {
        name=n;
        price=p;
        quantity=q;

    }
    int totalvalue(){
        System.out.println("total value"+(price*quantity));
    }
}
public static void main(String[] args) {
    product p1=new product("loreal", 230.45, 02);
    p1.totalvalue()
}
