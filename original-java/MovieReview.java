import java.util.Objects;

public class MovieReview
{
    private String title;
    private String review;
    private int rating;

    public MovieReview(String title_, String review_, int rating_)
    {
        title = title_;
        review = review_;
        rating = rating_;
    }

    public String getTitle()
    {
        return title;
    }

    public int getRating()
    {
        return rating;
    }

    public String toString()
    {
        return "Movie: " + title + "\n Review: " + review + "\n Rating: " + rating;
    }

    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj instanceof MovieReview rev) {
            return(Objects.equals(title, rev.title) && Objects.equals(review, rev.review) && rating == rev.rating);
        }
        return false;
    }

    public int hashCode() {
        return(Objects.hash(title, review, rating));
    }
}