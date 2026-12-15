package M8;

import java.util.Iterator;
import u7.a;

/** Sequences.kt */
@kotlin.Metadata(
    d1 = {"\u0000%\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0002\u001a\u00028\u0000H\u0096\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0006\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0017"},
    d2 = {"M8/b$a", "", "next", "()Ljava/lang/Object;", "", "hasNext", "()Z", "Le7/E;", "a", "()V", "iterator", "Ljava/util/Iterator;", "getIterator", "()Ljava/util/Iterator;", "iterator", "", "left", "I", "getLeft", "()I", "setLeft", "(I)V", "left", "kotlin-stdlib"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b$a implements Iterator, a {
    public final Iterator iterator;
    public int left;

    public b$a(b value) {
        this.iterator = b.d(value).iterator();
        this.left = b.c(value);
    }

    public final void a() {
        while (this.left > 0 && this.iterator.hasNext()) {
            this.iterator.next();
            this.left--;
        }
    }

    public boolean hasNext() {
        this.a();
        return this.iterator.hasNext();
    }

    public Object next() {
        this.a();
        return this.iterator.next();
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
