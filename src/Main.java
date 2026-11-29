
import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        String answer = IO.readln("How many players: \n");
        int numPlayers = 0;
        try {
            numPlayers = Integer.parseInt(answer.trim());
        } catch (NumberFormatException e) {
            IO.println("Invalid number");
        }
        
        if (numPlayers <= 1) {
            IO.println("That is not enough players to create a bracket");
            return;
        }

        ArrayList<Player> players = new ArrayList<>();
        //creates Player objects (defaults to 0 for invalid)
        for (int i = 0; i < numPlayers; i++) {
            String name = IO.readln("Enter Player " + (i + 1) + " name: \n");
            int rating = 0;
            try {

                rating = Integer.parseInt(IO.readln("Enter Player " + (i + 1) + " UBR rating: \n"));
            } catch (NumberFormatException e) {
                IO.println("That isn't a valid rating, defaulting to 0.");
            }

            Player player = new Player(name, rating);
            players.add(player);
        }
        //sort the players backwards and forwards based on rating to create opposite matchups
        Collections.shuffle(players);
        Collections.sort(players);
        ArrayList<Player> backwards = (ArrayList<Player>) players.clone();

        Collections.sort(backwards, Collections.reverseOrder());

        //the size of the bracket needs to be and even power of 2, the easiest way is to pick the next closest
        int size = 1;
        while (size < numPlayers) {
            size *= 2;
        }

        for (int i = 0; i < size - players.size(); i++) {
            backwards.add(0, null);
        }

        String[] first = new String[size];

        for (int i = 0; i < size / 2; i++) {
            first[i * 2] = players.get(i).getName();
            if (backwards.get(i) == null) {
                first[i * 2 + 1] = null;
            } else {
                first[i * 2 + 1] = backwards.get(i).getName();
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
                } else {
                    next[j] = "";
                }
            }
            rounds.add(next);
            previous = next;
        }

        String bracket = printBracket(rounds);

        IO.println();
        IO.println(bracket);
        //Save the printed String to a file of the user's choice
        String fileMake = IO.readln("Do you want to save this bracket to a file? (y/n): \n");
        if (("y").equals(fileMake.toLowerCase().trim())) {
            String filePath = IO.readln("Enter a valid filePath: \n");
            try {
                PrintWriter pw = new PrintWriter(new FileOutputStream(filePath), true);
                pw.println(bracket);
                pw.close();
            } catch (IOException e) {
                IO.println("Invalid File Type");
            } catch (Exception e) {
                IO.println("Something went wrong");
                e.printStackTrace();
            }
        }
    }

    // returns a formatted String which can be used to print or save to a file
    public static String printBracket(ArrayList<String[]> rounds) {

        StringBuilder builder = new StringBuilder(); //allows for dynamic String alteration

        int size = rounds.get(0).length;
        int width = 3;
        for (String playerthing : rounds.get(0)) {
            if (playerthing != null) {
                width = Math.max(width, playerthing.length());
            }
        }
        width += 4;

        char[][] grid = new char[size][rounds.size() * (width + 1)];
        for (char[] row : grid) {
            Arrays.fill(row, ' ');
        }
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
                if (currentRound == 0) {
                    text = name + " ";
                } else if (name.isEmpty()) {
                    text = "";
                } else {
                    text = "- " + name + " ";
                }
                char[] row = grid[j * (int) Math.pow(2, currentRound)];
                for (int c = 0; c < width; c++) {
                    if (c < text.length()) {
                        row[x + c] = text.charAt(c);
                    } else {
                        row[x + c] = '-';
                    }
                }
            }
            //only enters if there is still a round
            //prints the padding connectors to connect pairs of players with | and +
            if (currentRound < rounds.size() - 1) {
                for (int j = 0; j < col.length; j += 2) {
                    int top = j * (int) Math.pow(2, currentRound);
                    int bottom = (j + 1) * (int) Math.pow(2, currentRound);
                    for (int r = top; r <= bottom; r++) {
                        grid[r][x + width] = '|';
                    }
                    grid[top][x + width] = '+';
                    grid[bottom][x + width] = '+';
                }
            }
        }

        for (char[] row : grid) {
            builder.append(new String(row).stripTrailing()).append("\n");
        }
        return builder.toString();
    }
}
