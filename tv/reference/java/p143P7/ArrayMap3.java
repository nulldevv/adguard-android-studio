package p143P7;

import java.util.Arrays;
import java.util.Iterator;
import p386n6.AbstractIterator2;
import p386n6._Arrays;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P7.d, reason: use source file name */
/* JADX INFO: compiled from: ArrayMap.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ArrayMap3<T> extends ArrayMap2<T> {

    /* JADX INFO: renamed from: j */
    public static final a f4478j = new a(null);

    /* JADX INFO: renamed from: e */
    public Object[] f4479e;

    /* JADX INFO: renamed from: i */
    public int f4480i;

    /* JADX INFO: renamed from: P7.d$a */
    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: P7.d$b */
    /* JADX INFO: compiled from: ArrayMap.kt */
    public static final class b extends AbstractIterator2<T> {

        /* JADX INFO: renamed from: j */
        public int f4481j = -1;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ArrayMap3<T> f4482k;

        public b(ArrayMap3<T> arrayMap3) {
            this.f4482k = arrayMap3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p386n6.AbstractIterator2
        /* JADX INFO: renamed from: a */
        public void mo5269a() {
            do {
                int i9 = this.f4481j + 1;
                this.f4481j = i9;
                if (i9 >= this.f4482k.f4479e.length) {
                    break;
                }
            } while (this.f4482k.f4479e[this.f4481j] == null);
            if (this.f4481j >= this.f4482k.f4479e.length) {
                m22043b();
                return;
            }
            Object obj = this.f4482k.f4479e[this.f4481j];
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type T of org.jetbrains.kotlin.util.ArrayMapImpl");
            m22044c(obj);
        }
    }

    public ArrayMap3(Object[] objArr, int i9) {
        super(null);
        this.f4479e = objArr;
        this.f4480i = i9;
    }

    /* JADX INFO: renamed from: d */
    private final void m5268d(int i9) {
        Object[] objArr = this.f4479e;
        if (objArr.length > i9) {
            return;
        }
        int length = objArr.length;
        do {
            length *= 2;
        } while (length <= i9);
        Object[] objArrCopyOf = Arrays.copyOf(this.f4479e, length);
        Intrinsics.m19858e(objArrCopyOf, "copyOf(...)");
        this.f4479e = objArrCopyOf;
    }

    @Override // p143P7.ArrayMap2
    /* JADX INFO: renamed from: a */
    public int mo5265a() {
        return this.f4480i;
    }

    @Override // p143P7.ArrayMap2
    /* JADX INFO: renamed from: b */
    public void mo5266b(int i9, T value) {
        Intrinsics.m19859f(value, "value");
        m5268d(i9);
        if (this.f4479e[i9] == null) {
            this.f4480i = mo5265a() + 1;
        }
        this.f4479e[i9] = value;
    }

    @Override // p143P7.ArrayMap2
    public T get(int i9) {
        return (T) _Arrays.m22182O(this.f4479e, i9);
    }

    @Override // p143P7.ArrayMap2, java.lang.Iterable
    public Iterator<T> iterator() {
        return new b(this);
    }

    public ArrayMap3() {
        this(new Object[20], 0);
    }
}
