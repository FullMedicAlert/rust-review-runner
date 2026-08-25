import java.util.function.Supplier;

public class LazyCache<T> implements Observer
{
    private boolean dirty;
    private T cache;
    private Supplier<T> recompute;

    public LazyCache(Supplier<T> supplier)
    {
        dirty = false;
        recompute = supplier;
        refresh();
    }

    public void refresh()
    {
        cache = recompute.get();
        dirty = false;
    }

    public void invalidate()
    {
        dirty = true;
    }

    public T getData()
    {
        if (!dirty) return cache;
        cache = recompute.get();
        dirty = false;
        return cache;
    }

    public void update()
    {
        invalidate();
    }
}