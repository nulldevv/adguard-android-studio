package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.z, reason: use source file name */
/* JADX INFO: compiled from: IntArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public final class IntArrayList extends AbstractProtobufList<Integer> implements Internal2.g, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: k */
    public static final IntArrayList f26360k;

    /* JADX INFO: renamed from: i */
    public int[] f26361i;

    /* JADX INFO: renamed from: j */
    public int f26362j;

    static {
        IntArrayList intArrayList = new IntArrayList(new int[0], 0);
        f26360k = intArrayList;
        intArrayList.mo24968v();
    }

    public IntArrayList() {
        this(new int[10], 0);
    }

    /* JADX INFO: renamed from: g */
    private void m25932g(int i10) {
        if (i10 < 0 || i10 >= this.f26362j) {
            throw new IndexOutOfBoundsException(m25933k(i10));
        }
    }

    /* JADX INFO: renamed from: k */
    private String m25933k(int i10) {
        return "Index:" + i10 + ", Size:" + this.f26362j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        m25182a();
        Internal2.m24954a(collection);
        if (!(collection instanceof IntArrayList)) {
            return super.addAll(collection);
        }
        IntArrayList intArrayList = (IntArrayList) collection;
        int i10 = intArrayList.f26362j;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f26362j;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f26361i;
        if (i12 > iArr.length) {
            this.f26361i = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(intArrayList.f26361i, 0, this.f26361i, this.f26362j, intArrayList.f26362j);
        this.f26362j = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Integer num) {
        m25937e(i10, num.intValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        m25936d(num.intValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public void m25936d(int i10) {
        m25182a();
        int i11 = this.f26362j;
        int[] iArr = this.f26361i;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f26361i = iArr2;
        }
        int[] iArr3 = this.f26361i;
        int i12 = this.f26362j;
        this.f26362j = i12 + 1;
        iArr3[i12] = i10;
    }

    /* JADX INFO: renamed from: e */
    public final void m25937e(int i10, int i11) {
        int i12;
        m25182a();
        if (i10 < 0 || i10 > (i12 = this.f26362j)) {
            throw new IndexOutOfBoundsException(m25933k(i10));
        }
        int[] iArr = this.f26361i;
        if (i12 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i12 - i10);
        } else {
            int[] iArr2 = new int[((i12 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f26361i, i10, iArr2, i10 + 1, this.f26362j - i10);
            this.f26361i = iArr2;
        }
        this.f26361i[i10] = i11;
        this.f26362j++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntArrayList)) {
            return super.equals(obj);
        }
        IntArrayList intArrayList = (IntArrayList) obj;
        if (this.f26362j != intArrayList.f26362j) {
            return false;
        }
        int[] iArr = intArrayList.f26361i;
        for (int i10 = 0; i10 < this.f26362j; i10++) {
            if (this.f26361i[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Integer get(int i10) {
        return Integer.valueOf(m25939j(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f26362j; i11++) {
            i10 = (i10 * 31) + this.f26361i[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f26361i[i10] == iIntValue) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public int m25939j(int i10) {
        m25932g(i10);
        return this.f26361i[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Internal2.g mo24966D(int i10) {
        if (i10 >= this.f26362j) {
            return new IntArrayList(Arrays.copyOf(this.f26361i, i10), this.f26362j);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i10) {
        m25182a();
        m25932g(i10);
        int[] iArr = this.f26361i;
        int i11 = iArr[i10];
        int i12 = this.f26362j;
        if (i10 < i12 - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (i12 - i10) - 1);
        }
        this.f26362j--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Integer set(int i10, Integer num) {
        return Integer.valueOf(m25943q(i10, num.intValue()));
    }

    /* JADX INFO: renamed from: q */
    public int m25943q(int i10, int i11) {
        m25182a();
        m25932g(i10);
        int[] iArr = this.f26361i;
        int i12 = iArr[i10];
        iArr[i10] = i11;
        return i12;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        m25182a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f26361i;
        System.arraycopy(iArr, i11, iArr, i10, this.f26362j - i11);
        this.f26362j -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26362j;
    }

    public IntArrayList(int[] iArr, int i10) {
        this.f26361i = iArr;
        this.f26362j = i10;
    }
}
