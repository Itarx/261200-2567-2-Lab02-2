public class Book {
    String title ;
    String author ;
    double  price ;
    double discount ;
    Book() {
        this("Unknow" , "Unknow" , 0) ;
//        this.title = "Unknow" ;
//        this.author = "Unknow" ;
//        this.price = 1.0 ;
    }
    Book (String title , String author , double price) {
        this.title = title ;
        this.author = author ;
        this.price = price ;
    }
    public void displayDetails() {
        System.out.println("Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("Price : " + price);
        // TODO: Complete the rest of this method.
    }
    public void updatePrice(double newPrice) {
        this.price = newPrice;
    }
    public void applyDiscount(double discount) {
        if (discount < 0  || discount  > 100  ){
            System.out.println("error mee bang yang Pid phad");
        }
        else {
            this.price = price*(1-(discount/100));
        }

    }
}
