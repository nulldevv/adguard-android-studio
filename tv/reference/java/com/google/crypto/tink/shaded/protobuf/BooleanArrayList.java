package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.f, reason: use source file name */
/* JADX INFO: compiled from: BooleanArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
public final class BooleanArrayList extends AbstractProtobufList<Boolean> implements Internal2.a, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: k */
    public static final BooleanArrayList f11808k;

    /* JADX INFO: renamed from: i */
    public boolean[] f11809i;

    /* JADX INFO: renamed from: j */
    public int f11810j;

    static {
        BooleanArrayList booleanArrayList = new BooleanArrayList(new boolean[0], 0);
        f11808k = booleanArrayList;
        booleanArrayList.mo12989u();
    }

    public BooleanArrayList() {
        this(new boolean[10], 0);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Boolean> collection) {
        m13203a();
        Internal2.m12975a(collection);
        if (!(collection instanceof BooleanArrayList)) {
            return super.addAll(collection);
        }
        BooleanArrayList booleanArrayList = (BooleanArrayList) collection;
        int i9 = booleanArrayList.f11810j;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.f11810j;
        if (Integer.MAX_VALUE - i10 < i9) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i9;
        boolean[] zArr = this.f11809i;
        if (i11 > zArr.length) {
            this.f11809i = Arrays.copyOf(zArr, i11);
        }
        System.arraycopy(booleanArrayList.f11809i, 0, this.f11809i, this.f11810j, booleanArrayList.f11810j);
        this.f11810j = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i9, Boolean bool) {
        m13260d(i9, bool.booleanValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Boolean bool) {
        m13261e(bool.booleanValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m13260d(int i9, boolean z9) {
        int i10;
        m13203a();
        if (i9 < 0 || i9 > (i10 = this.f11810j)) {
            throw new IndexOutOfBoundsException(m13265k(i9));
        }
        boolean[] zArr = this.f11809i;
        if (i10 < zArr.length) {
            System.arraycopy(zArr, i9, zArr, i9 + 1, i10 - i9);
        } else {
            boolean[] zArr2 = new boolean[((i10 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i9);
            System.arraycopy(this.f11809i, i9, zArr2, i9 + 1, this.f11810j - i9);
            this.f11809i = zArr2;
        }
        this.f11809i[i9] = z9;
        this.f11810j++;
        ((AbstractList) this).modCount++;
    }

    /* JADX INFO: renamed from: e */
    public void m13261e(boolean z9) {
        m13203a();
        int i9 = this.f11810j;
        boolean[] zArr = this.f11809i;
        if (i9 == zArr.length) {
            boolean[] zArr2 = new boolean[((i9 * 3) / 2) + 1];
            System.arraycopy(zArr, 0, zArr2, 0, i9);
            this.f11809i = zArr2;
        }
        boolean[] zArr3 = this.f11809i;
        int i10 = this.f11810j;
        this.f11810j = i10 + 1;
        zArr3[i10] = z9;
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
        if (this.f11810j != booleanArrayList.f11810j) {
            return false;
        }
        boolean[] zArr = booleanArrayList.f11809i;
        for (int i9 = 0; i9 < this.f11810j; i9++) {
            if (this.f11809i[i9] != zArr[i9]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: g */
    public final void m13262g(int i9) {
        if (i9 < 0 || i9 >= this.f11810j) {
            throw new IndexOutOfBoundsException(m13265k(i9));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Boolean get(int i9) {
        return Boolean.valueOf(m13264j(i9));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iM12977c = 1;
        for (int i9 = 0; i9 < this.f11810j; i9++) {
            iM12977c = (iM12977c * 31) + Internal2.m12977c(this.f11809i[i9]);
        }
        return iM12977c;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (this.f11809i[i9] == zBooleanValue) {
                return i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public boolean m13264j(int i9) {
        m13262g(i9);
        return this.f11809i[i9];
    }

    /* JADX INFO: renamed from: k */
    public final String m13265k(int i9) {
        return "Index:" + i9 + ", Size:" + this.f11810j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Internal2.a mo12987B(int i9) {
        if (i9 >= this.f11810j) {
            return new BooleanArrayList(Arrays.copyOf(this.f11809i, i9), this.f11810j);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Boolean remove(int i9) {
        m13203a();
        m13262g(i9);
        boolean[] zArr = this.f11809i;
        boolean z9 = zArr[i9];
        int i10 = this.f11810j;
        if (i9 < i10 - 1) {
            System.arraycopy(zArr, i9 + 1, zArr, i9, (i10 - i9) - 1);
        }
        this.f11810j--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z9);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Boolean set(int i9, Boolean bool) {
        return Boolean.valueOf(m13269q(i9, bool.booleanValue()));
    }

    /* JADX INFO: renamed from: q */
    public boolean m13269q(int i9, boolean z9) {
        m13203a();
        m13262g(i9);
        boolean[] zArr = this.f11809i;
        boolean z10 = zArr[i9];
        zArr[i9] = z9;
        return z10;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i9, int i10) {
        m13203a();
        if (i10 < i9) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f11809i;
        System.arraycopy(zArr, i10, zArr, i9, this.f11810j - i10);
        this.f11810j -= i10 - i9;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11810j;
    }

    public BooleanArrayList(boolean[] zArr, int i9) {
        this.f11809i = zArr;
        this.f11810j = i9;
    }
}
