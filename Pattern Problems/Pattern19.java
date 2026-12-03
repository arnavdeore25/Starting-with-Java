/*

* * * * *
    *
    * 
    * 
* * * * * 

*/

class  Pattern19
{
    public static void main(String[] args) {
        int n = 5;
        int mid = (int)Math.ceil((double)n/2);
        for(int i = 1; i<=n; i++)
        {
            for(int j = 1; j<=n; j++)
            {
                if(i==1 || i ==5)
                {
                    System.out.print("* ");
                }
                else
                {
                    if(j==mid)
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