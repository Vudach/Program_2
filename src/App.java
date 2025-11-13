import java.util.Random;

public class App {
    public static void main(String[] args) {
        Random ran = new Random();
        int[] nums = new int[1000];
        int min_7 = 0;
        int min_3 = 0;
        int r_21 = 0;
        for(int i = 0; i<1000;i++){
            nums[i]=ran.nextInt(1, 10000);
            if(nums[i]%7==0){
                if(min_7==0 || min_7>nums[i]){
                    min_7=nums[i];
                }
            }
            if(nums[i]%3==0){
                if(min_3==0 || min_3>nums[i]){
                    min_3=nums[i];
                }
            }
            if(nums[i]%21==0){
                if(r_21==0 || r_21>nums[i]){
                    r_21=nums[i];
                }
            }
        }
        if(r_21==0 && min_3*min_7==0){
            System.out.println("Подходящих нет");
        }else{
            int min = r_21;
            if(r_21>min_3*min_7){
                min=min_3*min_7;
            }
            System.out.println("Ответ: "+min);
        }

    }
}