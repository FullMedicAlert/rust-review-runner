import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Comparator;
import java.util.List;

public class MovieReviewList
{
    private HashSet<MovieReview> reviews;
    private HashMap<Integer, HashSet<MovieReview>> ratingBucket;
    private double totalRating = 0;
    private LazyCache<ArrayList<MovieReview>> sortedCache;

    private List<Observer> observers = new ArrayList<>();

    private Comparator<MovieReview> byRating = (a, b) -> Integer.compare(b.getRating(), a.getRating());


    public MovieReviewList()
    {
        reviews = new HashSet<MovieReview>();
        ratingBucket = new HashMap<Integer, HashSet<MovieReview>>();

        sortedCache = new LazyCache<ArrayList<MovieReview>>(this::sortedCacheCompute);
        addObserver(sortedCache);
    }

    private ArrayList<MovieReview> sortedCacheCompute()
    {
        ArrayList<MovieReview> sortedReviews = toArrayList();
        sortedReviews.sort(byRating);
        return sortedReviews;
    }

    public void addReview(MovieReview rev)
    {   
        if (reviews.contains(rev)) return;
        int rating = rev.getRating();
        if (ratingBucket.containsKey(rating)) {
            HashSet<MovieReview> reviewSet = ratingBucket.get(rating);
            reviewSet.add(rev);
        }
        else
        {
            HashSet<MovieReview> reviewSet = new HashSet<MovieReview>();
            reviewSet.add(rev);
            ratingBucket.put(rating, reviewSet);
        }
        totalRating += rating;
        reviews.add(rev);
        notifyObservers();
    }

    public void addReview(String title, String review, int rating)
    {
        MovieReview rev = new MovieReview(title, review, rating);
        addReview(rev);
    }

    public void deleteReview(MovieReview rev)
    {
        int rating = rev.getRating();

        totalRating -= rating;
        HashSet<MovieReview> reviewSet = ratingBucket.get(rating);
 
        reviewSet.remove(rev);
        reviews.remove(rev);
        notifyObservers();
    }

    public double getAverageRating()
    {
        double avgRating = 0.0;
        if (reviews.size() > 0)
        {
            avgRating = totalRating / reviews.size();
        }
        return avgRating;
    }

    public int countHighlyRated(int minRating)
    {
        int high = 0;
        for (int i = minRating; i <= 5; i++)
        {
            if (ratingBucket.containsKey(i)) {
                high += ratingBucket.get(i).size();
            }
        }
        return high;
    }

    public int getReviewCount()
    {
        return reviews.size();
    }

    public HashSet<MovieReview> getReviews()
    {
        return new HashSet<MovieReview>(reviews);
    }

    private ArrayList<MovieReview> toArrayList()
    { 
        return new ArrayList<MovieReview>(reviews);
    }

    public ArrayList<MovieReview> sortReviews() {
        return sortedCache.getData();
    }

    public void addObserver(Observer o)
    {
        observers.add(o);
    }

    private void notifyObservers()
    {
        for (Observer o : observers)
        {
            o.update();
        } 
    }
}