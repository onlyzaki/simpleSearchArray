import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[]args){
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);

        int[] numbers;
        int size;
        int bound;
        int target = 0;
        System.out.print("please enter a size: ");
        size = scanner.nextInt();
        numbers = new int[size];

        System.out.print("please enter a bound: ");
        bound = scanner.nextInt();
        for (int i = 0; i < size; i++){
            numbers[i] = random.nextInt(bound);
        }

        for (int num : numbers){
            System.out.print(num + " ");
        }
        System.out.println(" ");

        // search type num 1
        goodSearch(size, numbers, target);
        scanner.close();
    }
    static void badSearch(int size, int[] numbers, int target){
        for (int i = 0; i < size; i++){
            target = numbers[i];
            for (int j = i + 1; j < size; j++){
                if (target == numbers[j]){
                    System.out.printf("%d is equal to %d\n", target, numbers[j]);
                    i = size + 1;
                    break;
                }else {
                    System.out.printf("%d does not equal %d\n", target, numbers[j]);
                }
            }
        }
    }
    /*
    static void goodSearch(int size, int[] numbers, int target){
        int[] filteredNumbers;
        for (int i = 0; i < size; i++){
            target = numbers[i];
            for (int j = i + 1; j < size; j++){
                filteredNumbers = new int[j + 1];
                for (int num : filteredNumbers){
                    System.out.print(num);
                }
                if (target == filteredNumbers[j]){
                    System.out.printf("%d is equal to %d\n", target, numbers[j]);
                    i = size + 1;
                    break;
                }else {
                    System.out.printf("%d does not equal %d\n", target, numbers[j]);
                    System.out.println(" ");
                    filteredNumbers[i] = target;
                }
            }
        }
    }

     */
    static void goodSearch(int size, int[] numbers, int target){
        ArrayList<Integer> newNumbers = new ArrayList<>();
        // take numbers[0]
        newNumbers.add(numbers[0]);
        for(int i = 1; i < size; i++){
            target = numbers[i];
            // compare to new array
            if (newNumbers.contains(target)){
                System.out.printf("%d does exist in here: ", target);
                for (int num : newNumbers){
                    System.out.print(num + " ");
                }
                System.out.print("\nat index: " + (newNumbers.indexOf(target) + 1));
                break;
            }else {
                System.out.printf("%d doesn't exist in here: ", target);

                for (int num : newNumbers){
                    System.out.print(num + " ");
                }
                newNumbers.add(target);


                System.out.println(" ");
            }
        }
    }
}