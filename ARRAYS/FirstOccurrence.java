public class FirstOccurrence {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5,6,3};
        int target = 3;
        int index = -1;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == target){
                index = i;
                break;
            }
        }
        if(index == -1){
            System.out.println("Target NotFound");
        }else{
            System.out.println(index);
        }
    }
    
}
