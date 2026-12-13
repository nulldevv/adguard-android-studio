package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.I, reason: use source file name */
/* JADX INFO: compiled from: LongArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public final class LongArrayList extends AbstractProtobufList<Long> implements Internal2.h, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: k */
    public static final LongArrayList f26143k;

    /* JADX INFO: renamed from: i */
    public long[] f26144i;

    /* JADX INFO: renamed from: j */
    public int f26145j;

    static {
        LongArrayList longArrayList = new LongArrayList(new long[0], 0);
        f26143k = longArrayList;
        longArrayList.mo24968v();
    }

    public LongArrayList() {
        this(new long[10], 0);
    }

    /* JADX INFO: renamed from: g */
    private void m25008g(int i10) {
        if (i10 < 0 || i10 >= this.f26145j) {
            throw new IndexOutOfBoundsException(m25009k(i10));
        }
    }

    /* JADX INFO: renamed from: k */
    private String m25009k(int i10) {
        return "Index:" + i10 + ", Size:" + this.f26145j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Long> collection) {
        m25182a();
        Internal2.m24954a(collection);
        if (!(collection instanceof LongArrayList)) {
            return super.addAll(collection);
        }
        LongArrayList longArrayList = (LongArrayList) collection;
        int i10 = longArrayList.f26145j;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f26145j;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f26144i;
        if (i12 > jArr.length) {
            this.f26144i = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(longArrayList.f26144i, 0, this.f26144i, this.f26145j, longArrayList.f26145j);
        this.f26145j = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Long l10) {
        m25012d(i10, l10.longValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Long l10) {
        m25013e(l10.longValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m25012d(int i10, long j10) {
        int i11;
        m25182a();
        if (i10 < 0 || i10 > (i11 = this.f26145j)) {
            throw new IndexOutOfBoundsException(m25009k(i10));
        }
        long[] jArr = this.f26144i;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[((i11 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f26144i, i10, jArr2, i10 + 1, this.f26145j - i10);
            this.f26144i = jArr2;
        }
        this.f26144i[i10] = j10;
        this.f26145j++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    public void m25013e(long j10) {
        m25182a();
        int i10 = this.f26145j;
        long[] jArr = this.f26144i;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[((i10 * 3) / 2) + 1];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f26144i = jArr2;
        }
        long[] jArr3 = this.f26144i;
        int i11 = this.f26145j;
        this.f26145j = i11 + 1;
        jArr3[i11] = j10;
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
        if (this.f26145j != longArrayList.f26145j) {
            return false;
        }
        long[] jArr = longArrayList.f26144i;
        for (int i10 = 0; i10 < this.f26145j; i10++) {
            if (this.f26144i[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Long get(int i10) {
        return Long.valueOf(m25015j(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM24959f = 1;
        for (int i10 = 0; i10 < this.f26145j; i10++) {
            iM24959f = (iM24959f * 31) + Internal2.m24959f(this.f26144i[i10]);
        }
        return iM24959f;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long jLongValue = ((Long) obj).longValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f26144i[i10] == jLongValue) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public long m25015j(int i10) {
        m25008g(i10);
        return this.f26144i[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Internal2.h mo24966D(int i10) {
        if (i10 >= this.f26145j) {
            return new LongArrayList(Arrays.copyOf(this.f26144i, i10), this.f26145j);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Long remove(int i10) {
        m25182a();
        m25008g(i10);
        long[] jArr = this.f26144i;
        long j10 = jArr[i10];
        int i11 = this.f26145j;
        if (i10 < i11 - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (i11 - i10) - 1);
        }
        this.f26145j--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Long set(int i10, Long l10) {
        return Long.valueOf(m25019q(i10, l10.longValue()));
    }

    /* JADX INFO: renamed from: q */
    public long m25019q(int i10, long j10) {
        m25182a();
        m25008g(i10);
        long[] jArr = this.f26144i;
        long j11 = jArr[i10];
        jArr[i10] = j10;
        return j11;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        m25182a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f26144i;
        System.arraycopy(jArr, i11, jArr, i10, this.f26145j - i11);
        this.f26145j -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26145j;
    }

    public LongArrayList(long[] jArr, int i10) {
        this.f26144i = jArr;
        this.f26145j = i10;
    }
}
