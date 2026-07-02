import java.util.Scanner;
class notjit
{
    public static void main()
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("enter length of array: ");
        int n=sc.nextInt();
        int arr[]= new int[n];
        System.out.println("enter elements:");
        int c=0, count=0, fix=-1;
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<n;i++)
        {
            c=arr[i];
            for(int j=0;j<n;j++)
            {
                if(arr[j]==c)
                {
                    count++;
                    fix=j;
                }
            }
            if(fix==i)
            System.out.println(c+" = "+count+" times");
            count=0;
            sc.close();
        }
    }
}