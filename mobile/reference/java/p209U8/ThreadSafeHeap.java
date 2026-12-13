package p209U8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p209U8.ThreadSafeHeap2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U8.N, reason: use source file name */
/* JADX INFO: compiled from: ThreadSafeHeap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0004j\u0002`\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b\u000f\u0010\tJ\u0017\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u0010H\u0082\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u0010H\u0082\u0010¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010 R$\u0010$\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00108F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b\u001d\u0010\u0018R\u0011\u0010'\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u000b\u0010)\u001a\u00020(8\u0002X\u0082\u0004¨\u0006*"}, m34209d2 = {"LU8/N;", "LU8/O;", "", "T", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "e", "()LU8/O;", IntegerTokenConverter.CONVERTER_KEY, "node", "", "g", "(LU8/O;)Z", "b", "", "index", "h", "(I)LU8/O;", "Le7/E;", "a", "(LU8/O;)V", "l", "(I)V", "k", "", "f", "()[LU8/O;", "j", "m", "(II)V", "[LU8/O;", "value", "c", "()I", "size", DateTokenConverter.CONVERTER_KEY, "()Z", "isEmpty", "Lkotlinx/atomicfu/AtomicInt;", "_size", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public class ThreadSafeHeap<T extends ThreadSafeHeap2 & Comparable<? super T>> {

    /* JADX INFO: renamed from: b */
    public static final AtomicIntegerFieldUpdater f10499b = AtomicIntegerFieldUpdater.newUpdater(ThreadSafeHeap.class, "_size");
    private volatile int _size;
    public T[] a;

    /* JADX INFO: renamed from: a */
    public final void m11919a(T node) {
        node.mo9916c(this);
        ThreadSafeHeap2[] threadSafeHeap2ArrM11924f = m11924f();
        int iM11921c = m11921c();
        m11928j(iM11921c + 1);
        threadSafeHeap2ArrM11924f[iM11921c] = node;
        node.mo9919i(iM11921c);
        m11930l(iM11921c);
    }

    /* JADX INFO: renamed from: b */
    public final T m11920b() {
        T[] tArr = this.a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final int m11921c() {
        return f10499b.get(this);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m11922d() {
        return m11921c() == 0;
    }

    /* JADX INFO: renamed from: e */
    public final T m11923e() {
        T t10;
        synchronized (this) {
            t10 = (T) m11920b();
        }
        return t10;
    }

    /* JADX INFO: renamed from: f */
    public final T[] m11924f() {
        T[] tArr = this.a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new ThreadSafeHeap2[4];
            this.a = tArr2;
            return tArr2;
        }
        if (m11921c() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, m11921c() * 2);
        Intrinsics3.m34266f(objArrCopyOf, "copyOf(this, newSize)");
        T[] tArr3 = (T[]) ((ThreadSafeHeap2[]) objArrCopyOf);
        this.a = tArr3;
        return tArr3;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m11925g(T node) {
        boolean z9;
        synchronized (this) {
            if (node.mo9917e() == null) {
                z9 = false;
            } else {
                m11926h(node.mo9918f());
                z9 = true;
            }
        }
        return z9;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    /* JADX INFO: renamed from: h */
    public final T m11926h(int index) {
        T[] tArr = this.a;
        Intrinsics3.m34264d(tArr);
        m11928j(m11921c() - 1);
        if (index < m11921c()) {
            m11931m(index, m11921c());
            int i10 = (index - 1) / 2;
            if (index > 0) {
                T t10 = tArr[index];
                Intrinsics3.m34264d(t10);
                T t11 = tArr[i10];
                Intrinsics3.m34264d(t11);
                if (((Comparable) t10).compareTo(t11) < 0) {
                    m11931m(index, i10);
                    m11930l(i10);
                } else {
                    m11929k(index);
                }
            } else {
                m11929k(index);
            }
        }
        T t12 = tArr[m11921c()];
        Intrinsics3.m34264d(t12);
        t12.mo9916c(null);
        t12.mo9919i(-1);
        tArr[m11921c()] = null;
        return t12;
    }

    /* JADX INFO: renamed from: i */
    public final T m11927i() {
        T t10;
        synchronized (this) {
            t10 = m11921c() > 0 ? (T) m11926h(0) : null;
        }
        return t10;
    }

    /* JADX INFO: renamed from: j */
    public final void m11928j(int i10) {
        f10499b.set(this, i10);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX INFO: renamed from: k */
    public final void m11929k(int i10) {
        while (true) {
            int i11 = i10 * 2;
            int i12 = i11 + 1;
            if (i12 >= m11921c()) {
                return;
            }
            T[] tArr = this.a;
            Intrinsics3.m34264d(tArr);
            int i13 = i11 + 2;
            if (i13 < m11921c()) {
                T t10 = tArr[i13];
                Intrinsics3.m34264d(t10);
                T t11 = tArr[i12];
                Intrinsics3.m34264d(t11);
                if (((Comparable) t10).compareTo(t11) >= 0) {
                    i13 = i12;
                }
            } else {
                i13 = i12;
            }
            T t12 = tArr[i10];
            Intrinsics3.m34264d(t12);
            T t13 = tArr[i13];
            Intrinsics3.m34264d(t13);
            if (((Comparable) t12).compareTo(t13) <= 0) {
                return;
            }
            m11931m(i10, i13);
            i10 = i13;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m11930l(int i10) {
        while (i10 > 0) {
            T[] tArr = this.a;
            Intrinsics3.m34264d(tArr);
            int i11 = (i10 - 1) / 2;
            T t10 = tArr[i11];
            Intrinsics3.m34264d(t10);
            T t11 = tArr[i10];
            Intrinsics3.m34264d(t11);
            if (((Comparable) t10).compareTo(t11) <= 0) {
                return;
            }
            m11931m(i10, i11);
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m11931m(int i10, int j10) {
        T[] tArr = this.a;
        Intrinsics3.m34264d(tArr);
        T t10 = tArr[j10];
        Intrinsics3.m34264d(t10);
        T t11 = tArr[i10];
        Intrinsics3.m34264d(t11);
        tArr[i10] = t10;
        tArr[j10] = t11;
        t10.mo9919i(i10);
        t11.mo9919i(j10);
    }
}
