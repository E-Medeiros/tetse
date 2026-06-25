package teste;

import java.util.Arrays;
import java.util.Scanner;

public class Teste {
    static void main(){
        Scanner sc = new Scanner(System.in);
        String[] favoriteClub = new String[5];

        System.out.println("Enter your five favorite clubs: ");
        for (int i = 0; i < favoriteClub.length; i++){
            favoriteClub[i] = sc.nextLine();
        }

        System.out.println("List completed: ");
        System.out.println(Arrays.asList(favoriteClub));

        System.out.println("Removed one club from this list: ");
        System.out.println("(0.1,2,3,4): ");
        int indexRemove = sc.nextInt();

        if (indexRemove >= 0 && indexRemove < favoriteClub.length){
            for (int i = indexRemove; i < favoriteClub.length -1; i++){
                favoriteClub[i] = favoriteClub[i + 1];
            }

        }
    }


    }



