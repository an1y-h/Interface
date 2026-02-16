public class InterfaceTester {
    public static void main(String[] args) {
        double billBalance = 155.5;
        
        CatEats TomCat = new CatEats();
        TomCat.catName();
        TomCat.eat();
        TomCat.pay();
        System.out.println("The Tax charged is " + (billBalance * TomCat.taxRate()));

        MouseEats JerryMouse = new MouseEats();
        JerryMouse.mouseName();
        JerryMouse.eat();
        JerryMouse.pay();
        System.out.println("The tax charged is " + (billBalance * JerryMouse.taxRate()));
    }
}
