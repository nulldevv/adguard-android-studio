package z7;

import f7.J;
import java.util.NoSuchElementException;

/** ProgressionIterators.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0096\u0002\u00a2\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u000eR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0015\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u000e\u00a8\u0006\u0016"},
    d2 = {"Lz7/j;", "Lf7/J;", "", "first", "last", "step", "<init>", "(JJJ)V", "", "hasNext", "()Z", "nextLong", "()J", "step", "J", "getStep", "finalElement", "finalElement", "j", "Z", "next", "next", "kotlin-stdlib"},
    k = 1,
    mv = {1, 9, 0}
)
public final class j extends J {
    public final long step;
    public final long finalElement;
    public boolean j;
    public long next;

    public j(long first, long last, long step) {
        this.step = step;
        this.finalElement = last;
        boolean flag = false;
        if (step > 0L ? first <= last : first >= last) {
            flag = true;
        }

        this.j = flag;
        if (!flag) {
            first = last;
        }

        this.next = first;
    }

    public boolean hasNext() {
        return this.j;
    }

    public long nextLong() {
        long next = this.next;
        if (next == this.finalElement) {
            if (!this.j) {
                throw new NoSuchElementException();
            }

            this.j = false;
        } else {
            this.next = this.step + next;
        }

        return next;
    }
}
