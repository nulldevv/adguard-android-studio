package p334f7;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f7.U, reason: use source file name */
/* JADX INFO: compiled from: SlidingWindow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u001f\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\n\u0010\rJ\u0018\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0004\b\u0001\u0010\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0014¢\u0006\u0004\b\u0018\u0010\u001aJ\u001b\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00028\u0000¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010\rR\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010&R\u0016\u0010(\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010&R$\u0010-\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010,¨\u0006."}, m34209d2 = {"Lf7/U;", "T", "Lf7/c;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "", "buffer", "", "filledSize", "<init>", "([Ljava/lang/Object;I)V", "capacity", "(I)V", "index", "get", "(I)Ljava/lang/Object;", "", "h", "()Z", "", "iterator", "()Ljava/util/Iterator;", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "maxCapacity", "g", "(I)Lf7/U;", "element", "Le7/E;", "e", "(Ljava/lang/Object;)V", "n", "j", IntegerTokenConverter.CONVERTER_KEY, "[Ljava/lang/Object;", "I", "k", "startIndex", "<set-?>", "l", "a", "()I", "size", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SlidingWindow<T> extends AbstractList<T> implements RandomAccess {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Object[] buffer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int startIndex;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int size;

    /* JADX INFO: renamed from: f7.U$a */
    /* JADX INFO: compiled from: SlidingWindow.kt */
    @Metadata(m34208d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\u000b"}, m34209d2 = {"f7/U$a", "Lf7/b;", "Le7/E;", "a", "()V", "", "j", "I", "count", "k", "index", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends AbstractIterator2<T> {

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public int count;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public int index;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ SlidingWindow<T> f31907l;

        public a(SlidingWindow<T> slidingWindow) {
            this.f31907l = slidingWindow;
            this.count = slidingWindow.size();
            this.index = slidingWindow.startIndex;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p334f7.AbstractIterator2
        /* JADX INFO: renamed from: a */
        public void mo4472a() {
            if (this.count == 0) {
                m28335b();
                return;
            }
            m28336c(this.f31907l.buffer[this.index]);
            this.index = (this.index + 1) % this.f31907l.capacity;
            this.count--;
        }
    }

    public SlidingWindow(Object[] buffer, int i10) {
        Intrinsics3.m34267g(buffer, "buffer");
        this.buffer = buffer;
        if (i10 < 0) {
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i10).toString());
        }
        if (i10 <= buffer.length) {
            this.capacity = buffer.length;
            this.size = i10;
            return;
        }
        throw new IllegalArgumentException(("ring buffer filled size: " + i10 + " cannot be larger than the buffer size: " + buffer.length).toString());
    }

    @Override // p334f7.AbstractCollection
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: e */
    public final void m28301e(T element) {
        if (m28303h()) {
            throw new IllegalStateException("ring buffer is full");
        }
        this.buffer[(this.startIndex + size()) % this.capacity] = element;
        this.size = size() + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final SlidingWindow<T> m28302g(int maxCapacity) {
        Object[] array;
        int i10 = this.capacity;
        int iM40822f = _Ranges.m40822f(i10 + (i10 >> 1) + 1, maxCapacity);
        if (this.startIndex == 0) {
            array = Arrays.copyOf(this.buffer, iM40822f);
            Intrinsics3.m34266f(array, "copyOf(...)");
        } else {
            array = toArray(new Object[iM40822f]);
        }
        return new SlidingWindow<>(array, size());
    }

    @Override // p334f7.AbstractList, java.util.List
    public T get(int index) {
        AbstractList.INSTANCE.m28339b(index, size());
        return (T) this.buffer[(this.startIndex + index) % this.capacity];
    }

    /* JADX INFO: renamed from: h */
    public final boolean m28303h() {
        return size() == this.capacity;
    }

    @Override // p334f7.AbstractList, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<T> iterator() {
        return new a(this);
    }

    /* JADX INFO: renamed from: j */
    public final void m28304j(int n10) {
        if (n10 < 0) {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + n10).toString());
        }
        if (n10 > size()) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + n10 + ", size = " + size()).toString());
        }
        if (n10 > 0) {
            int i10 = this.startIndex;
            int i11 = (i10 + n10) % this.capacity;
            if (i10 > i11) {
                _ArraysJvm.m28438n(this.buffer, null, i10, this.capacity);
                _ArraysJvm.m28438n(this.buffer, null, 0, i11);
            } else {
                _ArraysJvm.m28438n(this.buffer, null, i10, i11);
            }
            this.startIndex = i11;
            this.size = size() - n10;
        }
    }

    @Override // p334f7.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] array) {
        Intrinsics3.m34267g(array, "array");
        int length = array.length;
        Object[] objArr = array;
        if (length < size()) {
            Object[] objArr2 = (T[]) Arrays.copyOf(array, size());
            Intrinsics3.m34266f(objArr2, "copyOf(...)");
            objArr = objArr2;
        }
        int size = size();
        int i10 = 0;
        int i11 = 0;
        for (int i12 = this.startIndex; i11 < size && i12 < this.capacity; i12++) {
            objArr[i11] = this.buffer[i12];
            i11++;
        }
        while (i11 < size) {
            objArr[i11] = this.buffer[i10];
            i11++;
            i10++;
        }
        return (T[]) CollectionsJVM.m28618g(size, objArr);
    }

    public SlidingWindow(int i10) {
        this(new Object[i10], 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p334f7.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
