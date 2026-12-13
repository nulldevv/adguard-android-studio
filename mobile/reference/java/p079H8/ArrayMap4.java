package p079H8;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p499u7.KMarkers;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H8.i, reason: use source file name */
/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ArrayMap4 extends ArrayMap2 {

    /* JADX INFO: renamed from: e */
    public static final ArrayMap4 f3298e = new ArrayMap4();

    /* JADX INFO: renamed from: H8.i$a */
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

    @Override // p079H8.ArrayMap2
    /* JADX INFO: renamed from: a */
    public int mo4468a() {
        return 0;
    }

    @Override // p079H8.ArrayMap2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Void get(int i10) {
        return null;
    }

    @Override // p079H8.ArrayMap2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo4469b(int i10, Void value) {
        Intrinsics3.m34267g(value, "value");
        throw new IllegalStateException();
    }

    @Override // p079H8.ArrayMap2, java.lang.Iterable
    public Iterator iterator() {
        return new a();
    }
}
