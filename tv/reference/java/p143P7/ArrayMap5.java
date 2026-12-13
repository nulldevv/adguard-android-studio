package p143P7;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p025C6.KMarkers;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P7.o, reason: use source file name */
/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ArrayMap5<T> extends ArrayMap2<T> {

    /* JADX INFO: renamed from: e */
    public final T f4505e;

    /* JADX INFO: renamed from: i */
    public final int f4506i;

    /* JADX INFO: renamed from: P7.o$a */
    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a implements Iterator<T>, KMarkers {

        /* JADX INFO: renamed from: e */
        public boolean f4507e = true;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ArrayMap5<T> f4508i;

        public a(ArrayMap5<T> arrayMap5) {
            this.f4508i = arrayMap5;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f4507e;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f4507e) {
                throw new NoSuchElementException();
            }
            this.f4507e = false;
            return this.f4508i.m5285d();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrayMap5(T value, int i9) {
        super(null);
        Intrinsics.m19859f(value, "value");
        this.f4505e = value;
        this.f4506i = i9;
    }

    @Override // p143P7.ArrayMap2
    /* JADX INFO: renamed from: a */
    public int mo5265a() {
        return 1;
    }

    @Override // p143P7.ArrayMap2
    /* JADX INFO: renamed from: b */
    public void mo5266b(int i9, T value) {
        Intrinsics.m19859f(value, "value");
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: c */
    public final int m5284c() {
        return this.f4506i;
    }

    /* JADX INFO: renamed from: d */
    public final T m5285d() {
        return this.f4505e;
    }

    @Override // p143P7.ArrayMap2
    public T get(int i9) {
        if (i9 == this.f4506i) {
            return this.f4505e;
        }
        return null;
    }

    @Override // p143P7.ArrayMap2, java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this);
    }
}
