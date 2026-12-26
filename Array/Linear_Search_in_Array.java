public class Linear_Search_in_Array {
    public static int linear_search(int number[],int key){
        for (int i=0;i<number.length;i++) {
            if(number[i]==key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int numbers[]={2,4,6,8,10,12,14,16};
        int key=10;
        int index=linear_search(numbers, key);
        if(index==-1){
            System.out.println("Not Found");
        }else{
            System.out.println("Found at "+index+"th index");
        }
    }
}
