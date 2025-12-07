import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.Map;
import java.util.HashMap;

import java.util.ArrayList;
import java.util.Scanner;

import java.util.stream.Collectors;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Main {

    

    public static void main(String[] args) throws IOException { 
        
        Scanner scanner = new Scanner(System.in);
        int numberOfTimes = scanner.nextInt();
        
        for(int i = 1 ; i<=numberOfTimes ; i++) {
            int indiciesLetters = 0;
            int indiciesString = 0;
            int alphabetPlacement = 0;
            ArrayList<String> Strings = new ArrayList<>();
            int numberOfStrings = scanner.nextInt();
            scanner.nextLine();

            for(int j = 1 ; j<=numberOfStrings ; j++) {
                
                String string1 = scanner.nextLine();
                Strings.add(string1);
                
            }
            for(int o = 0 ; o<Strings.size() ; o++) {
                char[] chars = Strings.get(o).toCharArray();
                indiciesLetters+=sumOf(chars);
                alphabetPlacement+=sumOfA(chars);
                indiciesString+=(o * chars.length);
            }
            
            
            
            System.out.println(indiciesLetters + indiciesString + alphabetPlacement);
            Strings.clear();
            
        }
        
    }
    public static int sumOf(char[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum+=i;
        }
        return sum;
        
    }
    public static int sumOfA(char[] arr) {
        int sum = 0;
        
        for (int i = 0; i < arr.length; i++) {
            sum+=((int)(arr[i]) - 65);
        }
        return sum;
        
    }
        
        
        
        
        
}


    


    
