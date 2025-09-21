import java.util.ArrayList;
import java.util.List;

public class Customer {
    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String deliveryAddress;
    private String customerType;
    private Double customerDiscount;
    private List<OrderItem> favoriteItems;
    private Gift customerGift;


    public Customer(int id, String firstName, String lastName, String email,
                    String deliveryAddress, String customerType, Double customerDiscount) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.deliveryAddress = deliveryAddress;
        this.customerType = customerType;
        this.customerDiscount = customerDiscount;
        this.favoriteItems = new ArrayList<>();
    }

    public int getId() { return this.id; }
    public String getFirstName() { return this.firstName; }
    public String getLastName() { return this.lastName; }
    public String getEmail() { return this.email; }
    public String getDeliveryAddress() { return this.deliveryAddress; }
    public String getCustomerType() { return this.customerType; }
    public Double getCustomerDiscount() { return this.customerDiscount; }
    public List<OrderItem> getFavoriteItems() { return this.favoriteItems; }
    public Gift getCustomerGift() { return this.customerGift; }

    public void setCustomerGift(Gift customerGift) { this.customerGift = customerGift; }

    public void addFavoriteItem(OrderItem item) {
        boolean exists = false;

        for (OrderItem x : favoriteItems ){
            if (x.getItemName().equals(item.getItemName())){
                exists = true;
                break;
            }
        }

        if(!exists){
            favoriteItems.add(item);
        }
    }

    public void removeFavoriteItem(OrderItem item) {
        int indexToRemove = -1;

        for (int i = 0; i < favoriteItems.size(); i++) {
            if (favoriteItems.get(i).getItemName().equals(item.getItemName())) {
                indexToRemove = i;
                break;
            }
        }


        if (indexToRemove != -1) {
            favoriteItems.remove(indexToRemove);
        }
    }


    public void receiveGift(Gift gift) {
        this.customerGift = gift;
    }


    public void openGift() {
        if (customerGift != null){
            customerGift.openGift();
        }
        else {
            System.out.println("No gift available.");
        }
    }
}