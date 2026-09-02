import java.util.*;

class StringX
{
    public int CountCapital(String str)
    {
        int iCount = 0;

        char Arr[] = str.toCharArray();

        for(int i = 0; i < Arr.length; i++)
        {
            if(Arr[i] >= 'A' && Arr[i] <= 'Z')
            {
                iCount++;
            }
        }
        return iCount;
    }

    public int CountSmall(String str)
    {
        int iCount = 0;

        char Arr[] = str.toCharArray();

        for(int i = 0; i < Arr.length; i++)
        {
            if(Arr[i] >= 'a' && Arr[i] <= 'z')
            {
                iCount++;
            }
        }
        return iCount;
    }

    public int CountDigits(String str)
    {
        int iCount = 0;

        char Arr[] = str.toCharArray();

        for(int i = 0; i < Arr.length; i++)
        {
            if(Arr[i] >= '0' && Arr[i] <= '9')
            {
                iCount++;
            }
        }
        return iCount;
    } 

    public int CountSpace(String str)
    {
        int iCount = 0;

        char Arr[] = str.toCharArray();

        for(int i = 0; i < Arr.length; i++)
        {
            if(Arr[i] == ' ')
            {
                iCount++;
            }
        }
        return iCount;
    }   

    public int CountSpecial(String str)
    {
        int iCount = 0;

        char Arr[] = str.toCharArray();

        for(int i = 0; i < Arr.length; i++)
        {
            if((Arr[i] >= '!' && Arr[i]<= '/') ||
                (Arr[i] >= ':' && Arr[i]<= '@')||
                (Arr[i] >= '[' && Arr[i]<= '`')||
                (Arr[i] >= '{' && Arr[i]<= '~'))
            {
                iCount++;
            }
        }
        return iCount;
    }         
}

class program275
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        String data;

        StringX strobj = new StringX();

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
        System.out.println("Number of White Special Characters   : " + iSpecial);
    }
}