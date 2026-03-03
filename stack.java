public class stack {
    
    public static void main(String [] args){

        print4();
    }
    static void print1(){
        System.out.println("Print1");
        
    };
    static void print2(){
        System.out.println("Print2");
        print1();
    };
    static void print3(){
        System.out.println("Print3");
        print2();
    };
    static void print4(){
        System.out.println("Print4");
        print3();
    };
    
}

