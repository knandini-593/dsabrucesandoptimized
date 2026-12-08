public class Count {
    public static void main(String[] args){
        int n=12345;
        int count=0;
        if(n==0){
            count=1;
        }
        else{
            while(n!=0){
                count++;
                n=n/10;
            }
            System.out.println("count of these numbers: " +count);
        }
    }
    
}
