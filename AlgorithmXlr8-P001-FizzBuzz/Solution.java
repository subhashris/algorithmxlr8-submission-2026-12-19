import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // Write your solution here.
        // Print each answer on its own line: "FizzBuzz", "Fizz", "Buzz", or the number.
        ArrayList<String> arr = new ArrayList<>();
        for(int i = 1; i <= n; i++){
            if(i % 3 == 0 && i% 5 == 0){
                arr.add("FizzBuzz");
            }
            else if(i % 3 == 0){
                arr.add("Fizz");
            }
            else if(i % 5 == 0){
                arr.add("Buzz");
            }
            else{
                arr.add(String.valueOf(i));
            }
        }
        System.out.println("[\"" + String.join("\",\"", arr) + "\"]");
    }
}
