/*

Josephus Survival Game
Scenario
A game show organizes a unique elimination competition. Participants stand in a circle and are assigned unique identification numbers starting from 1.

The game begins by counting participants in a clockwise direction. Every participant who reaches a specified count is eliminated from the game. Counting continues from the next remaining participant until only one participant is left.

The last remaining participant is declared the winner.

Problem Statement
Write a Java program that accepts the total number of participants and the elimination interval from the user. The program must simulate the elimination process, display the elimination sequence, and identify the final survivor.

Game Rules
1. Participants are numbered from 1 to N.
2. All participants initially stand in a circular arrangement.
3. Counting begins with Participant 1 as count 1.
4. Every Kth remaining participant is eliminated.
5. After an elimination, counting restarts from 1 with the next remaining participant.
6. Previously eliminated participants must not be counted again.
7. If counting reaches the end of the circle, it continues from the beginning.
8. The game ends when only one participant remains.

*/

import java.util.*;
public class JosephusSurvival {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter total participants: ");
        int noOfParticipants = sc.nextInt();
        System.out.println("Enter elimination interval: ");
        int intervalValue = sc.nextInt();
        ArrayList<Integer> participant = new ArrayList<>();
        ArrayList<Integer> elinimated = new ArrayList<>();
        for(int i=1; i<=noOfParticipants; i++)
        {
            participant.add(i);
        }
        System.out.print("\n\nGame Starts\n\n");
        System.out.println("All Participants: "+ participant);
        int i =0; 
        int round = 1;
        while(participant.size()!=1)
        {
            i = (i + intervalValue - 1)%participant.size();
            int removed = participant.remove(i);
            elinimated.add(removed);
            System.out.println("Round "+round+": Participant "+removed+ " eliminated");
            round++;
        }
        System.out.println("Elimination order = "+elinimated);
        System.out.println("Total elimination participants = "+(noOfParticipants-1));
        System.out.println("\nWinner = Participant "+participant.get(0));
        System.out.println("Game Finished");
        sc.close();

    }
}
