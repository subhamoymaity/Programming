    /* Copy constructor Using parameterized constructor */

class R{
    int x,y;
    R(int a,int b){
        x=a+b;
        y=a-b;
        System.out.println("Addition is.."+x);
        System.out.println("Multiplication is.."+x);
    }
    R(R ref){   //"ref" is the referende variable
        x=ref.x;
        y=ref.y;
        int p=x%y;
        System.out.println("Modulo is.."+p);
    }
}
public class G_constructor4 {
    public static void main(String[] args){
       R r =new R(99,50);
       R r1 =new R(r);
    }
}
