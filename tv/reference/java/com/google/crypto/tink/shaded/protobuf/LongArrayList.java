package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.I, reason: use source file name */
/* JADX INFO: compiled from: LongArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
public final class LongArrayList extends AbstractProtobufList<Long> implements Internal2.h, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: k */
    public static final LongArrayList f11756k;

    /* JADX INFO: renamed from: i */
    public long[] f11757i;

    /* JADX INFO: renamed from: j */
    public int f11758j;

    static {
        LongArrayList longArrayList = new LongArrayList(new long[0], 0);
        f11756k = longArrayList;
        longArrayList.mo12989u();
    }

    public LongArrayList() {
        this(new long[10], 0);
    }

    /* JADX INFO: renamed from: g */
    private void m13029g(int i9) {
        if (i9 < 0 || i9 >= this.f11758j) {
            throw new IndexOutOfBoundsException(m13030k(i9));
        }
    }

    /* JADX INFO: renamed from: k */
    private String m13030k(int i9) {
        return "Index:" + i9 + ", Size:" + this.f11758j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        m13203a();
        Internal2.m12975a(collection);
        if (!(collection instanceof LongArrayList)) {
            return super.addAll(collection);
        }
        LongArrayList longArrayList = (LongArrayList) collection;
        int i9 = longArrayList.f11758j;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.f11758j;
        if (Integer.MAX_VALUE - i10 < i9) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i9;
        long[] jArr = this.f11757i;
        if (i11 > jArr.length) {
            this.f11757i = Arrays.copyOf(jArr, i11);
        }
        System.arraycopy(longArrayList.f11757i, 0, this.f11757i, this.f11758j, longArrayList.f11758j);
        this.f11758j = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i9, Long l9) {
        m13033d(i9, l9.longValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l9) {
        m13034e(l9.longValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m13033d(int i9, long j9) {
        int i10;
        m13203a();
        if (i9 < 0 || i9 > (i10 = this.f11758j)) {
            throw new IndexOutOfBoundsException(m13030k(i9));
        }
        long[] jArr = this.f11757i;
        if (i10 < jArr.length) {
            System.arraycopy(jArr, i9, jArr, i9 + 1, i10 - i9);
        } else {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i9);
            System.arraycopy(this.f11757i, i9, jArr2, i9 + 1, this.f11758j - i9);
            this.f11757i = jArr2;
        }
        this.f11757i[i9] = j9;
        this.f11758j++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    public void m13034e(long j9) {
        m13203a();
        int i9 = this.f11758j;
        long[] jArr = this.f11757i;
        if (i9 == jArr.length) {
            long[] jArr2 = new long[((i9 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i9);
            this.f11757i = jArr2;
        }
        long[] jArr3 = this.f11757i;
        int i10 = this.f11758j;
        this.f11758j = i10 + 1;
        jArr3[i10] = j9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongArrayList)) {
            return super.equals(obj);
        }
        LongArrayList longArrayList = (LongArrayList) obj;
        if (this.f11758j != longArrayList.f11758j) {
            return false;
        }
        long[] jArr = longArrayList.f11757i;
        for (int i9 = 0; i9 < this.f11758j; i9++) {
            if (this.f11757i[i9] != jArr[i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Long get(int i9) {
        return Long.valueOf(m13036j(i9));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM12980f = 1;
        for (int i9 = 0; i9 < this.f11758j; i9++) {
            iM12980f = (iM12980f * 31) + Internal2.m12980f(this.f11757i[i9]);
        }
        return iM12980f;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (this.f11757i[i9] == jLongValue) {
                return i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public long m13036j(int i9) {
        m13029g(i9);
        return this.f11757i[i9];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Internal2.h mo12987B(int i9) {
        if (i9 >= this.f11758j) {
            return new LongArrayList(Arrays.copyOf(this.f11757i, i9), this.f11758j);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Long remove(int i9) {
        m13203a();
        m13029g(i9);
        long[] jArr = this.f11757i;
        long j9 = jArr[i9];
        int i10 = this.f11758j;
        if (i9 < i10 - 1) {
            System.arraycopy(jArr, i9 + 1, jArr, i9, (i10 - i9) - 1);
        }
        this.f11758j--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j9);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Long set(int i9, Long l9) {
        return Long.valueOf(m13040q(i9, l9.longValue()));
    }

    /* JADX INFO: renamed from: q */
    public long m13040q(int i9, long j9) {
        m13203a();
        m13029g(i9);
        long[] jArr = this.f11757i;
        long j10 = jArr[i9];
        jArr[i9] = j9;
        return j10;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i9, int i10) {
        m13203a();
        if (i10 < i9) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f11757i;
        System.arraycopy(jArr, i10, jArr, i9, this.f11758j - i10);
        this.f11758j -= i10 - i9;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11758j;
    }

    public LongArrayList(long[] jArr, int i9) {
        this.f11757i = jArr;
        this.f11758j = i9;
    }
}
