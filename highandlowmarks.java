package String2;

import java.util.*;

public class highandlowmarks {

    public static void main(String[] args) {

       int arr[]= {85,65,35,88,14};

        int max = arr[0];
        int min = arr[0];

        for(int i = 0; i < arr.length; i++) {

            if(max < arr[i]) {
                max = arr[i];
            }

            if(arr[i] < min) {
                min = arr[i];
            }
        }

        System.out.println("Maximum " + max);
        System.out.println("Minimum " + min);
    }
}