package org.example.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
     int array1[] ={2,34,45};
//     int n=array1.length;
     int[] res1=new int[array1.length];
        int[] res2=new int[array1.length];
     for(int i=0;i<array1.length;i++)
     {
        for(int j=i;j<array1.length;j++)
        {
            if(array1[i]<=array1[j])
            {
                res1[i]=array1[i];
            }
            else
                res2[i]=array1[i];
        }
     }
        for(int i=0;i<array1.length;i++)
        {
            for(int j=i;j< array1.length;j++)
            {
              if(array1[i]<array1[j])
              {
                  int temp=array1[i];
                  array1[i+1]=array1[i];
                  array1[i]=temp;

              }
            }
        }
     if(res1==array1)
     {
         System.out.println("ascending order");
     }
     else
         System.out.println("decending order");
    }
}