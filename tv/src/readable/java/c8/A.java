package c8;

import H6.l;
import java.util.concurrent.atomic.AtomicReferenceArray;

/** ResizableAtomicArray.kt */
@kotlin.Metadata(
    d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bJ\u001a\u0010\n\u001a\u0004\u0018\u00018\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0086\u0002\u00a2\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00018\u0000\u00a2\u0006\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00108\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0013"},
    d2 = {"Lc8/A;", "T", "", "", "initialLength", "<init>", "(I)V", "a", "()I", "index", "b", "(I)Ljava/lang/Object;", "value", "Lm6/E;", "c", "(ILjava/lang/Object;)V", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "array", "Ljava/util/concurrent/atomic/AtomicReferenceArray;", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public final class A {
    private volatile AtomicReferenceArray array;

    public A(int initialLength) {
        this.array = new AtomicReferenceArray(initialLength);
    }

    public final int a() {
        return this.array.length();
    }

    public final Object b(int index) {
        AtomicReferenceArray array = this.array;
        Object value;
        if (index < array.length()) {
            value = array.get(index);
        } else {
            value = null;
        }

        return value;
    }

    public final void c(int index, Object value) {
        AtomicReferenceArray array = this.array;
        int number = array.length();
        if (index < number) {
            array.set(index, value);
        } else {
            AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(l.c(index + 1, number * 2));

            for (int index2 = 0; index2 < number; index2++) {
                atomicReferenceArray.set(index2, array.get(index2));
            }

            atomicReferenceArray.set(index, value);
            this.array = atomicReferenceArray;
        }
    }
}
