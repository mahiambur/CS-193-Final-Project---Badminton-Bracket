import java.util.*;
//import java.lang.*;


public class Main {
    public static void main(String[] args) {
        
        String answer = IO.readln("How many players: \n");
        //System.out.print("How many players? ");
        int numPlayers = Integer.parseInt(answer.trim());

        ArrayList<Player> players = new ArrayList<>();

        for(int i = 0; i < numPlayers; i++) {
            String name = IO.readln("Enter Player " + (i+1) + " name: \n");
            int rating = Integer.parseInt(IO.readln("Enter Player " + (i+1) + " UBR rating: \n"));

            Player player = new Player(name, rating);
            players.add(player);
        }
        Collections.shuffle(players);   
        Collections.sort(players); 
        ArrayList<Player> backwards = (ArrayList<Player>) players.clone();

        Collections.sort(backwards, Collections.reverseOrder());

        //the size of the bracket needs to be even, the easiest way is to pick the next closest
        int size = 1;
        while (size < numPlayers) size *= 2;

        for(int i = 0; i < size - players.size(); i++) {
            backwards.add(0,null);
        }

        String[] first = new String[size];

        for(int i = 0; i < size/2; i++) {
            first[i *2] = players.get(i).getName();
            if(backwards.get(i) == null) {
                first[i * 2 + 1] = null;
            } else {
                first[i * 2 +1] = backwards.get(i).getName();
            }

        }
        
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
