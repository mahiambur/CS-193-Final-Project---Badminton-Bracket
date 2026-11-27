import java.util.*;
//import java.lang.*;


public class Main {
    public static void main(String[] args) {
        
        String answer = IO.readln("How many players: \n");
        //System.out.print("How many players? ");
        int n = Integer.parseInt(answer.trim());

        //the size of the bracket needs to be even, the easiest way is to pick the next closest
        int size = 1;
        while (size < n) size *= 2;

        // fill even slots first, then odd ones
        // take the first half, put those in the even spots, take the second half into the odd ones
        // always more odds than evens, therefore the non inclusive comparison
        // leftover spots are left null so that players can automatically advance
        String[] first = new String[size];
        for (int i = 0; i < n; i++) {
            int pos = 0;
            if(i < size/2) {
                pos = i*2;
            } else {
                pos = (i - size / 2) * 2 + 1;
            }
            first[pos] = IO.readln("Player " + (i+1) + ": \n").trim();
        }

        // build each round players facing a null space move straight on
        // players facing each other will result in an empty space (TBD)
        ArrayList<String[]> rounds = new ArrayList<>();
        rounds.add(first);
        String[] previous = first;
        while (previous.length > 1) {
            String[] next = new String[previous.length / 2];
            for (int j = 0; j < next.length; j++) {
                String a = previous[2 * j];
                String b = previous[2 * j + 1];
                if (rounds.size() == 1 && b == null) {
                    next[j] = a;
                }
                else next[j] = "";
            }
            rounds.add(next);
            previous = next;
        }

        printBracket(rounds);
    }

    static void printBracket(ArrayList<String[]> rounds) {
        int size = rounds.get(0).length;
        int width = 3;
        for (String playerthing : rounds.get(0)) if (playerthing != null) width = Math.max(width, playerthing.length());
        width += 4;

        char[][] grid = new char[size][rounds.size() * (width + 1)];
        for (char[] row : grid) Arrays.fill(row, ' ');
        //for loop goes through every round individually (columns)
        for (int currentRound = 0; currentRound < rounds.size(); currentRound++) {
            String[] col = rounds.get(currentRound);
            //place of the current thing
            int x = currentRound * (width + 1);
            for (int j = 0; j < col.length; j++) {
                // goes through every entry in that round and decides what its name on the board is
                String name;
                if (col[j] == null) {
                    //automatic move on for players that go up against this
                    name = "advance";
                } else {
                    // default name
                    name = col[j];
                }
                String text;
                if(currentRound == 0) {
                    text = name + " ";
                } else if (name.isEmpty()) {
                    text = "";
                } else {
                    text = "- " + name + " ";
                }
                char[] row = grid[j * (int) Math.pow(2, currentRound)];
                for(int c = 0; c < width; c++) {
                    if (c < text.length()) {
                        row[x + c] = text.charAt(c);
                    } else {
                        row[x + c] = '-';
                    }
                }
            }
            if (currentRound < rounds.size() - 1) {
                for (int j = 0; j < col.length; j += 2) {
                    int top = j * (int) Math.pow(2, currentRound);
                    int  bottom = (j+1) * (int) Math.pow(2, currentRound);
                    for (int r = top; r <= bottom; r++) grid[r][x + width] = '|';
                    grid[top][x + width] = '+';
                    grid[bottom][x + width] = '+';
                }
            }
        }

        IO.println();
        for (char[] row : grid) IO.println(new String(row).stripTrailing());
    }
}
