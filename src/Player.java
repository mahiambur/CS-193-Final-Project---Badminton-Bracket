//Stores information about each individual player
public class Player implements Comparable<Object>{
    private String name;
    private int UBR;

    public Player(String name, int rating) {
        this.name = name;
        this.UBR = rating;
    }

    public String getName() {
        return this.name;
    }
    public int getRating() {
        return this.UBR;
    }
    //compares Player objects with their UBR ratings
    @Override
    public int compareTo(Object o) {
        if(o instanceof Player) {
            Player other = (Player)o;
            if (this.UBR > other.getRating()) {
                return -1;
            } else if(this.UBR < other.getRating()){
                return 1;
            } else {
                return -1;
            }
        }
        return 0;
    }
}
