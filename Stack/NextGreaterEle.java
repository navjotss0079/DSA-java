public class NextGreaterEle {
    public static int nextgreater(int n){
        char arr[]=String.valueOf(n).toCharArray();
        int len=arr.length;
        int i=0;
        for(i=arr.length-2;i>=0;i--){
            if(arr[i]<arr[i+1]){
                break;
            }
        }
        if(i<0) return -1;
        int j=0;
        for( j=len-1;j>i;j--){
            if(arr[j]>arr[i]){
                break;
            }
        }
        
        char temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;

        reverse(arr,i+1,len-1);
        return Integer.parseInt(new String(arr));
    }
    public static void reverse(char arr[],int i,int j){
        while(i<=j){
        char temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        i++;
        j--;
        }
    }
    public static void main(String[] args) {
        int n=5467;
        int val=nextgreater(n);
        if(val<0){
            System.out.println("Not Possible");
        }
        else{
            System.out.println("greater element: "+val);
        }

    }
}
