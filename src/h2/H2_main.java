package h2;

public class H2_main {
    public static void main(String[] args) {
       
        int input = 11; 

        boolean x, y, a, b, c;

        x = (input == 10) || (input == 11);
        y = (input == 11) || (input == 1);

        boolean E1 = x;                 
        boolean E2 = y;                 
        boolean E3 = (x ^ y);          
        
        a = E1 && E2;                   
        b = E1 || E3;                   

        c = !y;

        System.out.println("input = " + input);
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("E1 (x true) = " + E1);
        System.out.println("E2 (y true) = " + E2);
        System.out.println("E3 (x != y) = " + E3);
        System.out.println("a (E1 && E2) = " + a);
        System.out.println("b (E1 || E3) = " + b);
        System.out.println("c (laut Tabelle) = " + c);
    }
}
