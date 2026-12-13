package p267c8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.lang.Comparable;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p267c8.ThreadSafeHeap2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c8.N, reason: use source file name */
/* JADX INFO: compiled from: ThreadSafeHeap.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000*\u0012\b\u0000\u0010\u0003*\u00020\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0004j\u0002`\u0005B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00018\u0000H\u0001¢\u0006\u0004\b\u000f\u0010\tJ\u0017\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00028\u0000H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0018\u0010\u0017\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u0010H\u0082\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u0010H\u0082\u0010¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001e\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010 R$\u0010$\u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u00108F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b\"\u0010#\"\u0004\b\u001d\u0010\u0018R\u0011\u0010'\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b%\u0010&R\u000b\u0010)\u001a\u00020(8\u0002X\u0082\u0004¨\u0006*"}, m19802d2 = {"Lc8/N;", "Lc8/O;", "", "T", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "<init>", "()V", "e", "()Lc8/O;", IntegerTokenConverter.CONVERTER_KEY, "node", "", "g", "(Lc8/O;)Z", "b", "", "index", "h", "(I)Lc8/O;", "Lm6/E;", "a", "(Lc8/O;)V", "l", "(I)V", "k", "", "f", "()[Lc8/O;", "j", "m", "(II)V", "[Lc8/O;", "value", "c", "()I", "size", DateTokenConverter.CONVERTER_KEY, "()Z", "isEmpty", "Lkotlinx/atomicfu/AtomicInt;", "_size", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public class ThreadSafeHeap<T extends ThreadSafeHeap2 & Comparable<? super T>> {

    /* JADX INFO: renamed from: b */
    public static final AtomicIntegerFieldUpdater f8576b = AtomicIntegerFieldUpdater.newUpdater(ThreadSafeHeap.class, "_size");
    private volatile int _size;
    public T[] a;

    /* JADX INFO: renamed from: a */
    public final void m10341a(T node) {
        node.mo7905e(this);
        ThreadSafeHeap2[] threadSafeHeap2ArrM10346f = m10346f();
        int iM10343c = m10343c();
        m10350j(iM10343c + 1);
        threadSafeHeap2ArrM10346f[iM10343c] = node;
        node.mo7908i(iM10343c);
        m10352l(iM10343c);
    }

    /* JADX INFO: renamed from: b */
    public final T m10342b() {
        T[] tArr = this.a;
        if (tArr != null) {
            return tArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final int m10343c() {
        return f8576b.get(this);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10344d() {
        return m10343c() == 0;
    }

    /* JADX INFO: renamed from: e */
    public final T m10345e() {
        T t9;
        synchronized (this) {
            t9 = (T) m10342b();
        }
        return t9;
    }

    /* JADX INFO: renamed from: f */
    public final T[] m10346f() {
        T[] tArr = this.a;
        if (tArr == null) {
            T[] tArr2 = (T[]) new ThreadSafeHeap2[4];
            this.a = tArr2;
            return tArr2;
        }
        if (m10343c() < tArr.length) {
            return tArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(tArr, m10343c() * 2);
        Intrinsics.m19858e(objArrCopyOf, "copyOf(this, newSize)");
        T[] tArr3 = (T[]) ((ThreadSafeHeap2[]) objArrCopyOf);
        this.a = tArr3;
        return tArr3;
    }

    /* JADX INFO: renamed from: g */
    public final boolean m10347g(T node) {
        boolean z9;
        synchronized (this) {
            if (node.mo7907g() == null) {
                z9 = false;
            } else {
                m10348h(node.mo7906f());
                z9 = true;
            }
        }
        return z9;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    /* JADX INFO: renamed from: h */
    public final T m10348h(int index) {
        T[] tArr = this.a;
        Intrinsics.m19856c(tArr);
        m10350j(m10343c() - 1);
        if (index < m10343c()) {
            m10353m(index, m10343c());
            int i9 = (index - 1) / 2;
            if (index > 0) {
                T t9 = tArr[index];
                Intrinsics.m19856c(t9);
                T t10 = tArr[i9];
                Intrinsics.m19856c(t10);
                if (((Comparable) t9).compareTo(t10) < 0) {
                    m10353m(index, i9);
                    m10352l(i9);
                } else {
                    m10351k(index);
                }
            } else {
                m10351k(index);
            }
        }
        T t11 = tArr[m10343c()];
        Intrinsics.m19856c(t11);
        t11.mo7905e(null);
        t11.mo7908i(-1);
        tArr[m10343c()] = null;
        return t11;
    }

    /* JADX INFO: renamed from: i */
    public final T m10349i() {
        T t9;
        synchronized (this) {
            t9 = m10343c() > 0 ? (T) m10348h(0) : null;
        }
        return t9;
    }

    /* JADX INFO: renamed from: j */
    public final void m10350j(int i9) {
        f8576b.set(this, i9);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX INFO: renamed from: k */
    public final void m10351k(int i9) {
        while (true) {
            int i10 = i9 * 2;
            int i11 = i10 + 1;
            if (i11 >= m10343c()) {
                return;
            }
            T[] tArr = this.a;
            Intrinsics.m19856c(tArr);
            int i12 = i10 + 2;
            if (i12 < m10343c()) {
                T t9 = tArr[i12];
                Intrinsics.m19856c(t9);
                T t10 = tArr[i11];
                Intrinsics.m19856c(t10);
                if (((Comparable) t9).compareTo(t10) >= 0) {
                    i12 = i11;
                }
            } else {
                i12 = i11;
            }
            T t11 = tArr[i9];
            Intrinsics.m19856c(t11);
            T t12 = tArr[i12];
            Intrinsics.m19856c(t12);
            if (((Comparable) t11).compareTo(t12) <= 0) {
                return;
            }
            m10353m(i9, i12);
            i9 = i12;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m10352l(int i9) {
        while (i9 > 0) {
            T[] tArr = this.a;
            Intrinsics.m19856c(tArr);
            int i10 = (i9 - 1) / 2;
            T t9 = tArr[i10];
            Intrinsics.m19856c(t9);
            T t10 = tArr[i9];
            Intrinsics.m19856c(t10);
            if (((Comparable) t9).compareTo(t10) <= 0) {
                return;
            }
            m10353m(i9, i10);
            i9 = i10;
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m10353m(int i9, int j9) {
        T[] tArr = this.a;
        Intrinsics.m19856c(tArr);
        T t9 = tArr[j9];
        Intrinsics.m19856c(t9);
        T t10 = tArr[i9];
        Intrinsics.m19856c(t10);
        tArr[i9] = t9;
        tArr[j9] = t10;
        t9.mo7908i(i9);
        t10.mo7908i(j9);
    }
}
