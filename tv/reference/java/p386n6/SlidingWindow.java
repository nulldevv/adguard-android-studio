package p386n6;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import p070H6._Ranges;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.U, reason: use source file name */
/* JADX INFO: compiled from: SlidingWindow.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\u00060\u0003j\u0002`\u0004B\u001f\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\n\u0010\rJ\u0018\u0010\u000f\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00020\bH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005\"\u0004\b\u0001\u0010\u00012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00010\u0005H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005H\u0014¢\u0006\u0004\b\u0018\u0010\u001aJ\u001b\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u001b\u001a\u00020\b¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00028\u0000¢\u0006\u0004\b \u0010!J\u0015\u0010#\u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020\b¢\u0006\u0004\b#\u0010\rR\u001c\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\f\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010&R\u0016\u0010(\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010&R$\u0010-\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b*\u0010&\u001a\u0004\b+\u0010,¨\u0006."}, m19802d2 = {"Ln6/U;", "T", "Ln6/c;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "", "", "buffer", "", "filledSize", "<init>", "([Ljava/lang/Object;I)V", "capacity", "(I)V", "index", "get", "(I)Ljava/lang/Object;", "", "h", "()Z", "", "iterator", "()Ljava/util/Iterator;", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "()[Ljava/lang/Object;", "maxCapacity", "g", "(I)Ln6/U;", "element", "Lm6/E;", "e", "(Ljava/lang/Object;)V", "n", "j", IntegerTokenConverter.CONVERTER_KEY, "[Ljava/lang/Object;", "I", "k", "startIndex", "<set-?>", "l", "a", "()I", "size", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SlidingWindow<T> extends AbstractList<T> implements RandomAccess {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Object[] buffer;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final int capacity;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public int startIndex;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int size;

    /* JADX INFO: renamed from: n6.U$a */
    /* JADX INFO: compiled from: SlidingWindow.kt */
    @Metadata(m19801d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0003\u0010\u0004R\u0016\u0010\b\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0007¨\u0006\u000b"}, m19802d2 = {"n6/U$a", "Ln6/b;", "Lm6/E;", "a", "()V", "", "j", "I", "count", "k", "index", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a extends AbstractIterator2<T> {

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public int count;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public int index;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ SlidingWindow<T> f18797l;

        public a(SlidingWindow<T> slidingWindow) {
            this.f18797l = slidingWindow;
            this.count = slidingWindow.size();
            this.index = slidingWindow.startIndex;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p386n6.AbstractIterator2
        /* JADX INFO: renamed from: a */
        public void mo5269a() {
            if (this.count == 0) {
                m22043b();
                return;
            }
            m22044c(this.f18797l.buffer[this.index]);
            this.index = (this.index + 1) % this.f18797l.capacity;
            this.count--;
        }
    }

    public SlidingWindow(Object[] buffer, int i9) {
        Intrinsics.m19859f(buffer, "buffer");
        this.buffer = buffer;
        if (i9 < 0) {
            throw new IllegalArgumentException(("ring buffer filled size should not be negative but it is " + i9).toString());
        }
        if (i9 <= buffer.length) {
            this.capacity = buffer.length;
            this.size = i9;
            return;
        }
        throw new IllegalArgumentException(("ring buffer filled size: " + i9 + " cannot be larger than the buffer size: " + buffer.length).toString());
    }

    @Override // p386n6.AbstractCollection
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: e */
    public final void m22009e(T element) {
        if (m22011h()) {
            throw new IllegalStateException("ring buffer is full");
        }
        this.buffer[(this.startIndex + size()) % this.capacity] = element;
        this.size = size() + 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: g */
    public final SlidingWindow<T> m22010g(int maxCapacity) {
        Object[] array;
        int i9 = this.capacity;
        int iM2281e = _Ranges.m2281e(i9 + (i9 >> 1) + 1, maxCapacity);
        if (this.startIndex == 0) {
            array = Arrays.copyOf(this.buffer, iM2281e);
            Intrinsics.m19858e(array, "copyOf(...)");
        } else {
            array = toArray(new Object[iM2281e]);
        }
        return new SlidingWindow<>(array, size());
    }

    @Override // p386n6.AbstractList, java.util.List
    public T get(int index) {
        AbstractList.INSTANCE.m22047b(index, size());
        return (T) this.buffer[(this.startIndex + index) % this.capacity];
    }

    /* JADX INFO: renamed from: h */
    public final boolean m22011h() {
        return size() == this.capacity;
    }

    @Override // p386n6.AbstractList, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<T> iterator() {
        return new a(this);
    }

    /* JADX INFO: renamed from: j */
    public final void m22012j(int n9) {
        if (n9 < 0) {
            throw new IllegalArgumentException(("n shouldn't be negative but it is " + n9).toString());
        }
        if (n9 > size()) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = " + n9 + ", size = " + size()).toString());
        }
        if (n9 > 0) {
            int i9 = this.startIndex;
            int i10 = (i9 + n9) % this.capacity;
            if (i9 > i10) {
                _ArraysJvm.m22144n(this.buffer, null, i9, this.capacity);
                _ArraysJvm.m22144n(this.buffer, null, 0, i10);
            } else {
                _ArraysJvm.m22144n(this.buffer, null, i9, i10);
            }
            this.startIndex = i10;
            this.size = size() - n9;
        }
    }

    @Override // p386n6.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] array) {
        Intrinsics.m19859f(array, "array");
        int length = array.length;
        Object[] objArr = array;
        if (length < size()) {
            Object[] objArr2 = (T[]) Arrays.copyOf(array, size());
            Intrinsics.m19858e(objArr2, "copyOf(...)");
            objArr = objArr2;
        }
        int size = size();
        int i9 = 0;
        int i10 = 0;
        for (int i11 = this.startIndex; i10 < size && i11 < this.capacity; i11++) {
            objArr[i10] = this.buffer[i11];
            i10++;
        }
        while (i10 < size) {
            objArr[i10] = this.buffer[i9];
            i10++;
            i9++;
        }
        return (T[]) CollectionsJVM.m22319g(size, objArr);
    }

    public SlidingWindow(int i9) {
        this(new Object[i9], 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p386n6.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
