public class ArrayDeletion {  
    public static void main(String[] args) {  
        int array[] = {10, 20, 30, 40, 50};  
        int deleteIndex = 2;  

        for (int i = deleteIndex; i < array.length - 1; i++) {  
            array[i] = array[i + 1];  
        }  

        for (int i = 0; i < array.length - 1; i++) {  
            System.out.print(array[i] + " ");  
        }  
        System.out.println();  
    }  
}


// public class ArrayDeletion {  
//     public static void main(String[] args) {  
//         int array[] = {10, 20, 30, 40, 50};  
//         int deleteIndex = 2;  

//         for (int i = deleteIndex; i < array.length - 1; i++) {  
//             array[i] = array[i + 1];  
//         }  

//         for (int i = 0; i < array.length - 1; i++) {  
//             System.out.print(array[i] + " ");  
//         }  
//         System.out.println();  
//     }  
// }