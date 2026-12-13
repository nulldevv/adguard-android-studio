package p376m6;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p025C6.KMarkers;
import p386n6._Arrays;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.CollectionToArray;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: m6.v, reason: use source file name */
/* JADX INFO: compiled from: UByteArray.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\t\b\u0087@\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\u00020\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001e\u001a\u00020\u00198\u0000X\u0081\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u0012\u0004\b\u001c\u0010\u001dR\u0014\u0010 \u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0014\u0088\u0001\u001e\u0092\u0001\u00020\u0019¨\u0006\""}, m19802d2 = {"Lm6/v;", "", "Lm6/u;", "", "k", "([B)Ljava/util/Iterator;", "element", "", "b", "([BB)Z", "elements", "c", "([BLjava/util/Collection;)Z", "j", "([B)Z", "", "l", "([B)Ljava/lang/String;", "", "h", "([B)I", "", "other", DateTokenConverter.CONVERTER_KEY, "([BLjava/lang/Object;)Z", "", "e", "[B", "getStorage$annotations", "()V", "storage", "g", "size", "a", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class UByteArray implements Collection<UByte>, KMarkers {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final byte[] storage;

    /* JADX INFO: renamed from: m6.v$a */
    /* JADX INFO: compiled from: UByteArray.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\n\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u0011\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010\u0082\u0002\u0004\n\u0002\b!¨\u0006\u0012"}, m19802d2 = {"Lm6/v$a;", "", "Lm6/u;", "", "array", "<init>", "([B)V", "", "hasNext", "()Z", "a", "()B", "e", "[B", "", IntegerTokenConverter.CONVERTER_KEY, "I", "index", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a implements Iterator<UByte>, KMarkers {

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final byte[] array;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public int index;

        public a(byte[] array) {
            Intrinsics.m19859f(array, "array");
            this.array = array;
        }

        /* JADX INFO: renamed from: a */
        public byte m21642a() {
            int i9 = this.index;
            byte[] bArr = this.array;
            if (i9 >= bArr.length) {
                throw new NoSuchElementException(String.valueOf(this.index));
            }
            this.index = i9 + 1;
            return UByte.m21626e(bArr[i9]);
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.array.length;
        }

        @Override // java.util.Iterator
        public /* bridge */ /* synthetic */ UByte next() {
            return UByte.m21625d(m21642a());
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m21631b(byte[] bArr, byte b9) {
        return _Arrays.m22221z(bArr, b9);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m21632c(byte[] bArr, Collection<UByte> elements) {
        Intrinsics.m19859f(elements, "elements");
        if (elements.isEmpty()) {
            return true;
        }
        for (Object obj : elements) {
            if (!(obj instanceof UByte) || !_Arrays.m22221z(bArr, ((UByte) obj).getData())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m21633d(byte[] bArr, Object obj) {
        return (obj instanceof UByteArray) && Intrinsics.m19854a(bArr, ((UByteArray) obj).getStorage());
    }

    /* JADX INFO: renamed from: g */
    public static int m21634g(byte[] bArr) {
        return bArr.length;
    }

    /* JADX INFO: renamed from: h */
    public static int m21635h(byte[] bArr) {
        return Arrays.hashCode(bArr);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m21636j(byte[] bArr) {
        return bArr.length == 0;
    }

    /* JADX INFO: renamed from: k */
    public static Iterator<UByte> m21637k(byte[] bArr) {
        return new a(bArr);
    }

    /* JADX INFO: renamed from: l */
    public static String m21638l(byte[] bArr) {
        return "UByteArray(storage=" + Arrays.toString(bArr) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    /* JADX INFO: renamed from: a */
    public boolean m21639a(byte b9) {
        return m21631b(this.storage, b9);
    }

    @Override // java.util.Collection
    public /* bridge */ /* synthetic */ boolean add(UByte uByte) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public boolean addAll(Collection<? extends UByte> collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof UByte) {
            return m21639a(((UByte) obj).getData());
        }
        return false;
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection<? extends Object> elements) {
        Intrinsics.m19859f(elements, "elements");
        return m21632c(this.storage, elements);
    }

    @Override // java.util.Collection
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public int size() {
        return m21634g(this.storage);
    }

    @Override // java.util.Collection
    public boolean equals(Object obj) {
        return m21633d(this.storage, obj);
    }

    @Override // java.util.Collection
    public int hashCode() {
        return m21635h(this.storage);
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return m21636j(this.storage);
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator<UByte> iterator() {
        return m21637k(this.storage);
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final /* synthetic */ byte[] getStorage() {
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
        return CollectionToArray.m19849a(this);
    }

    public String toString() {
        return m21638l(this.storage);
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] array) {
        Intrinsics.m19859f(array, "array");
        return (T[]) CollectionToArray.m19850b(this, array);
    }
}
