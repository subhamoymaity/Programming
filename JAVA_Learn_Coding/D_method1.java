/*public class D_method1 {
    static void Sum(int a, int b) { // Definition

        System.out.println("addition   " + (a + b)); // return a+b;
    }

    public static void main(String[] args) {

        Sum(10, 20); // calling
    }

}
*/
/* 
public class D_method1 {
    public static void main(String[] args) {

        D_method1 s=new D_method1();
        int r= s.Sum(10,20); // calling
        System.out.println("Addition  "+r);
}
     int Sum(int a,int b) {
        return a+b ;
    }
}
 */
public class D_method1 {

    void Sum() // Definition
    {
        System.out.println("Learn coding  ");
    }
    public static void main(String[] args) {
        D_method1 m = new D_method1();
        m.Sum(); // calling
    }

}
