import java.util.*;
import java.io.FileWriter;
import java.io.*;
import java.io.IOException;
import javax.sound.sampled.*;
public class Test 
{
    public static void main(String args[]) 
    {
        String word = "pizza";
        Scanner scan = new Scanner(System.in);
        ArrayList<Character> wordstate = new ArrayList<>();
        int guesses = 5;
        String boxes  = "";
        boolean won = false;
        for(int i = 0; i < word.length(); i++)
        {
            wordstate.add(word.charAt(i));
            boxes += "_ ";
        }        
        String alrguess = "";
        String boxy = "";
        char[] revealed = new char[word.length()];
        Arrays.fill(revealed,'_');

        
        System.out.println("The word is " + boxes);
        System.out.println("Play Stickman");
        System.out.println("");
        boolean play = true;
        while(guesses != 0){
            boolean incorrect = true;
            
            boxy = "";

            
            
            int store = 0;
            System.out.println("Guess a letter: ");
            char guess = scan.next().toLowerCase().charAt(0);
            
            for(int i = 0; i< word.length(); i++)
            {
            if(guess == wordstate.get(i))
                {
                System.out.println("Your guess of " + guess + " was correct");
                incorrect = false;
                if(revealed[i] != guess)
                {
                revealed[i] = guess;
                
                }
                
                }
            }
            if(incorrect)
            {
                System.out.println("Your guess of " + guess + " was incorrect");
                guesses--;
            }
            System.out.print("The word is ");
            
        for(int i = 0; i<word.length(); i++)
        {
            System.out.print(revealed[i] + " ");
        
        }
            System.out.println("");
        int n = 0;
        
        for(int i = 0; i <word.length(); i++)
        {
            if(revealed[i] == wordstate.get(i))
            {
            n++;
            }
            if(n == word.length())
            {   System.out.println("");
                System.out.println("Results:\nYou won! :)");
                won = true;
            }
            
        
        }
        if(won)
        {
            break;
        
        }
        
            
            }
        if(!won)
        {
            
                System.out.print("The word is " + word);
            System.out.println();
            System.out.println("Results:\nYou Lost. :(");

        }
        
        
      
    }


}
