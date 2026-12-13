package p079H8;

import java.util.Arrays;
import java.util.Iterator;
import p334f7.AbstractIterator2;
import p334f7._Arrays;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H8.d, reason: use source file name */
/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ArrayMap3<T> extends ArrayMap2<T> {

    /* JADX INFO: renamed from: j */
    public static final a f3280j = new a(null);

    /* JADX INFO: renamed from: e */
    public Object[] f3281e;

    /* JADX INFO: renamed from: i */
    public int f3282i;

    /* JADX INFO: renamed from: H8.d$a */
    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: H8.d$b */
    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class b extends AbstractIterator2<T> {

        /* JADX INFO: renamed from: j */
        public int f3283j = -1;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ArrayMap3<T> f3284k;

        public b(ArrayMap3<T> arrayMap3) {
            this.f3284k = arrayMap3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p334f7.AbstractIterator2
        /* JADX INFO: renamed from: a */
        public void mo4472a() {
            do {
                int i10 = this.f3283j + 1;
                this.f3283j = i10;
                if (i10 >= this.f3284k.f3281e.length) {
                    break;
                }
            } while (this.f3284k.f3281e[this.f3283j] == null);
            if (this.f3283j >= this.f3284k.f3281e.length) {
                m28335b();
                return;
            }
            Object obj = this.f3284k.f3281e[this.f3283j];
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            m28336c(obj);
        }
    }

    public ArrayMap3(Object[] objArr, int i10) {
        super(null);
        this.f3281e = objArr;
        this.f3282i = i10;
    }

    /* JADX INFO: renamed from: d */
    private final void m4471d(int i10) {
        Object[] objArr = this.f3281e;
        if (objArr.length > i10) {
            return;
        }
        int length = objArr.length;
        do {
            length *= 2;
        } while (length <= i10);
        Object[] objArrCopyOf = Arrays.copyOf(this.f3281e, length);
        Intrinsics3.m34266f(objArrCopyOf, "copyOf(...)");
        this.f3281e = objArrCopyOf;
    }

    @Override // p079H8.ArrayMap2
    /* JADX INFO: renamed from: a */
    public int mo4468a() {
        return this.f3282i;
    }

    @Override // p079H8.ArrayMap2
    /* JADX INFO: renamed from: b */
    public void mo4469b(int i10, T value) {
        Intrinsics3.m34267g(value, "value");
        m4471d(i10);
        if (this.f3281e[i10] == null) {
            this.f3282i = mo4468a() + 1;
        }
        this.f3281e[i10] = value;
    }

    @Override // p079H8.ArrayMap2
    public T get(int i10) {
        return (T) _Arrays.m28480O(this.f3281e, i10);
    }

    @Override // p079H8.ArrayMap2, java.lang.Iterable
    public Iterator<T> iterator() {
        return new b(this);
    }

    public ArrayMap3() {
        this(new Object[20], 0);
    }
}
