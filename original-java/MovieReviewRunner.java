import java.util.ArrayList;

public class MovieReviewRunner
{
    public static void main(String[] args)
    {
        MovieReviewList list = new MovieReviewList();
        
        list.addReview("Shrek", "Simply Breathtaking", 5);
        list.addReview("Shrek", "Simply Breathtaking", 5); //duplicate entry test
        list.addReview("Saw", "Saw it, leaving it", 1);
        list.addReview("Fight Club", "I mean ive seen better", 3);
        list.addReview("Jaws", "Super confusing", 2);

        // for (MovieReview rev: list.getReviews())
        // {
        //     System.out.println(rev);
        // }

        ArrayList<MovieReview> output = list.sortReviews();
        for (MovieReview rev: output)
        {
            System.out.println(rev);
        }

        System.out.println("Average Rating: " + list.getAverageRating());

        System.out.println("Highly Rated Movies: " + list.countHighlyRated(4));
    }
}