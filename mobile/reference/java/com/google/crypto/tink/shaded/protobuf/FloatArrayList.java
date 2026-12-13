package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.w, reason: use source file name */
/* JADX INFO: compiled from: FloatArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FloatArrayList extends AbstractProtobufList<Float> implements Internal2.f, RandomAccess, PrimitiveNonBoxingCollection {

    /* JADX INFO: renamed from: k */
    public static final FloatArrayList f26346k;

    /* JADX INFO: renamed from: i */
    public float[] f26347i;

    /* JADX INFO: renamed from: j */
    public int f26348j;

    static {
        FloatArrayList floatArrayList = new FloatArrayList(new float[0], 0);
        f26346k = floatArrayList;
        floatArrayList.mo24968v();
    }

    public FloatArrayList() {
        this(new float[10], 0);
    }

    /* JADX INFO: renamed from: g */
    private void m25867g(int i10) {
        if (i10 < 0 || i10 >= this.f26348j) {
            throw new IndexOutOfBoundsException(m25868k(i10));
        }
    }

    /* JADX INFO: renamed from: k */
    private String m25868k(int i10) {
        return "Index:" + i10 + ", Size:" + this.f26348j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Float> collection) {
        m25182a();
        Internal2.m24954a(collection);
        if (!(collection instanceof FloatArrayList)) {
            return super.addAll(collection);
        }
        FloatArrayList floatArrayList = (FloatArrayList) collection;
        int i10 = floatArrayList.f26348j;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f26348j;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f26347i;
        if (i12 > fArr.length) {
            this.f26347i = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(floatArrayList.f26347i, 0, this.f26347i, this.f26348j, floatArrayList.f26348j);
        this.f26348j = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, Float f10) {
        m25872e(i10, f10.floatValue());
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean add(Float f10) {
        m25871d(f10.floatValue());
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    /* JADX INFO: renamed from: d */
    public void m25871d(float f10) {
        m25182a();
        int i10 = this.f26348j;
        float[] fArr = this.f26347i;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[((i10 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f26347i = fArr2;
        }
        float[] fArr3 = this.f26347i;
        int i11 = this.f26348j;
        this.f26348j = i11 + 1;
        fArr3[i11] = f10;
    }

    /* JADX INFO: renamed from: e */
    public final void m25872e(int i10, float f10) {
        int i11;
        m25182a();
        if (i10 < 0 || i10 > (i11 = this.f26348j)) {
            throw new IndexOutOfBoundsException(m25868k(i10));
        }
        float[] fArr = this.f26347i;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[((i11 * 3) / 2) + 1];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f26347i, i10, fArr2, i10 + 1, this.f26348j - i10);
            this.f26347i = fArr2;
        }
        this.f26347i[i10] = f10;
        this.f26348j++;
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
        if (this.f26348j != floatArrayList.f26348j) {
            return false;
        }
        float[] fArr = floatArrayList.f26347i;
        for (int i10 = 0; i10 < this.f26348j; i10++) {
            if (Float.floatToIntBits(this.f26347i[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public Float get(int i10) {
        return Float.valueOf(m25874j(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iFloatToIntBits = 1;
        for (int i10 = 0; i10 < this.f26348j; i10++) {
            iFloatToIntBits = (iFloatToIntBits * 31) + Float.floatToIntBits(this.f26347i[i10]);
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
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f26347i[i10] == fFloatValue) {
                return i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: j */
    public float m25874j(int i10) {
        m25867g(i10);
        return this.f26347i[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Internal2.f mo24966D(int i10) {
        if (i10 >= this.f26348j) {
            return new FloatArrayList(Arrays.copyOf(this.f26347i, i10), this.f26348j);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public Float remove(int i10) {
        m25182a();
        m25867g(i10);
        float[] fArr = this.f26347i;
        float f10 = fArr[i10];
        int i11 = this.f26348j;
        if (i10 < i11 - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (i11 - i10) - 1);
        }
        this.f26348j--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f10);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public Float set(int i10, Float f10) {
        return Float.valueOf(m25878q(i10, f10.floatValue()));
    }

    /* JADX INFO: renamed from: q */
    public float m25878q(int i10, float f10) {
        m25182a();
        m25867g(i10);
        float[] fArr = this.f26347i;
        float f11 = fArr[i10];
        fArr[i10] = f10;
        return f11;
    }

    @Override // java.util.AbstractList
    public void removeRange(int i10, int i11) {
        m25182a();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f26347i;
        System.arraycopy(fArr, i11, fArr, i10, this.f26348j - i11);
        this.f26348j -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26348j;
    }

    public FloatArrayList(float[] fArr, int i10) {
        this.f26347i = fArr;
        this.f26348j = i10;
    }
}
