public class MouseEats implements InterfaceRestuarant, InterfaceTax {
    public void mouseName(){
        System.out.println("Hi! My name is Jerry.");
    } 
    
    public void eat(){
        System.out.println("Cheese processing...");
    }

    public void pay(){
        System.out.println("Bill transferred to Cat");
    }

    public double taxRate(){
        return 0.060;
    }
}
