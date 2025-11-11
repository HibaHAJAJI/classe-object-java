public class Movie {
    String titre;
    int rating;
    public Movie(String titre,int rating){
        this.titre=titre;
        this.rating=rating;
    }
    public void displayRating(){
        if(rating>8){
            System.out.println("Excellent");
        }else if(rating<8 && rating>5){
            System.out.println("Good");
        }else {
            System.out.println("Poor");
        }
    }
    public static void main(String[]args){
        Movie movie = new Movie("the King",9);
        movie.displayRating();
    }
}
