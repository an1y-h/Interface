public class CatEats implements InterfaceRestuarant, InterfaceTax {
    //@Override
    public void catName(){
        System.out.println("Hi! My name is Tom.");
    }
    
    public void eat(){
        System.out.println("Cat food processing... ");
    }

    public void pay(){
        System.out.println("Credit card issued by Cat Union");
    }

    public double taxRate(){
        return 0.06625;
    }

}
