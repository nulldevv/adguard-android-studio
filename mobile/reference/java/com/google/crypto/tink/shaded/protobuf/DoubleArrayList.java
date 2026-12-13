package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m, reason: use source file name */
/* JADX INFO: compiled from: DoubleArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public final class DoubleArrayList extends AbstractProtobufList<Double> implements Internal2.b, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: k */
    public static final DoubleArrayList f26281k;

    /* JADX INFO: renamed from: i */
    public double[] f26282i;

    /* JADX INFO: renamed from: j */
    public int f26283j;

    static {
        DoubleArrayList doubleArrayList = new DoubleArrayList(new double[0], 0);
        f26281k = doubleArrayList;
        doubleArrayList.mo24968v();
    }

    public DoubleArrayList() {
        this(new double[10], 0);
    }

    /* JADX INFO: renamed from: g */
    private void m25631g(int i10) {
        if (i10 < 0 || i10 >= this.f26283j) {
            throw new IndexOutOfBoundsException(m25632k(i10));
        }
    }

    /* JADX INFO: renamed from: k */
    private String m25632k(int i10) {
        return "Index:" + i10 + ", Size:" + this.f26283j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        m25182a();
        Internal2.m24954a(collection);
        if (!(collection instanceof DoubleArrayList)) {
            return super.addAll(collection);
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) collection;
        int i10 = doubleArrayList.f26283j;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f26283j;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f26282i;
        if (i12 > dArr.length) {
            this.f26282i = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(doubleArrayList.f26282i, 0, this.f26282i, this.f26283j, doubleArrayList.f26283j);
        this.f26283j = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Double d10) {
        m25636e(i10, d10.doubleValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d10) {
        m25635d(d10.doubleValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public void m25635d(double d10) {
        m25182a();
        int i10 = this.f26283j;
        double[] dArr = this.f26282i;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f26282i = dArr2;
        }
        double[] dArr3 = this.f26282i;
        int i11 = this.f26283j;
        this.f26283j = i11 + 1;
        dArr3[i11] = d10;
    }

    /* JADX INFO: renamed from: e */
    public final void m25636e(int i10, double d10) {
        int i11;
        m25182a();
        if (i10 < 0 || i10 > (i11 = this.f26283j)) {
            throw new IndexOutOfBoundsException(m25632k(i10));
        }
        double[] dArr = this.f26282i;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[((i11 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f26282i, i10, dArr2, i10 + 1, this.f26283j - i10);
            this.f26282i = dArr2;
        }
        this.f26282i[i10] = d10;
        this.f26283j++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DoubleArrayList)) {
            return super.equals(obj);
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) obj;
        if (this.f26283j != doubleArrayList.f26283j) {
            return false;
        }
        double[] dArr = doubleArrayList.f26282i;
        for (int i10 = 0; i10 < this.f26283j; i10++) {
            if (Double.doubleToLongBits(this.f26282i[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Double get(int i10) {
        return Double.valueOf(m25638j(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM24959f = 1;
        for (int i10 = 0; i10 < this.f26283j; i10++) {
            iM24959f = (iM24959f * 31) + Internal2.m24959f(Double.doubleToLongBits(this.f26282i[i10]));
        }
        return iM24959f;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f26282i[i10] == dDoubleValue) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public double m25638j(int i10) {
        m25631g(i10);
        return this.f26282i[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Internal2.b mo24966D(int i10) {
        if (i10 >= this.f26283j) {
            return new DoubleArrayList(Arrays.copyOf(this.f26282i, i10), this.f26283j);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Double remove(int i10) {
        m25182a();
        m25631g(i10);
        double[] dArr = this.f26282i;
        double d10 = dArr[i10];
        int i11 = this.f26283j;
        if (i10 < i11 - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (i11 - i10) - 1);
        }
        this.f26283j--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Double set(int i10, Double d10) {
        return Double.valueOf(m25642q(i10, d10.doubleValue()));
    }

    /* JADX INFO: renamed from: q */
    public double m25642q(int i10, double d10) {
        m25182a();
        m25631g(i10);
        double[] dArr = this.f26282i;
        double d11 = dArr[i10];
        dArr[i10] = d10;
        return d11;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        m25182a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f26282i;
        System.arraycopy(dArr, i11, dArr, i10, this.f26283j - i11);
        this.f26283j -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26283j;
    }

    public DoubleArrayList(double[] dArr, int i10) {
        this.f26282i = dArr;
        this.f26283j = i10;
    }
}
