package z7;

import f7.p;
import java.util.NoSuchElementException;

/** ProgressionIterators.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tH\u0096\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u000fR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0017\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0016\u0010\u000f\u00a8\u0006\u0018"},
    d2 = {"Lz7/b;", "Lf7/p;", "", "first", "last", "", "step", "<init>", "(CCI)V", "", "hasNext", "()Z", "a", "()C", "step", "I", "getStep", "()I", "finalElement", "finalElement", "hasNext", "Z", "next", "next", "kotlin-stdlib"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b extends p {
    public final int step;
    public final int finalElement;
    public boolean hasNext;
    public int next;

    public b(char first, char last, int step) {
        this.step = step;
        this.finalElement = last;
        boolean flag = false;
        if (step > 0 ? kotlin.jvm.internal.p.i(first, last) <= 0 : kotlin.jvm.internal.p.i(first, last) >= 0) {
            flag = true;
        }

        this.hasNext = flag;
        if (!flag) {
            first = last;
        }

        this.next = first;
    }

    public char a() {
        int next = this.next;
        if (next == this.finalElement) {
            if (!this.hasNext) {
                throw new NoSuchElementException();
            }

            this.hasNext = false;
        } else {
            this.next = this.step + next;
        }

        return (char)next;
    }

    public boolean hasNext() {
        return this.hasNext;
    }
}
