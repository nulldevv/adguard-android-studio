package H6;

import java.util.NoSuchElementException;
import n6.I;

/** ProgressionIterators.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002\u00a2\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u000e\u00a8\u0006\u0016"},
    d2 = {"LH6/g;", "Ln6/I;", "", "first", "last", "step", "<init>", "(III)V", "", "hasNext", "()Z", "nextInt", "()I", "step", "I", "getStep", "finalElement", "finalElement", "hasNext", "Z", "next", "next", "kotlin-stdlib"},
    k = 1,
    mv = {1, 9, 0}
)
public final class g extends I {
    public final int step;
    public final int finalElement;
    public boolean hasNext;
    public int next;

    public g(int first, int last, int step) {
        this.step = step;
        this.finalElement = last;
        boolean flag = false;
        if (step > 0 ? first <= last : first >= last) {
            flag = true;
        }

        this.hasNext = flag;
        if (!flag) {
            first = last;
        }

        this.next = first;
    }

    public boolean hasNext() {
        return this.hasNext;
    }

    public int nextInt() {
        int next = this.next;
        if (next == this.finalElement) {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }

            this.hasNext = false;
        } else {
            this.next = this.step + next;
        }

        return next;
    }
}
