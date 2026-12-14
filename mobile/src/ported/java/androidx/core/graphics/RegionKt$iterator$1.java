package androidx.core.graphics;

/** Region.kt */
public final class RegionKt$iterator$1 implements java.util.Iterator, u7.a {
    private boolean hasMore;
    private final android.graphics.RegionIterator iterator;
    private final android.graphics.Rect rect;

    public RegionKt$iterator$1(android.graphics.Region region) {
        android.graphics.RegionIterator regionIterator = new android.graphics.RegionIterator(region);
        this.iterator = regionIterator;
        android.graphics.Rect rect = new android.graphics.Rect();
        this.rect = rect;
        boolean flag = regionIterator.next(rect);
        this.hasMore = flag;
    }

    public boolean hasNext() {
        return this.hasMore;
    }

    public android.graphics.Rect nextTyped() {
        boolean flag = this.hasMore;
        if (!flag) {
            IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException();
            throw indexOutOfBoundsException;
        }
        android.graphics.Rect rect2 = this.rect;
        android.graphics.Rect rect3 = new android.graphics.Rect(rect2);
        android.graphics.RegionIterator regionIterator = this.iterator;
        android.graphics.Rect rect4 = this.rect;
        boolean flag2 = regionIterator.next(rect4);
        this.hasMore = flag2;
        return rect3;
    }

    public Object next() {
        android.graphics.Rect rect = this.nextTyped();
        return rect;
    }

    public void remove() {
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException("Operation is not supported for read-only collection");
        throw unsupportedOperationException;
    }
}
