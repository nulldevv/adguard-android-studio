package p079H8;

import java.util.Iterator;
import java.util.NoSuchElementException;
import p499u7.KMarkers;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H8.o, reason: use source file name */
/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ArrayMap5<T> extends ArrayMap2<T> {

    /* JADX INFO: renamed from: e */
    public final T f3307e;

    /* JADX INFO: renamed from: i */
    public final int f3308i;

    /* JADX INFO: renamed from: H8.o$a */
    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a implements Iterator<T>, KMarkers {

        /* JADX INFO: renamed from: e */
        public boolean f3309e = true;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ArrayMap5<T> f3310i;

        public a(ArrayMap5<T> arrayMap5) {
            this.f3310i = arrayMap5;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f3309e;
        }

        @Override // java.util.Iterator
        public T next() {
            if (!this.f3309e) {
                throw new NoSuchElementException();
            }
            this.f3309e = false;
            return this.f3310i.m4489d();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrayMap5(T value, int i10) {
        super(null);
        Intrinsics3.m34267g(value, "value");
        this.f3307e = value;
        this.f3308i = i10;
    }

    @Override // p079H8.ArrayMap2
    /* JADX INFO: renamed from: a */
    public int mo4468a() {
        return 1;
    }

    @Override // p079H8.ArrayMap2
    /* JADX INFO: renamed from: b */
    public void mo4469b(int i10, T value) {
        Intrinsics3.m34267g(value, "value");
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: c */
    public final int m4488c() {
        return this.f3308i;
    }

    /* JADX INFO: renamed from: d */
    public final T m4489d() {
        return this.f3307e;
    }

    @Override // p079H8.ArrayMap2
    public T get(int i10) {
        if (i10 == this.f3308i) {
            return this.f3307e;
        }
        return null;
    }

    @Override // p079H8.ArrayMap2, java.lang.Iterable
    public Iterator<T> iterator() {
        return new a(this);
    }
}
