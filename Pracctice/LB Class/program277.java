import java.util.*;
import Marvellous.StringX;           // StringX.java

class program277
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        String data;

        StringX strobj = new StringX();       // Error

        System.out.println("Enter String : ");
        data = sobj.nextLine();

        int iCapital = strobj.CountCapital(data);
        int iSmall = strobj.CountSmall(data);
        int iDigits = strobj.CountDigits(data);
        int iSpace = strobj.CountSpace(data);
        int iSpecial = strobj.CountSpecial(data);

        System.out.println("Number of Capital Characters : " + iCapital);
        System.out.println("Number of Small Characters   : " + iSmall);
        System.out.println("Number of Digits Characters   : " + iDigits);
        System.out.println("Number of White Spaces Characters   : " + iSpace);
        System.out.println("Number of Special Characters   : " + iSpecial);
    }
}