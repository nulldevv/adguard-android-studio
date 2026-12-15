package M8;

import java.util.Iterator;
import java.util.NoSuchElementException;
import u7.a;

/** Sequences.kt */
@kotlin.Metadata(
    d1 = {"\u0000!\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0096\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00028\u0000H\u0096\u0002\u00a2\u0006\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0006\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0017"},
    d2 = {"M8/q$a", "", "Le7/E;", "a", "()V", "", "hasNext", "()Z", "next", "()Ljava/lang/Object;", "iterator", "Ljava/util/Iterator;", "getIterator", "()Ljava/util/Iterator;", "iterator", "", "position", "I", "getPosition", "()I", "setPosition", "(I)V", "position", "kotlin-stdlib"},
    k = 1,
    mv = {1, 9, 0}
)
public final class q$a implements Iterator, a {
    public final Iterator iterator;
    public int position;
    public final q j;

    public q$a(q value) {
        this.j = value;
        this.iterator = q.d(value).iterator();
    }

    private final void a() {
        while (this.position < q.e(this.j) && this.iterator.hasNext()) {
            this.iterator.next();
            this.position++;
        }
    }

    public boolean hasNext() {
        this.a();
        boolean flag = this.position < q.c(this.j) && this.iterator.hasNext();

        return flag;
    }

    public Object next() {
        this.a();
        if (this.position < q.c(this.j)) {
            this.position++;
            return this.iterator.next();
        } else {
            throw new NoSuchElementException();
        }
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
