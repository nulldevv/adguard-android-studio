package p143P7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p025C6.KMarkers;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P7.i, reason: use source file name */
/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ArrayMap4 extends ArrayMap2 {

    /* JADX INFO: renamed from: e */
    public static final ArrayMap4 f4496e = new ArrayMap4();

    /* JADX INFO: renamed from: P7.i$a */
    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a implements Iterator, KMarkers {
        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ArrayMap4() {
        super(null);
    }

    @Override // p143P7.ArrayMap2
    /* JADX INFO: renamed from: a */
    public int mo5265a() {
        return 0;
    }

    @Override // p143P7.ArrayMap2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Void get(int i9) {
        return null;
    }

    @Override // p143P7.ArrayMap2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo5266b(int i9, Void value) {
        Intrinsics.m19859f(value, "value");
        throw new IllegalStateException();
    }

    @Override // p143P7.ArrayMap2, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }
}
