package M8;

import java.util.Iterator;
import java.util.NoSuchElementException;
import u7.a;

/** Sequences.kt */
@kotlin.Metadata(
    d1 = {"\u0000%\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0010\u0010\u0002\u001a\u00028\u0000H\u0096\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004H\u0096\u0002\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002\u00a2\u0006\u0004\b\b\u0010\tR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00018\u0006\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001c\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0003\"\u0004\b\u001a\u0010\u001b\u00a8\u0006\u001d"},
    d2 = {"M8/e$a", "", "next", "()Ljava/lang/Object;", "", "hasNext", "()Z", "Le7/E;", "a", "()V", "e", "Ljava/util/Iterator;", "getIterator", "()Ljava/util/Iterator;", "iterator", "", "nextState", "I", "getNextState", "()I", "setNextState", "(I)V", "nextState", "nextItem", "Ljava/lang/Object;", "getNextItem", "setNextItem", "(Ljava/lang/Object;)V", "nextItem", "kotlin-stdlib"},
    k = 1,
    mv = {1, 9, 0}
)
public final class e$a implements Iterator, a {
    public final Iterator e;
    public int nextState;
    public Object nextItem;
    public final e k;

    public e$a(e value) {
        this.k = value;
        this.e = M8.e.e(value).iterator();
        this.nextState = -1;
    }

    public final void a() {
        while (this.e.hasNext()) {
            Object value = this.e.next();
            if ((Boolean)M8.e.c(this.k).invoke(value) == M8.e.d(this.k)) {
                this.nextItem = value;
                this.nextState = 1;
                return;
            }
        }

        this.nextState = 0;
    }

    public boolean hasNext() {
        if (this.nextState == -1) {
            this.a();
        }

        int nextState = this.nextState;
        boolean flag = true;
        if (nextState != 1) {
            flag = false;
        }

        return flag;
    }

    public Object next() {
        if (this.nextState == -1) {
            this.a();
        }

        if (this.nextState != 0) {
            Object nextItem = this.nextItem;
            this.nextItem = null;
            this.nextState = -1;
            return nextItem;
        } else {
            throw new NoSuchElementException();
        }
    }

    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
