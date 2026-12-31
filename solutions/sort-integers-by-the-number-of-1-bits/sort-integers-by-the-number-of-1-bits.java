class Solution 
{
    // public int[] sortByBits(int[] arr) 
    // {
    //     int[] c = new int[arr.length];
    //     for(int i=0;i<arr.length;i++)
    //     {
    //         int count=0;
    //         int temp=arr[i];
    //         while(temp>0)
    //         {
    //             temp=temp&(temp-1);
    //             count++;
    //         }
    //         c[i]=count;
    //     }     
    // }
    public int[] sortByBits(int[] arr)
    {
        for(int i=0;i<arr.length;i++)
            arr[i]+=Integer.bitCount(arr[i])*10001;
        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++)
            arr[i]%=10001;
        return arr;
    }
}