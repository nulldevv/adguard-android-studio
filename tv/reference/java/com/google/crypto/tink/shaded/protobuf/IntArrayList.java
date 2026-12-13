package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.z, reason: use source file name */
/* JADX INFO: compiled from: IntArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
public final class IntArrayList extends AbstractProtobufList<Integer> implements Internal2.g, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: k */
    public static final IntArrayList f11973k;

    /* JADX INFO: renamed from: i */
    public int[] f11974i;

    /* JADX INFO: renamed from: j */
    public int f11975j;

    static {
        IntArrayList intArrayList = new IntArrayList(new int[0], 0);
        f11973k = intArrayList;
        intArrayList.mo12989u();
    }

    public IntArrayList() {
        this(new int[10], 0);
    }

    /* JADX INFO: renamed from: g */
    private void m13953g(int i9) {
        if (i9 < 0 || i9 >= this.f11975j) {
            throw new IndexOutOfBoundsException(m13954k(i9));
        }
    }

    /* JADX INFO: renamed from: k */
    private String m13954k(int i9) {
        return "Index:" + i9 + ", Size:" + this.f11975j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Integer> collection) {
        m13203a();
        Internal2.m12975a(collection);
        if (!(collection instanceof IntArrayList)) {
            return super.addAll(collection);
        }
        IntArrayList intArrayList = (IntArrayList) collection;
        int i9 = intArrayList.f11975j;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.f11975j;
        if (Integer.MAX_VALUE - i10 < i9) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i9;
        int[] iArr = this.f11974i;
        if (i11 > iArr.length) {
            this.f11974i = Arrays.copyOf(iArr, i11);
        }
        System.arraycopy(intArrayList.f11974i, 0, this.f11974i, this.f11975j, intArrayList.f11975j);
        this.f11975j = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i9, Integer num) {
        m13958e(i9, num.intValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Integer num) {
        m13957d(num.intValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public void m13957d(int i9) {
        m13203a();
        int i10 = this.f11975j;
        int[] iArr = this.f11974i;
        if (i10 == iArr.length) {
            int[] iArr2 = new int[((i10 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            this.f11974i = iArr2;
        }
        int[] iArr3 = this.f11974i;
        int i11 = this.f11975j;
        this.f11975j = i11 + 1;
        iArr3[i11] = i9;
    }

    /* JADX INFO: renamed from: e */
    public final void m13958e(int i9, int i10) {
        int i11;
        m13203a();
        if (i9 < 0 || i9 > (i11 = this.f11975j)) {
            throw new IndexOutOfBoundsException(m13954k(i9));
        }
        int[] iArr = this.f11974i;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i9, iArr, i9 + 1, i11 - i9);
        } else {
            int[] iArr2 = new int[((i11 * 3) / 2) + 1];
            System.arraycopy(iArr, 0, iArr2, 0, i9);
            System.arraycopy(this.f11974i, i9, iArr2, i9 + 1, this.f11975j - i9);
            this.f11974i = iArr2;
        }
        this.f11974i[i9] = i10;
        this.f11975j++;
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
        if (this.f11975j != intArrayList.f11975j) {
            return false;
        }
        int[] iArr = intArrayList.f11974i;
        for (int i9 = 0; i9 < this.f11975j; i9++) {
            if (this.f11974i[i9] != iArr[i9]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Integer get(int i9) {
        return Integer.valueOf(m13960j(i9));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int i9 = 1;
        for (int i10 = 0; i10 < this.f11975j; i10++) {
            i9 = (i9 * 31) + this.f11974i[i10];
        }
        return i9;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int iIntValue = ((Integer) obj).intValue();
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (this.f11974i[i9] == iIntValue) {
                return i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public int m13960j(int i9) {
        m13953g(i9);
        return this.f11974i[i9];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Internal2.g mo12987B(int i9) {
        if (i9 >= this.f11975j) {
            return new IntArrayList(Arrays.copyOf(this.f11974i, i9), this.f11975j);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Integer remove(int i9) {
        m13203a();
        m13953g(i9);
        int[] iArr = this.f11974i;
        int i10 = iArr[i9];
        int i11 = this.f11975j;
        if (i9 < i11 - 1) {
            System.arraycopy(iArr, i9 + 1, iArr, i9, (i11 - i9) - 1);
        }
        this.f11975j--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Integer set(int i9, Integer num) {
        return Integer.valueOf(m13964q(i9, num.intValue()));
    }

    /* JADX INFO: renamed from: q */
    public int m13964q(int i9, int i10) {
        m13203a();
        m13953g(i9);
        int[] iArr = this.f11974i;
        int i11 = iArr[i9];
        iArr[i9] = i10;
        return i11;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i9, int i10) {
        m13203a();
        if (i10 < i9) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f11974i;
        System.arraycopy(iArr, i10, iArr, i9, this.f11975j - i10);
        this.f11975j -= i10 - i9;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11975j;
    }

    public IntArrayList(int[] iArr, int i9) {
        this.f11974i = iArr;
        this.f11975j = i9;
    }
}
