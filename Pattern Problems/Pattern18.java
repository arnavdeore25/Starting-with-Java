/*

Pattern: 

* * * * *
    *
    * 
    * 
    * 

*/

public class Pattern18 {

    public static void main(String[] args) {
        int n = 5;
        int mid = (int)Math.ceil((double) n / 2);
        System.out.println(mid);
        for(int i=1; i<=n; i++)
        {
            for(int j = 1; j<=n ; j++)
            {

                if(i == 1)
                {
                    System.out.print("* ");
                }
                else
                {
                    if(mid == j)
                    {
                        System.out.print("* ");
                    }
                    else
                    {
                        System.out.print("  ");
                    }
                }
                
            }
            System.out.println();
        }
    }
}