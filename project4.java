
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

class Product {
    protected int price;
    protected int id;
    protected String name;

    static ArrayList<Product> p = new ArrayList<>();
    static {
        LocalDateTime y = LocalDateTime.now();
        int currentyear = y.getYear();
        int currentmonht = y.getMonthValue();
        p.removeIf(i -> {
            if (i instanceof medicines m) {
                if (m.getDate_y() < currentyear || m.getDate_y() == currentyear && m.getDate_m() < currentmonht)
                    return true;
            }
            return false;
        });

    }

    static Scanner input = new Scanner(System.in);

    public Product(int price, int id, String name) {
        this.name = name;
        this.id = id;
        this.price = price;
    }

    public Product() {
        System.out.println("enter prodect's name ");
        name = input.next();
        while (true) {
            try {
                System.out.println("enter " + name + "'s  id");
                id = input.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("wrong , enter numbers only");
                input.next();
            }
        }
        while (true) {
            try {
                System.out.println("enter " + name + "'s  price");
                price = input.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("wrong , enter numbers only");
                input.next();

            }
        }

    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public int getPrice() {
        return price;
    }

    public void setid(int id) {
        this.id = id;
    }

    public int getid() {
        return id;
    }

    public static void detials() {
        int amount = 0;
        int idnum;
        while (true) {
            try {
                System.out.println(" enter the id ");
                idnum = input.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("wrong , enter numbers only");
                input.next();
            }
        }
        for (Product i : p) {
            if (i.getid() == idnum) {
                System.out.println(i);
                return;
            }
        }

    }

    public static Product search(int id) {
        int amount = 0;
        for (Product i : p) {
            if (i.getid() == id) {
                return i;

            }

        }
        return null;
    }

    static public void sell() {
        int idnum = 0;
        Product w;
        String choice = "yes";
        while (choice.equalsIgnoreCase("yes")) {
            while (true) {
                try {
                    System.out.println("enter the id ");
                    idnum = input.nextInt();
                    w = search(idnum);
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("wrong , enter numbers only ");
                    input.next();
                }
            }
            if (w != null) {
                System.out.println(w);
                if (w instanceof devises) {
                    int x = ((devises) w).getQuantity() - 1;
                    ((devises) w).setQuantity(x);
                } else {
                    int y = ((medicines) w).getQuantity() - 1;
                    ((medicines) w).setQuantity(y);
                    if (((medicines) w).getQuantity() == 0) {
                        if (((medicines) w).getpakage() > 0) {
                            int s = ((medicines) w).getpakage() - 1;
                            ((medicines) w).setpakage(s);
                            int i = ((medicines) w).getPakage_size();
                            ((medicines) w).setQuantity(i);

                        } else
                            System.out.println(search(idnum).getName() + "' pakage are over ");

                    }
                }
                System.out.println("Do you want another item \n enter (yes) or any key to exit");
                choice = input.next();
            } else {
                System.out.println("item not exist \n do you want try again enter ? (yes) or any key to exit ");
                choice = input.next();
            }
        }
    }

    public static void display() {
        int choice = 0;
        String wantdisplay = "yes";
        while (wantdisplay.equalsIgnoreCase("yes")) {
            while (true) {
                try {
                    System.out.println("What is the prodect you want display \n 1-medicine  2-device");
                    choice = input.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("wrong , enter numbers only");
                    input.next();
                }
            }
            if (choice == 1) {
                for (Product i : p) {
                    if (i instanceof medicines)
                        System.out.println(i);
                }

            } else if (choice == 2) {
                for (Product i : p) {
                    if (i instanceof devises)
                        System.out.println(i);
                }

            } else {
                System.out.println("wrong , do you want try again \n enter (yes) or any key to exit ");
                wantdisplay = input.next();
            }

        }
    }

    public static void add_product() {
        int choice;
        String containue = "yes";
        while (containue.equals("yes")) {
            while (true) {
                try {
                    System.out.println("What is the prodect you want add \n 1-medicine  2-device ");
                    choice = input.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("wrong , enter numbers");
                    input.next();
                }
            }
            if (choice == 1) {
                p.add(new medicines());
                System.out.println("do you want add anothar prodect \n enter (yes) to containue or any kay to exit");
                containue = input.next();
            } else if (choice == 2) {
                p.add(new devises());
                System.out.println("do you want add anothar prodect \n enter (yes) to containue or any kay to exit");
                containue = input.next();
            } else
                System.out.println("wrong , choise (1/2) \n 1 for medicine   2 for device ");

        }
    }

    public static void process() {
        int choice;
        while (true) {
            try {
                System.out.println("******* if you want exit enter (0) ******* ");
                System.out.println(
                        "Hello , what do you want do \n 1-add prodect  2-sell prodect   3-inquire about prodects 4-display all prodect");
                choice = input.nextInt();
                break;
            }

            catch (InputMismatchException e) {
                System.out.println("wrong , enter numbers only");
                input.next();
            }
        }
        if (choice == 0)
            System.exit(0);

        switch (choice) {
            case 1:
                add_product();
                break;
            case 2:
                sell();
                break;
            case 3:
                detials();
                break;
            case 4:
                display();
                break;
            default:
                System.out.println("wrong , try again");

        }
    }
}

class medicines extends Product {
    private int date_y;
    private int date_m;
    private boolean rx;
    private int serial_medi = 1000;
    private int quantity;
    private int pakage;
    private int pakage_size;

