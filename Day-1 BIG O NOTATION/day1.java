import java.util.*;
class Main{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        String str=sc.next();
        System.out.println(str);
    }
}


import java.util.*;
class Main{
    public static void main(String[] args){
        int[] arr={2,4,6,8,10,12,14,16};
        int target=10;
        int left=0,right=arr.length-1;
        while(left<=right){
            int mid=(left+right)/2;
            if(arr[mid]==target){
                System.out.println("Found");
                return;
            }
            if(arr[mid]<target)
                left=mid+1;
            else
                right=mid-1;
        }
        System.out.println("Not Found");
    }
}


import java.util.*;
class Main{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=0;i<n;i++){
            System.out.println("Hello World");
        }
    }
}


import java.util.*;
class Main {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n = sc.nextInt();
        for (int i=1;i<=n;i++){
            for (int j=1;j<=n;j=j*2){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}


import java.util.*;
class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for (int i=0;i<n;i++){
            for (int j=0;j<n;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}