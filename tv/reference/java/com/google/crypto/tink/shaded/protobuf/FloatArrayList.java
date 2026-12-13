package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w, reason: use source file name */
/* JADX INFO: compiled from: FloatArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
public final class FloatArrayList extends AbstractProtobufList<Float> implements Internal2.f, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: k */
    public static final FloatArrayList f11959k;

    /* JADX INFO: renamed from: i */
    public float[] f11960i;

    /* JADX INFO: renamed from: j */
    public int f11961j;

    static {
        FloatArrayList floatArrayList = new FloatArrayList(new float[0], 0);
        f11959k = floatArrayList;
        floatArrayList.mo12989u();
    }

    public FloatArrayList() {
        this(new float[10], 0);
    }

    /* JADX INFO: renamed from: g */
    private void m13888g(int i9) {
        if (i9 < 0 || i9 >= this.f11961j) {
            throw new IndexOutOfBoundsException(m13889k(i9));
        }
    }

    /* JADX INFO: renamed from: k */
    private String m13889k(int i9) {
        return "Index:" + i9 + ", Size:" + this.f11961j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        m13203a();
        Internal2.m12975a(collection);
        if (!(collection instanceof FloatArrayList)) {
            return super.addAll(collection);
        }
        FloatArrayList floatArrayList = (FloatArrayList) collection;
        int i9 = floatArrayList.f11961j;
        if (i9 == 0) {
            return false;
        }
        int i10 = this.f11961j;
        if (Integer.MAX_VALUE - i10 < i9) {
            throw new OutOfMemoryError();
        }
        int i11 = i10 + i9;
        float[] fArr = this.f11960i;
        if (i11 > fArr.length) {
            this.f11960i = Arrays.copyOf(fArr, i11);
        }
        System.arraycopy(floatArrayList.f11960i, 0, this.f11960i, this.f11961j, floatArrayList.f11961j);
        this.f11961j = i11;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i9, Float f9) {
        m13893e(i9, f9.floatValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f9) {
        m13892d(f9.floatValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public void m13892d(float f9) {
        m13203a();
        int i9 = this.f11961j;
        float[] fArr = this.f11960i;
        if (i9 == fArr.length) {
            float[] fArr2 = new float[((i9 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i9);
            this.f11960i = fArr2;
        }
        float[] fArr3 = this.f11960i;
        int i10 = this.f11961j;
        this.f11961j = i10 + 1;
        fArr3[i10] = f9;
    }

    /* JADX INFO: renamed from: e */
    public final void m13893e(int i9, float f9) {
        int i10;
        m13203a();
        if (i9 < 0 || i9 > (i10 = this.f11961j)) {
            throw new IndexOutOfBoundsException(m13889k(i9));
        }
        float[] fArr = this.f11960i;
        if (i10 < fArr.length) {
            System.arraycopy(fArr, i9, fArr, i9 + 1, i10 - i9);
        } else {
            float[] fArr2 = new float[((i10 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i9);
            System.arraycopy(this.f11960i, i9, fArr2, i9 + 1, this.f11961j - i9);
            this.f11960i = fArr2;
        }
        this.f11960i[i9] = f9;
        this.f11961j++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FloatArrayList)) {
            return super.equals(obj);
        }
        FloatArrayList floatArrayList = (FloatArrayList) obj;
        if (this.f11961j != floatArrayList.f11961j) {
            return false;
        }
        float[] fArr = floatArrayList.f11960i;
        for (int i9 = 0; i9 < this.f11961j; i9++) {
            if (Float.floatToIntBits(this.f11960i[i9]) != Float.floatToIntBits(fArr[i9])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Float get(int i9) {
        return Float.valueOf(m13895j(i9));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i9 = 0; i9 < this.f11961j; i9++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f11960i[i9]);
        }
        return iFloatToIntBits;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float fFloatValue = ((Float) obj).floatValue();
        int size = size();
        for (int i9 = 0; i9 < size; i9++) {
            if (this.f11960i[i9] == fFloatValue) {
                return i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public float m13895j(int i9) {
        m13888g(i9);
        return this.f11960i[i9];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Internal2.f mo12987B(int i9) {
        if (i9 >= this.f11961j) {
            return new FloatArrayList(Arrays.copyOf(this.f11960i, i9), this.f11961j);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public Float remove(int i9) {
        m13203a();
        m13888g(i9);
        float[] fArr = this.f11960i;
        float f9 = fArr[i9];
        int i10 = this.f11961j;
        if (i9 < i10 - 1) {
            System.arraycopy(fArr, i9 + 1, fArr, i9, (i10 - i9) - 1);
        }
        this.f11961j--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f9);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public Float set(int i9, Float f9) {
        return Float.valueOf(m13899q(i9, f9.floatValue()));
    }

    /* JADX INFO: renamed from: q */
    public float m13899q(int i9, float f9) {
        m13203a();
        m13888g(i9);
        float[] fArr = this.f11960i;
        float f10 = fArr[i9];
        fArr[i9] = f9;
        return f10;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i9, int i10) {
        m13203a();
        if (i10 < i9) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f11960i;
        System.arraycopy(fArr, i10, fArr, i9, this.f11961j - i10);
        this.f11961j -= i10 - i9;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11961j;
    }

    public FloatArrayList(float[] fArr, int i9) {
        this.f11960i = fArr;
        this.f11961j = i9;
    }
}
