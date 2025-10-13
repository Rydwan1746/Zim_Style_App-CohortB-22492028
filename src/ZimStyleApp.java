import java.util.Scanner;
public class ZimStyleApp {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter one of the following clothing types (DRESS, SHIRT, TROUSER, JACKET, ACCESSORY): ");
        String userInput=input.nextLine();
        //ClothingType type = ClothingType.DRESS; // accept this from the user during the lab.
        // this is not a string, so a string can't be assigned to it. Careful when inputting values from users
        ClothingType type =ClothingType.valueOf(userInput.toUpperCase()); // to get the value of an enum from a string
        System.out.println(userInput);
        switch (type){
            case DRESS -> System.out.println("Elegant wear made from traditional fabric.");
        }

        //Task 3
        ClothingItem item1 = new ClothingItem();
        ClothingItem item2 = new ClothingItem("Wedding dress",ClothingType.DRESS);
        ClothingItem item3 = new ClothingItem("Street wear",1500, Size. L, ClothingType.JACKET);
        ClothingItem item4 = new ClothingItem("Halloween costume",ClothingType.ACCESSORY);
        ClothingItem item5 = new ClothingItem("Wedding dress",40, Size.M, ClothingType.DRESS);
        //Task 7: Store and loop through clothing items.
        ClothingItem[] inventory = new ClothingItem[5];
        inventory[0]=item1;
        inventory[1]=item2;
        inventory[2]=item3;
        inventory[3]=item4;
        inventory[4]=item5;

        for(int i=0;i<5;i++){
            System.out.print("item"+(i+1)+": ");
            displayInfo(inventory[i]);
        }
        int counter = ClothingItem.getItemCount();
        System.out.println("There are "+counter+" items created");

        // Task 8 Discount
        for(int i=0;i<5;i++){
            System.out.println("Item"+(i+1));
            ClothingItem.applyDiscount(inventory[i].getPrice());
        }
        // Average price
        double totalPrice = 0;
        for(int i=0;i<5;i++){
            totalPrice += inventory[i].getPrice();
        }
        double averagePrice = totalPrice/5;
        System.out.printf("The average price of all items in the inventory is: %.2f",averagePrice);

    }
    //Task 4 Method to display clothing info
    public static void displayInfo(ClothingItem items){
        System.out.println("Name: "+items.getName()+" | Type: "+items.getType()+" | Size: "+items.getSize()+" | Price: "+items.getPrice()+" ZiG");
    }
    public static  void displayInfo(boolean showPrice, ClothingItem items) {
        if (showPrice) {
            System.out.println("Name: " + items.getName() + " | Type: " + items.getType() + " | Size: " + items.getSize() + " | Price: " + items.getPrice() + " ZiG");
        } else {
            System.out.println("Name: " + items.getName() + " | Type: " + items.getType() + " | Size: " + items.getSize() + " | Price is hidden");
        }
    }
}
