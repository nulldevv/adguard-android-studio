package U7;

import C6.a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.p;

/** Sequences.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0015\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0002\u001a\u00028\u0000H\u0096\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002\u00a2\u0006\u0004\b\u0007\u0010\u0006R\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00018\u0006\u00a2\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\r\u0010\t\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0012"},
    d2 = {"U7/f$a", "", "next", "()Ljava/lang/Object;", "", "hasNext", "()Z", "a", "iterator", "Ljava/util/Iterator;", "getIterator", "()Ljava/util/Iterator;", "iterator", "itemIterator", "getItemIterator", "setItemIterator", "(Ljava/util/Iterator;)V", "itemIterator", "kotlin-stdlib"},
    k = 1,
    mv = {1, 9, 0}
)
public final class f$a implements Iterator, a {
    public final Iterator iterator;
    public Iterator itemIterator;
    public final f j;

    public f$a(f value) {
        this.j = value;
        this.iterator = f.c(value).iterator();
    }

    public final boolean a() {
        Iterator itemIterator = this.itemIterator;
        if (itemIterator != null && !itemIterator.hasNext()) {
            this.itemIterator = null;
        }

        while (this.itemIterator == null) {
            if (!this.iterator.hasNext()) {
                return false;
            }

            itemIterator = (Iterator)this.iterator.next();
            itemIterator = (Iterator)f.b(this.j).invoke(f.d(this.j).invoke(itemIterator));
            if (itemIterator.hasNext()) {
                this.itemIterator = itemIterator;
                break;
            }
        }

        return true;
    }

    public boolean hasNext() {
        return this.a();
    }

    public Object next() {
        if (this.a()) {
            Iterator itemIterator = this.itemIterator;
            p.c(itemIterator);
            return itemIterator.next();
        } else {
            throw new NoSuchElementException();
        }
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
