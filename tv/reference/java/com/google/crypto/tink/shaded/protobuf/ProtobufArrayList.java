package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.e0, reason: use source file name */
/* JADX INFO: compiled from: ProtobufArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ProtobufArrayList<E> extends AbstractProtobufList<E> implements RandomAccess {

    /* JADX INFO: renamed from: k */
    public static final ProtobufArrayList<Object> f11805k;

    /* JADX INFO: renamed from: i */
    public E[] f11806i;

    /* JADX INFO: renamed from: j */
    public int f11807j;

    static {
        ProtobufArrayList<Object> protobufArrayList = new ProtobufArrayList<>(new Object[0], 0);
        f11805k = protobufArrayList;
        protobufArrayList.mo12989u();
    }

    public ProtobufArrayList(E[] eArr, int i9) {
        this.f11806i = eArr;
        this.f11807j = i9;
    }

    /* JADX INFO: renamed from: b */
    public static <E> E[] m13253b(int i9) {
        return (E[]) new Object[i9];
    }

    /* JADX INFO: renamed from: c */
    public static <E> ProtobufArrayList<E> m13254c() {
        return (ProtobufArrayList<E>) f11805k;
    }

    /* JADX INFO: renamed from: d */
    private void m13255d(int i9) {
        if (i9 < 0 || i9 >= this.f11807j) {
            throw new IndexOutOfBoundsException(m13256e(i9));
        }
    }

    /* JADX INFO: renamed from: e */
    private String m13256e(int i9) {
        return "Index:" + i9 + ", Size:" + this.f11807j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e9) {
        m13203a();
        int i9 = this.f11807j;
        E[] eArr = this.f11806i;
        if (i9 == eArr.length) {
            this.f11806i = (E[]) Arrays.copyOf(eArr, ((i9 * 3) / 2) + 1);
        }
        E[] eArr2 = this.f11806i;
        int i10 = this.f11807j;
        this.f11807j = i10 + 1;
        eArr2[i10] = e9;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public ProtobufArrayList<E> mo12987B(int i9) {
        if (i9 >= this.f11807j) {
            return new ProtobufArrayList<>(Arrays.copyOf(this.f11806i, i9), this.f11807j);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i9) {
        m13255d(i9);
        return this.f11806i[i9];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public E remove(int i9) {
        m13203a();
        m13255d(i9);
        E[] eArr = this.f11806i;
        E e9 = eArr[i9];
        int i10 = this.f11807j;
        if (i9 < i10 - 1) {
            System.arraycopy(eArr, i9 + 1, eArr, i9, (i10 - i9) - 1);
        }
        this.f11807j--;
        ((AbstractList) this).modCount++;
        return e9;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i9, E e9) {
        m13203a();
        m13255d(i9);
        E[] eArr = this.f11806i;
        E e10 = eArr[i9];
        eArr[i9] = e9;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11807j;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i9, E e9) {
        int i10;
        m13203a();
        if (i9 >= 0 && i9 <= (i10 = this.f11807j)) {
            E[] eArr = this.f11806i;
            if (i10 < eArr.length) {
                System.arraycopy(eArr, i9, eArr, i9 + 1, i10 - i9);
            } else {
                E[] eArr2 = (E[]) m13253b(((i10 * 3) / 2) + 1);
                System.arraycopy(this.f11806i, 0, eArr2, 0, i9);
                System.arraycopy(this.f11806i, i9, eArr2, i9 + 1, this.f11807j - i9);
                this.f11806i = eArr2;
            }
            this.f11806i[i9] = e9;
            this.f11807j++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(m13256e(i9));
    }
}
