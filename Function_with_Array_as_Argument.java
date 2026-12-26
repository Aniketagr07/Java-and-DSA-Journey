public class Function_with_Array_as_Argument {
    public static void update(int marks[]){
        for(int i=0;i<marks.length;i++){
            marks[i]+=1;
        }
    }
    public static void main(String[] args) {
        int marks[]={97,95,96};
        update(marks);
        for (int i : marks) {
            System.out.print(i+" ");
        }
    }
}
