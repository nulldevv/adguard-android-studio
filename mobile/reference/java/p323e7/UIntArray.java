package p323e7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p334f7._Arrays;
import p499u7.KMarkers;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.CollectionToArray;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: e7.x, reason: use source file name */
/* JADX INFO: compiled from: UIntArray.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\t\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\u00020\u00198\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0014\u0088\u0001\u001e\u0092\u0001\u00020\u0019¨\u0006\""}, m34209d2 = {"Le7/x;", "", "Le7/w;", "", "k", "([I)Ljava/util/Iterator;", "element", "", "b", "([II)Z", "elements", "c", "([ILjava/util/Collection;)Z", "j", "([I)Z", "", "l", "([I)Ljava/lang/String;", "", "h", "([I)I", "", "other", DateTokenConverter.CONVERTER_KEY, "([ILjava/lang/Object;)Z", "", "e", "[I", "getStorage$annotations", "()V", "storage", "g", "size", "a", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UIntArray implements Collection<UInt>, KMarkers {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int[] storage;

    /* JADX INFO: renamed from: e7.x$a */
    /* JADX INFO: compiled from: UIntArray.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0012"}, m34209d2 = {"Le7/x$a;", "", "Le7/w;", "", "array", "<init>", "([I)V", "", "hasNext", "()Z", "a", "()I", "e", "[I", "", IntegerTokenConverter.CONVERTER_KEY, "I", "index", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements Iterator<UInt>, KMarkers {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final int[] array;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int index;

        public a(int[] array) {
            Intrinsics3.m34267g(array, "array");
            this.array = array;
        }

        /* JADX INFO: renamed from: a */
        public int m27716a() {
            int i10 = this.index;
            int[] iArr = this.array;
            if (i10 >= iArr.length) {
                throw new NoSuchElementException(String.valueOf(this.index));
            }
            this.index = i10 + 1;
            return UInt.m27700d(iArr[i10]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.array.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ UInt next() {
            return UInt.m27699c(m27716a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m27705b(int[] iArr, int i10) {
        return _Arrays.m28454B(iArr, i10);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m27706c(int[] iArr, Collection<UInt> elements) {
        Intrinsics3.m34267g(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        for (Object obj : elements) {
            if (!(obj instanceof UInt) || !_Arrays.m28454B(iArr, ((UInt) obj).getData())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m27707d(int[] iArr, Object obj) {
        return (obj instanceof UIntArray) && Intrinsics3.m34262b(iArr, ((UIntArray) obj).getStorage());
    }

    /* JADX INFO: renamed from: g */
    public static int m27708g(int[] iArr) {
        return iArr.length;
    }

    /* JADX INFO: renamed from: h */
    public static int m27709h(int[] iArr) {
        return Arrays.hashCode(iArr);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m27710j(int[] iArr) {
        return iArr.length == 0;
    }

    /* JADX INFO: renamed from: k */
    public static Iterator<UInt> m27711k(int[] iArr) {
        return new a(iArr);
    }

    /* JADX INFO: renamed from: l */
    public static String m27712l(int[] iArr) {
        return "UIntArray(storage=" + Arrays.toString(iArr) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    /* JADX INFO: renamed from: a */
    public boolean m27713a(int i10) {
        return m27705b(this.storage, i10);
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(UInt uInt) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends UInt> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof UInt) {
            return m27713a(((UInt) obj).getData());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> elements) {
        Intrinsics3.m34267g(elements, "elements");
        return m27706c(this.storage, elements);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m27708g(this.storage);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m27707d(this.storage, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m27709h(this.storage);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m27710j(this.storage);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<UInt> iterator() {
        return m27711k(this.storage);
    }

    /* JADX INFO: renamed from: m, reason: from getter */
    public final /* synthetic */ int[] getStorage() {
        return this.storage;
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection<? extends Object> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return CollectionToArray.m34256a(this);
    }

    public String toString() {
        return m27712l(this.storage);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        Intrinsics3.m34267g(array, "array");
        return (T[]) CollectionToArray.m34257b(this, array);
    }
}
