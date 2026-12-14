package BasicsofJava.Exercise;

public class ArrayQue {
        public static void main(String[] args) {
        //find sum, avg, minimum and maximum from array
                int[] number = {15, 19, 29, 10, 28};
                // int sum = number[0] + number[1] + number[2] + number[3] + number[4];
                // int avg = sum / number.length;
                // System.out.println(sum);
                // System.out.println(avg);
                int sum = 0;
                for (int i=0; i<number.length; i++){
                    sum = sum + number[i];
                }
                int avg = sum / number.length;
                System.out.println(sum);
                System.out.println(avg);
                //minimum
                //we have to find the minimum of the array
                int minimum = number[0];
                int maximum = number[0];
                for (int i=0; i<number.length; i++) {
                    if (number[i] < minimum){
                        minimum = number[i];
                    }
                    if (number[i] > maximum){
                        maximum = number[i];
                    }
                }
                System.out.println("Minimum: " + minimum);
                System.out.println("Maximum: " + maximum);
}
}