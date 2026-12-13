package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.m, reason: use source file name */
/* JADX INFO: compiled from: DoubleArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
public final class DoubleArrayList extends AbstractProtobufList<Double> implements Internal2.b, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: k */
    public static final DoubleArrayList f11894k;

    /* JADX INFO: renamed from: i */
    public double[] f11895i;

    /* JADX INFO: renamed from: j */
    public int f11896j;

    static {
        DoubleArrayList doubleArrayList = new DoubleArrayList(new double[0], 0);
        f11894k = doubleArrayList;
        doubleArrayList.mo12989u();
    }

    public DoubleArrayList() {
        this(new double[10], 0);
    }

    /* JADX INFO: renamed from: g */
    private void m13652g(int i9) {
        if (i9 < 0 || i9 >= this.f11896j) {
            throw new IndexOutOfBoundsException(m13653k(i9));
        }
    }

    /* JADX INFO: renamed from: k */
    private String m13653k(int i9) {
        return "Index:" + i9 + ", Size:" + this.f11896j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        m13203a();
        Internal2.m12975a(collection);
        if (!(collection instanceof DoubleArrayList)) {
            return super.addAll(collection);
        }
        DoubleArrayList doubleArrayList = (DoubleArrayList) collection;
        int i9 = doubleArrayList.f11896j;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.f11896j;
        if (Integer.MAX_VALUE - i10 < i9) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i9;
        double[] dArr = this.f11895i;
        if (i11 > dArr.length) {
            this.f11895i = Arrays.copyOf(dArr, i11);
        }
        System.arraycopy(doubleArrayList.f11895i, 0, this.f11895i, this.f11896j, doubleArrayList.f11896j);
        this.f11896j = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i9, Double d9) {
        m13657e(i9, d9.doubleValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d9) {
        m13656d(d9.doubleValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public void m13656d(double d9) {
        m13203a();
        int i9 = this.f11896j;
        double[] dArr = this.f11895i;
        if (i9 == dArr.length) {
            double[] dArr2 = new double[((i9 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i9);
            this.f11895i = dArr2;
        }
        double[] dArr3 = this.f11895i;
        int i10 = this.f11896j;
        this.f11896j = i10 + 1;
        dArr3[i10] = d9;
    }

    /* JADX INFO: renamed from: e */
    public final void m13657e(int i9, double d9) {
        int i10;
        m13203a();
        if (i9 < 0 || i9 > (i10 = this.f11896j)) {
            throw new IndexOutOfBoundsException(m13653k(i9));
        }
        double[] dArr = this.f11895i;
        if (i10 < dArr.length) {
            System.arraycopy(dArr, i9, dArr, i9 + 1, i10 - i9);
        } else {
            double[] dArr2 = new double[((i10 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i9);
            System.arraycopy(this.f11895i, i9, dArr2, i9 + 1, this.f11896j - i9);
            this.f11895i = dArr2;
        }
        this.f11895i[i9] = d9;
        this.f11896j++;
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
        if (this.f11896j != doubleArrayList.f11896j) {
            return false;
        }
        double[] dArr = doubleArrayList.f11895i;
        for (int i9 = 0; i9 < this.f11896j; i9++) {
            if (Double.doubleToLongBits(this.f11895i[i9]) != Double.doubleToLongBits(dArr[i9])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Double get(int i9) {
        return Double.valueOf(m13659j(i9));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM12980f = 1;
        for (int i9 = 0; i9 < this.f11896j; i9++) {
            iM12980f = (iM12980f * 31) + Internal2.m12980f(Double.doubleToLongBits(this.f11895i[i9]));
        }
        return iM12980f;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (this.f11895i[i9] == dDoubleValue) {
                return i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public double m13659j(int i9) {
        m13652g(i9);
        return this.f11895i[i9];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Internal2.b mo12987B(int i9) {
        if (i9 >= this.f11896j) {
            return new DoubleArrayList(Arrays.copyOf(this.f11895i, i9), this.f11896j);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Double remove(int i9) {
        m13203a();
        m13652g(i9);
        double[] dArr = this.f11895i;
        double d9 = dArr[i9];
        int i10 = this.f11896j;
        if (i9 < i10 - 1) {
            System.arraycopy(dArr, i9 + 1, dArr, i9, (i10 - i9) - 1);
        }
        this.f11896j--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d9);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Double set(int i9, Double d9) {
        return Double.valueOf(m13663q(i9, d9.doubleValue()));
    }

    /* JADX INFO: renamed from: q */
    public double m13663q(int i9, double d9) {
        m13203a();
        m13652g(i9);
        double[] dArr = this.f11895i;
        double d10 = dArr[i9];
        dArr[i9] = d9;
        return d10;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i9, int i10) {
        m13203a();
        if (i10 < i9) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f11895i;
        System.arraycopy(dArr, i10, dArr, i9, this.f11896j - i10);
        this.f11896j -= i10 - i9;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11896j;
    }

    public DoubleArrayList(double[] dArr, int i9) {
        this.f11895i = dArr;
        this.f11896j = i9;
    }
}
