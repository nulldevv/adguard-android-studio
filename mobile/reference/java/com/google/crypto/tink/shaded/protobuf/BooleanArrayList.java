package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.f, reason: use source file name */
/* JADX INFO: compiled from: BooleanArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public final class BooleanArrayList extends AbstractProtobufList<Boolean> implements Internal2.a, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: k */
    public static final BooleanArrayList f26195k;

    /* JADX INFO: renamed from: i */
    public boolean[] f26196i;

    /* JADX INFO: renamed from: j */
    public int f26197j;

    static {
        BooleanArrayList booleanArrayList = new BooleanArrayList(new boolean[0], 0);
        f26195k = booleanArrayList;
        booleanArrayList.mo24968v();
    }

    public BooleanArrayList() {
        this(new boolean[10], 0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        m25182a();
        Internal2.m24954a(collection);
        if (!(collection instanceof BooleanArrayList)) {
            return super.addAll(collection);
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) collection;
        int i10 = booleanArrayList.f26197j;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f26197j;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f26196i;
        if (i12 > zArr.length) {
            this.f26196i = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(booleanArrayList.f26196i, 0, this.f26196i, this.f26197j, booleanArrayList.f26197j);
        this.f26197j = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Boolean bool) {
        m25239d(i10, bool.booleanValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        m25240e(bool.booleanValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m25239d(int i10, boolean z9) {
        int i11;
        m25182a();
        if (i10 < 0 || i10 > (i11 = this.f26197j)) {
            throw new IndexOutOfBoundsException(m25244k(i10));
        }
        boolean[] zArr = this.f26196i;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[((i11 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f26196i, i10, zArr2, i10 + 1, this.f26197j - i10);
            this.f26196i = zArr2;
        }
        this.f26196i[i10] = z9;
        this.f26197j++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    public void m25240e(boolean z9) {
        m25182a();
        int i10 = this.f26197j;
        boolean[] zArr = this.f26196i;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f26196i = zArr2;
        }
        boolean[] zArr3 = this.f26196i;
        int i11 = this.f26197j;
        this.f26197j = i11 + 1;
        zArr3[i11] = z9;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BooleanArrayList)) {
            return super.equals(obj);
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) obj;
        if (this.f26197j != booleanArrayList.f26197j) {
            return false;
        }
        boolean[] zArr = booleanArrayList.f26196i;
        for (int i10 = 0; i10 < this.f26197j; i10++) {
            if (this.f26196i[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m25241g(int i10) {
        if (i10 < 0 || i10 >= this.f26197j) {
            throw new IndexOutOfBoundsException(m25244k(i10));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i10) {
        return Boolean.valueOf(m25243j(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM24956c = 1;
        for (int i10 = 0; i10 < this.f26197j; i10++) {
            iM24956c = (iM24956c * 31) + Internal2.m24956c(this.f26196i[i10]);
        }
        return iM24956c;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f26196i[i10] == zBooleanValue) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public boolean m25243j(int i10) {
        m25241g(i10);
        return this.f26196i[i10];
    }

    /* JADX INFO: renamed from: k */
    public final String m25244k(int i10) {
        return "Index:" + i10 + ", Size:" + this.f26197j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Internal2.a mo24966D(int i10) {
        if (i10 >= this.f26197j) {
            return new BooleanArrayList(Arrays.copyOf(this.f26196i, i10), this.f26197j);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i10) {
        m25182a();
        m25241g(i10);
        boolean[] zArr = this.f26196i;
        boolean z9 = zArr[i10];
        int i11 = this.f26197j;
        if (i10 < i11 - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (i11 - i10) - 1);
        }
        this.f26197j--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z9);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i10, Boolean bool) {
        return Boolean.valueOf(m25248q(i10, bool.booleanValue()));
    }

    /* JADX INFO: renamed from: q */
    public boolean m25248q(int i10, boolean z9) {
        m25182a();
        m25241g(i10);
        boolean[] zArr = this.f26196i;
        boolean z10 = zArr[i10];
        zArr[i10] = z9;
        return z10;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        m25182a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f26196i;
        System.arraycopy(zArr, i11, zArr, i10, this.f26197j - i11);
        this.f26197j -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26197j;
    }

    public BooleanArrayList(boolean[] zArr, int i10) {
        this.f26196i = zArr;
        this.f26197j = i10;
    }
}
