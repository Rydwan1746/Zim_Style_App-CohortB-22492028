public class ClothingItem {
    private String name;
    private double price;
    private Size size;
    private ClothingType type;

    public double getPrice() { //accessor
        return price;
    }
    public void  setPrice(double price){// mutator
        this.price=price;
    }
    public String getName() { //accessor
        return name;
    }
    public void  setName(String name){// mutator
        this.name=name;
    }
    public Size getSize(){
        return size;
    }
    public void setSize(Size size){
        this.size=size;
    }
    public ClothingType getType(){
        return type;
    }
    public void setType(ClothingType type){
        this.type=type;
    }

    // class variable itemCount
    public static int itemCount = 0;
    public static int getItemCount(){
        return itemCount;
    }
    //task 3
    public ClothingItem (String name, double price, Size size, ClothingType type){
        this.name= name;
        this.price=price;
        this.size=size;
        this.type=type;
        itemCount++;
    }
    public ClothingItem (String name, ClothingType type){
        this.name= name;
        this.price=1000;
        this.size=Size.M;
        this.type=type;
        itemCount++;
    }
    public ClothingItem (){
        this.name= "Generic African Wear";
        this.price=1000;
        this.size=Size.M;
        this.type=ClothingType.SHIRT;
        itemCount++;
    }
    //Task 6 Apply discount based on price
    public static void applyDiscount(double price){
        if(price>50){
            double discountAmount= price*0.1;
            double newPrice=price - discountAmount;
            System.out.println("Original price: "+price);
            System.out.println("Discount amount: "+discountAmount);
            System.out.println("New price: "+ newPrice);
        } else{
            System.out.println("No discount applies");
        }
    }





}
