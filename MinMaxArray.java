public class MinMaxArray {  
    public static void main(String[] args) {  
        int[] array = {10, 5, 8, 20, 3};  
        int max = array[0], min = array[0];  
        for (int num : array) {  
            if (num > max) max = num;  
            if (num < min) min = num;  
        }  
        System.out.println("Max: " + max + " Min: " + min);  
    }  
}