    Scanner input = new Scanner(System.in);

    public medicines(int price, int id, String name, int data_y, int data_m, boolean rx, int quantity) {
        super(price, id, name);
        this.date_y = date_y;
        this.date_m = date_m;
        this.rx = rx;
        this.quantity = quantity;
        pakage_size = quantity;
        serial_medi++;
        pakage++;
    }

    public medicines() {
        super();
        while (true) {
            try {
                System.out.println("enter medicine's end date by years (example 2017) ");
                date_y = input.nextInt();
                System.out.println("enter medicine's end date by month (1 to 12) ");
                date_m = input.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("wrong , enter numbers only");
                input.next();
            }
        }
        while (true) {
            try {
                System.out.println("enter the quantity in this pakage ");
                quantity = input.nextInt();
                pakage_size = quantity;
                break;
            } catch (InputMismatchException e) {
                System.out.println("wrong , enter numbers only");
                input.next();

            }
        }

        while (true) {
            System.out.println("Is the medicines with a prescription (yes/no) ");
            String choice = input.next();
            if (choice.equalsIgnoreCase("yes")) {
                rx = true;
                break;
            } else if (choice.equalsIgnoreCase("no")) {
                rx = false;
                break;
            } else
                System.out.println("wrong , enter (yes/no)");
        }
        serial_medi++;
        pakage++;

    }

    public void setPakage_size(int pakage_size) {
        this.pakage_size = pakage_size;
    }

    public int getPakage_size() {
        return pakage_size;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setDate_y(int date_y) {
        this.date_y = date_y;
    }

    public int getDate_y() {
        return date_y;
    }

    public void setDate_m(int date_m) {
        this.date_m = date_m;
    }

    public int getDate_m() {
        return date_m;
    }

    public void setRx(boolean rx) {
        this.rx = rx;
    }

    public boolean getrx() {
        return rx;
    }

    public void setpakage(int pakage) {
        this.pakage = pakage;
    }

    public int getpakage() {
        return pakage;
    }

    public void setSerial_medi(int serial_medi) {
        this.serial_medi = serial_medi;
    }

    public int getSerial_medi() {
        return serial_medi;
    }

    @Override
    public String toString() {
        return "medicines [Name =" + getName() + ", Price =" + getPrice() + ", id =" + getid()
                + ", Quantity =" + getQuantity() + ", Date by years =" + getDate_y() + ", Date by month =" + getDate_m()
                + ",  rx =" + getrx() + ", pakage =" + getpakage() + ", Serial =" + getSerial_medi()
                + "]";
    }

}

class devises extends Product {

    private int warranty;
    private String brand;
    private int serial_dev = 3000;
    private int quantity;
    Scanner input = new Scanner(System.in);

    public devises(int price, int id, String name, int warranty, String country, int quantity) {
        super(price, id, name);
        this.warranty = warranty;
        this.brand = country;
        this.quantity = quantity;
        serial_dev++;
    }

    public devises() {
        super();
        while (true) {
            try {
                System.out.println("enter Warranty period by years ");
                warranty = input.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.println("wrong , enter numbers only");
                input.next();

            }
            while (true) {
                try {
                    System.out.println("enter Warranty period by years ");
                    quantity = input.nextInt();
                    break;
                } catch (InputMismatchException e) {
                    System.out.println("wrong , enter numbers only");
                    input.next();

                }
            }
            System.out.println("enter the brand ");
            brand = input.next();
            serial_dev++;

        }
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setWarranty(int warranty) {
        this.warranty = warranty;
    }

    public int getWarranty() {
        return warranty;
    }

    public void setbrand(String brand) {
        this.brand = brand;
    }

    public String getbrand() {
        return brand;
    }

    @Override
    public String toString() {
        return "devises [ Name =" + getName() + ", Price =" + getPrice() + ",  id =" + getid()
                + ",  Warranty =" + getWarranty() + ",  brand =" + getbrand() + " quantity = " + getQuantity() + "]";
    }

}

public class project4{
    public static void main(String[] args) {
        while (true) {
            Product.process();
        }
    }
}
