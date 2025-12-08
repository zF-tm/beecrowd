import java.io.IOException;
import java.util.Scanner;
/**
 * IMPORTANT: 
 *      O nome da classe deve ser "Main" para que a sua solução execute
 *      Class name must be "Main" for your solution to execute
 *      El nombre de la clase debe ser "Main" para que su solución ejecutar
 */
public class q1193 {
 
    public static void main(String[] args) throws IOException {
 
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.nextLine();
        
        for(int i = 1 ; i <=n ; i++) {
            String hello = scanner.next(); // nghhh
            String type = scanner.next();
            
            if(type.equals("bin")) {
                int sumDecimal = 0;
                char[] nums = hello.toCharArray();
                reverseArray(nums);
                sumDecimal+=(Character.getNumericValue(nums[0]));
                for(int j = 1 ; j<nums.length ; j++) {
                    sumDecimal+=(twoToThePower(j) * Character.getNumericValue(nums[j]));
                }
                System.out.println("Case " + i + ":");
                System.out.println(sumDecimal + " dec");
                System.out.println(cum(sumDecimal) + " hex");
                System.out.println();
                
            } else if(type.equals("dec")) {
                StringBuilder sb = new StringBuilder();
                int nigger = Integer.parseInt(hello);
                String hex = cum(nigger);
                while(nigger > 0) {
                    sb.append(Integer.toString(nigger % 2));
                    nigger /= 2;
                }
                System.out.println("Case " + i + ":");
                System.out.println(hex + " hex");
                System.out.println(sb.reverse().toString() + " bin");
                System.out.println();
            } else if(type.equals("hex")) {
                char[] cumcum = hello.toCharArray();
                int value;
                int sum = 0;
                reverseArray(cumcum);
                for(int j = 0 ; j<cumcum.length ; j++) {
                    switch(cumcum[j]) {
                        case 'a': value = 10; break;
                        case 'b': value = 11; break;
                        case 'c': value = 12; break;
                        case 'd': value = 13; break;
                        case 'e': value = 14; break;
                        case 'f': value = 15; break;
                        default: value = Character.getNumericValue(cumcum[j]); break;
                    }
                    sum+=(sixteenToThePower(j) * value);
                }
                StringBuilder sb = new StringBuilder();
                int nigger = sum;
                
                while(nigger > 0) {
                    sb.append(Integer.toString(nigger % 2));
                    nigger /= 2;
                }
                System.out.println("Case " + i + ":");
                System.out.println(sum + " dec");
                System.out.println(sb.reverse().toString() + " bin");
                System.out.println();
            }
        }
 
    }
    
    public static void reverseArray(char[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            
            char temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            
            start++;
            end--;
        }
    }
    
    public static int twoToThePower(int num) {
        int idk = 1;
        if(num == 0) {
            return 1;
        } else {
            for(int i = 1 ; i <=num ; i++) {
                idk = idk *2;
            }
            return idk;
        }
        
    }
    public static int sixteenToThePower(int num) {
        int idk = 1;
        if(num == 0) {
            return 1;
        } else {
            for(int i = 1 ; i <=num ; i++) {
                idk = idk *16;
            }
            return idk;
        }
    }
    
    public static String cum(int n) {
    if (n == 0) return "0";

    StringBuilder sb = new StringBuilder();

    while (n > 0) {
        int modd = n % 16;
        String hi;
        switch(modd) {
            case 10: hi = "a"; break;
            case 11: hi = "b"; break;
            case 12: hi = "c"; break;
            case 13: hi = "d"; break;
            case 14: hi = "e"; break;
            case 15: hi = "f"; break;
            default: hi = Integer.toString(modd); break;
        }
        sb.append(hi);  
        n /= 16;
    }

    return sb.reverse().toString(); // because we built it backwards
}
    
 
}