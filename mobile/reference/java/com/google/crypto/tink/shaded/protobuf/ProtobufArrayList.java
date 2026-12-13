package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e0, reason: use source file name */
/* JADX INFO: compiled from: ProtobufArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ProtobufArrayList<E> extends AbstractProtobufList<E> implements RandomAccess {

    /* JADX INFO: renamed from: k */
    public static final ProtobufArrayList<Object> f26192k;

    /* JADX INFO: renamed from: i */
    public E[] f26193i;

    /* JADX INFO: renamed from: j */
    public int f26194j;

    static {
        ProtobufArrayList<Object> protobufArrayList = new ProtobufArrayList<>(new Object[0], 0);
        f26192k = protobufArrayList;
        protobufArrayList.mo24968v();
    }

    public ProtobufArrayList(E[] eArr, int i10) {
        this.f26193i = eArr;
        this.f26194j = i10;
    }

    /* JADX INFO: renamed from: b */
    public static <E> E[] m25232b(int i10) {
        return (E[]) new Object[i10];
    }

    /* JADX INFO: renamed from: c */
    public static <E> ProtobufArrayList<E> m25233c() {
        return (ProtobufArrayList<E>) f26192k;
    }

    /* JADX INFO: renamed from: d */
    private void m25234d(int i10) {
        if (i10 < 0 || i10 >= this.f26194j) {
            throw new IndexOutOfBoundsException(m25235e(i10));
        }
    }

    /* JADX INFO: renamed from: e */
    private String m25235e(int i10) {
        return "Index:" + i10 + ", Size:" + this.f26194j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        m25182a();
        int i10 = this.f26194j;
        E[] eArr = this.f26193i;
        if (i10 == eArr.length) {
            this.f26193i = (E[]) Arrays.copyOf(eArr, ((i10 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f26193i;
        int i11 = this.f26194j;
        this.f26194j = i11 + 1;
        eArr2[i11] = e10;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ProtobufArrayList<E> mo24966D(int i10) {
        if (i10 >= this.f26194j) {
            return new ProtobufArrayList<>(Arrays.copyOf(this.f26193i, i10), this.f26194j);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        m25234d(i10);
        return this.f26193i[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public E remove(int i10) {
        m25182a();
        m25234d(i10);
        E[] eArr = this.f26193i;
        E e10 = eArr[i10];
        int i11 = this.f26194j;
        if (i10 < i11 - 1) {
            System.arraycopy(eArr, i10 + 1, eArr, i10, (i11 - i10) - 1);
        }
        this.f26194j--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        m25182a();
        m25234d(i10);
        E[] eArr = this.f26193i;
        E e11 = eArr[i10];
        eArr[i10] = e10;
        ((AbstractList) this).modCount++;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26194j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        int i11;
        m25182a();
        if (i10 >= 0 && i10 <= (i11 = this.f26194j)) {
            E[] eArr = this.f26193i;
            if (i11 < eArr.length) {
                System.arraycopy(eArr, i10, eArr, i10 + 1, i11 - i10);
            } else {
                E[] eArr2 = (E[]) m25232b(((i11 * 3) / 2) + 1);
                System.arraycopy(this.f26193i, 0, eArr2, 0, i10);
                System.arraycopy(this.f26193i, i10, eArr2, i10 + 1, this.f26194j - i10);
                this.f26193i = eArr2;
            }
            this.f26193i[i10] = e10;
            this.f26194j++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m25235e(i10));
    }
}
