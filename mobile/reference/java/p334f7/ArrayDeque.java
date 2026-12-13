package p334f7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f7.h, reason: use source file name */
/* JADX INFO: compiled from: ArrayDeque.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0007\u0018\u0000 \u0011*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001GB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ%\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00028\u0000¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001f\u0010\u001cJ\u0015\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00028\u0000¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\t2\u0006\u0010 \u001a\u00028\u0000¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00028\u0000¢\u0006\u0004\b$\u0010\u001cJ\u000f\u0010%\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b%\u0010\u001cJ\r\u0010&\u001a\u00028\u0000¢\u0006\u0004\b&\u0010\u001cJ\u0017\u0010'\u001a\u00020\u00182\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010'\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b'\u0010)J\u001d\u0010*\u001a\u00020\u00182\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b*\u0010+J%\u0010*\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b*\u0010,J\u0018\u0010-\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b-\u0010.J \u0010/\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010 \u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b/\u00100J\u0018\u00101\u001a\u00020\u00182\u0006\u0010 \u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b1\u0010(J\u0017\u00102\u001a\u00020\u00032\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00032\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b4\u00103J\u0017\u00105\u001a\u00020\u00182\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b5\u0010(J\u0017\u00106\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b6\u0010.J\u001d\u00107\u001a\u00020\u00182\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b7\u0010+J\u001d\u00108\u001a\u00020\u00182\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b8\u0010+J\u000f\u00109\u001a\u00020\tH\u0016¢\u0006\u0004\b9\u0010\u0007J)\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00010;\"\u0004\b\u0001\u0010:2\f\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00010;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0;H\u0016¢\u0006\u0004\b=\u0010@R\u0016\u0010B\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010AR\u001e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR$\u0010I\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\u001d\u0010A\u001a\u0004\bG\u0010H¨\u0006J"}, m34209d2 = {"Lf7/h;", "E", "Lf7/e;", "", "initialCapacity", "<init>", "(I)V", "()V", "minCapacity", "Le7/E;", "g", "newCapacity", DateTokenConverter.CONVERTER_KEY, "index", "q", "(I)I", "o", "k", "e", "internalIndex", "", "elements", "c", "(ILjava/util/Collection;)V", "", "isEmpty", "()Z", "h", "()Ljava/lang/Object;", "j", "l", "m", "element", "addFirst", "(Ljava/lang/Object;)V", "addLast", "removeFirst", "r", "removeLast", "add", "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "contains", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "remove", "b", "removeAll", "retainAll", "clear", "T", "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "I", "head", IntegerTokenConverter.CONVERTER_KEY, "[Ljava/lang/Object;", "elementData", "<set-?>", "a", "()I", "size", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ArrayDeque<E> extends AbstractMutableList<E> {

    /* JADX INFO: renamed from: l */
    public static final Object[] f31932l = new Object[0];

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int head;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Object[] elementData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int size;

    public ArrayDeque(int i10) {
        Object[] objArr;
        if (i10 == 0) {
            objArr = f31932l;
        } else {
            if (i10 <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i10);
            }
            objArr = new Object[i10];
        }
        this.elementData = objArr;
    }

    @Override // p334f7.AbstractMutableList
    /* JADX INFO: renamed from: a, reason: from getter */
    public int getSize() {
        return this.size;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E element) {
        addLast(element);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends E> elements) {
        Intrinsics3.m34267g(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        m28353g(size() + elements.size());
        m28350c(m28360q(this.head + size()), elements);
        return true;
    }

    public final void addFirst(E element) {
        m28353g(size() + 1);
        int iM28352e = m28352e(this.head);
        this.head = iM28352e;
        this.elementData[iM28352e] = element;
        this.size = size() + 1;
    }

    public final void addLast(E element) {
        m28353g(size() + 1);
        this.elementData[m28360q(this.head + size())] = element;
        this.size = size() + 1;
    }

    @Override // p334f7.AbstractMutableList
    /* JADX INFO: renamed from: b */
    public E mo2975b(int index) {
        AbstractList.INSTANCE.m28339b(index, size());
        if (index == Collections4.m28626o(this)) {
            return removeLast();
        }
        if (index == 0) {
            return removeFirst();
        }
        int iM28360q = m28360q(this.head + index);
        E e10 = (E) this.elementData[iM28360q];
        if (index < (size() >> 1)) {
            int i10 = this.head;
            if (iM28360q >= i10) {
                Object[] objArr = this.elementData;
                _ArraysJvm.m28432h(objArr, objArr, i10 + 1, i10, iM28360q);
            } else {
                Object[] objArr2 = this.elementData;
                _ArraysJvm.m28432h(objArr2, objArr2, 1, 0, iM28360q);
                Object[] objArr3 = this.elementData;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i11 = this.head;
                _ArraysJvm.m28432h(objArr3, objArr3, i11 + 1, i11, objArr3.length - 1);
            }
            Object[] objArr4 = this.elementData;
            int i12 = this.head;
            objArr4[i12] = null;
            this.head = m28356k(i12);
        } else {
            int iM28360q2 = m28360q(this.head + Collections4.m28626o(this));
            if (iM28360q <= iM28360q2) {
                Object[] objArr5 = this.elementData;
                _ArraysJvm.m28432h(objArr5, objArr5, iM28360q, iM28360q + 1, iM28360q2 + 1);
            } else {
                Object[] objArr6 = this.elementData;
                _ArraysJvm.m28432h(objArr6, objArr6, iM28360q, iM28360q + 1, objArr6.length);
                Object[] objArr7 = this.elementData;
                objArr7[objArr7.length - 1] = objArr7[0];
                _ArraysJvm.m28432h(objArr7, objArr7, 0, 1, iM28360q2 + 1);
            }
            this.elementData[iM28360q2] = null;
        }
        this.size = size() - 1;
        return e10;
    }

    /* JADX INFO: renamed from: c */
    public final void m28350c(int internalIndex, Collection<? extends E> elements) {
        Iterator<? extends E> it = elements.iterator();
        int length = this.elementData.length;
        while (internalIndex < length && it.hasNext()) {
            this.elementData[internalIndex] = it.next();
            internalIndex++;
        }
        int i10 = this.head;
        for (int i11 = 0; i11 < i10 && it.hasNext(); i11++) {
            this.elementData[i11] = it.next();
        }
        this.size = size() + elements.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int iM28360q = m28360q(this.head + size());
        int i10 = this.head;
        if (i10 < iM28360q) {
            _ArraysJvm.m28438n(this.elementData, null, i10, iM28360q);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            _ArraysJvm.m28438n(objArr, null, this.head, objArr.length);
            _ArraysJvm.m28438n(this.elementData, null, 0, iM28360q);
        }
        this.head = 0;
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m28351d(int newCapacity) {
        Object[] objArr = new Object[newCapacity];
        Object[] objArr2 = this.elementData;
        _ArraysJvm.m28432h(objArr2, objArr, 0, this.head, objArr2.length);
        Object[] objArr3 = this.elementData;
        int length = objArr3.length;
        int i10 = this.head;
        _ArraysJvm.m28432h(objArr3, objArr, length - i10, 0, i10);
        this.head = 0;
        this.elementData = objArr;
    }

    /* JADX INFO: renamed from: e */
    public final int m28352e(int index) {
        return index == 0 ? _Arrays.m28476M(this.elementData) : index - 1;
    }

    /* JADX INFO: renamed from: g */
    public final void m28353g(int minCapacity) {
        if (minCapacity < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.elementData;
        if (minCapacity <= objArr.length) {
            return;
        }
        if (objArr == f31932l) {
            this.elementData = new Object[_Ranges.m40819c(minCapacity, 10)];
        } else {
            m28351d(AbstractList.INSTANCE.m28342e(objArr.length, minCapacity));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        AbstractList.INSTANCE.m28339b(index, size());
        return (E) this.elementData[m28360q(this.head + index)];
    }

    /* JADX INFO: renamed from: h */
    public final E m28354h() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[this.head];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        int i10;
        int iM28360q = m28360q(this.head + size());
        int length = this.head;
        if (length < iM28360q) {
            while (length < iM28360q) {
                if (Intrinsics3.m34262b(element, this.elementData[length])) {
                    i10 = this.head;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM28360q) {
            return -1;
        }
        int length2 = this.elementData.length;
        while (length < length2) {
            if (Intrinsics3.m34262b(element, this.elementData[length])) {
                i10 = this.head;
            } else {
                length++;
            }
        }
        for (int i11 = 0; i11 < iM28360q; i11++) {
            if (Intrinsics3.m34262b(element, this.elementData[i11])) {
                length = i11 + this.elementData.length;
                i10 = this.head;
            }
        }
        return -1;
        return length - i10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final E m28355j() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[this.head];
    }

    /* JADX INFO: renamed from: k */
    public final int m28356k(int index) {
        if (index == _Arrays.m28476M(this.elementData)) {
            return 0;
        }
        return index + 1;
    }

    /* JADX INFO: renamed from: l */
    public final E m28357l() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[m28360q(this.head + Collections4.m28626o(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object element) {
        int iM28476M;
        int i10;
        int iM28360q = m28360q(this.head + size());
        int i11 = this.head;
        if (i11 < iM28360q) {
            iM28476M = iM28360q - 1;
            if (i11 <= iM28476M) {
                while (!Intrinsics3.m34262b(element, this.elementData[iM28476M])) {
                    if (iM28476M != i11) {
                        iM28476M--;
                    }
                }
                i10 = this.head;
                return iM28476M - i10;
            }
            return -1;
        }
        if (i11 > iM28360q) {
            for (int i12 = iM28360q - 1; -1 < i12; i12--) {
                if (Intrinsics3.m34262b(element, this.elementData[i12])) {
                    iM28476M = i12 + this.elementData.length;
                    i10 = this.head;
                    return iM28476M - i10;
                }
            }
            iM28476M = _Arrays.m28476M(this.elementData);
            int i13 = this.head;
            if (i13 <= iM28476M) {
                while (!Intrinsics3.m34262b(element, this.elementData[iM28476M])) {
                    if (iM28476M != i13) {
                        iM28476M--;
                    }
                }
                i10 = this.head;
                return iM28476M - i10;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public final E m28358m() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[m28360q(this.head + Collections4.m28626o(this))];
    }

    /* JADX INFO: renamed from: o */
    public final int m28359o(int index) {
        return index < 0 ? index + this.elementData.length : index;
    }

    /* JADX INFO: renamed from: q */
    public final int m28360q(int index) {
        Object[] objArr = this.elementData;
        return index >= objArr.length ? index - objArr.length : index;
    }

    /* JADX INFO: renamed from: r */
    public final E m28361r() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean remove(Object element) {
        int iIndexOf = indexOf(element);
        if (iIndexOf == -1) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean removeAll(Collection<? extends Object> elements) {
        int iM28360q;
        Intrinsics3.m34267g(elements, "elements");
        boolean z9 = false;
        z9 = false;
        z9 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iM28360q2 = m28360q(this.head + size());
            int i10 = this.head;
            if (i10 < iM28360q2) {
                iM28360q = i10;
                while (i10 < iM28360q2) {
                    Object obj = this.elementData[i10];
                    if (!elements.contains(obj)) {
                        this.elementData[iM28360q] = obj;
                        iM28360q++;
                    } else {
                        z9 = true;
                    }
                    i10++;
                }
                _ArraysJvm.m28438n(this.elementData, null, iM28360q, iM28360q2);
            } else {
                int length = this.elementData.length;
                boolean z10 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (!elements.contains(obj2)) {
                        this.elementData[i11] = obj2;
                        i11++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                iM28360q = m28360q(i11);
                for (int i12 = 0; i12 < iM28360q2; i12++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (!elements.contains(obj3)) {
                        this.elementData[iM28360q] = obj3;
                        iM28360q = m28356k(iM28360q);
                    } else {
                        z10 = true;
                    }
                }
                z9 = z10;
            }
            if (z9) {
                this.size = m28359o(iM28360q - this.head);
            }
        }
        return z9;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.elementData;
        int i10 = this.head;
        E e10 = (E) objArr[i10];
        objArr[i10] = null;
        this.head = m28356k(i10);
        this.size = size() - 1;
        return e10;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iM28360q = m28360q(this.head + Collections4.m28626o(this));
        Object[] objArr = this.elementData;
        E e10 = (E) objArr[iM28360q];
        objArr[iM28360q] = null;
        this.size = size() - 1;
        return e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<? extends Object> elements) {
        int iM28360q;
        Intrinsics3.m34267g(elements, "elements");
        boolean z9 = false;
        z9 = false;
        z9 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iM28360q2 = m28360q(this.head + size());
            int i10 = this.head;
            if (i10 < iM28360q2) {
                iM28360q = i10;
                while (i10 < iM28360q2) {
                    Object obj = this.elementData[i10];
                    if (elements.contains(obj)) {
                        this.elementData[iM28360q] = obj;
                        iM28360q++;
                    } else {
                        z9 = true;
                    }
                    i10++;
                }
                _ArraysJvm.m28438n(this.elementData, null, iM28360q, iM28360q2);
            } else {
                int length = this.elementData.length;
                boolean z10 = false;
                int i11 = i10;
                while (i10 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i10];
                    objArr[i10] = null;
                    if (elements.contains(obj2)) {
                        this.elementData[i11] = obj2;
                        i11++;
                    } else {
                        z10 = true;
                    }
                    i10++;
                }
                iM28360q = m28360q(i11);
                for (int i12 = 0; i12 < iM28360q2; i12++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i12];
                    objArr2[i12] = null;
                    if (elements.contains(obj3)) {
                        this.elementData[iM28360q] = obj3;
                        iM28360q = m28356k(iM28360q);
                    } else {
                        z10 = true;
                    }
                }
                z9 = z10;
            }
            if (z9) {
                this.size = m28359o(iM28360q - this.head);
            }
        }
        return z9;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        AbstractList.INSTANCE.m28339b(index, size());
        int iM28360q = m28360q(this.head + index);
        Object[] objArr = this.elementData;
        E e10 = (E) objArr[iM28360q];
        objArr[iM28360q] = element;
        return e10;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] array) {
        Intrinsics3.m34267g(array, "array");
        if (array.length < size()) {
            array = (T[]) ArraysJVM.m28425a(array, size());
        }
        int iM28360q = m28360q(this.head + size());
        int i10 = this.head;
        if (i10 < iM28360q) {
            _ArraysJvm.m28434j(this.elementData, array, 0, i10, iM28360q, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            _ArraysJvm.m28432h(objArr, array, 0, this.head, objArr.length);
            Object[] objArr2 = this.elementData;
            _ArraysJvm.m28432h(objArr2, array, objArr2.length - this.head, 0, iM28360q);
        }
        return (T[]) CollectionsJVM.m28618g(size(), array);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, E element) {
        AbstractList.INSTANCE.m28340c(index, size());
        if (index == size()) {
            addLast(element);
            return;
        }
        if (index == 0) {
            addFirst(element);
            return;
        }
        m28353g(size() + 1);
        int iM28360q = m28360q(this.head + index);
        if (index < ((size() + 1) >> 1)) {
            int iM28352e = m28352e(iM28360q);
            int iM28352e2 = m28352e(this.head);
            int i10 = this.head;
            if (iM28352e >= i10) {
                Object[] objArr = this.elementData;
                objArr[iM28352e2] = objArr[i10];
                _ArraysJvm.m28432h(objArr, objArr, i10, i10 + 1, iM28352e + 1);
            } else {
                Object[] objArr2 = this.elementData;
                _ArraysJvm.m28432h(objArr2, objArr2, i10 - 1, i10, objArr2.length);
                Object[] objArr3 = this.elementData;
                objArr3[objArr3.length - 1] = objArr3[0];
                _ArraysJvm.m28432h(objArr3, objArr3, 0, 1, iM28352e + 1);
            }
            this.elementData[iM28352e] = element;
            this.head = iM28352e2;
        } else {
            int iM28360q2 = m28360q(this.head + size());
            if (iM28360q < iM28360q2) {
                Object[] objArr4 = this.elementData;
                _ArraysJvm.m28432h(objArr4, objArr4, iM28360q + 1, iM28360q, iM28360q2);
            } else {
                Object[] objArr5 = this.elementData;
                _ArraysJvm.m28432h(objArr5, objArr5, 1, 0, iM28360q2);
                Object[] objArr6 = this.elementData;
                objArr6[0] = objArr6[objArr6.length - 1];
                _ArraysJvm.m28432h(objArr6, objArr6, iM28360q + 1, iM28360q, objArr6.length - 1);
            }
            this.elementData[iM28360q] = element;
        }
        this.size = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection<? extends E> elements) {
        Intrinsics3.m34267g(elements, "elements");
        AbstractList.INSTANCE.m28340c(index, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (index == size()) {
            return addAll(elements);
        }
        m28353g(size() + elements.size());
        int iM28360q = m28360q(this.head + size());
        int iM28360q2 = m28360q(this.head + index);
        int size = elements.size();
        if (index < ((size() + 1) >> 1)) {
            int i10 = this.head;
            int length = i10 - size;
            if (iM28360q2 < i10) {
                Object[] objArr = this.elementData;
                _ArraysJvm.m28432h(objArr, objArr, length, i10, objArr.length);
                if (size >= iM28360q2) {
                    Object[] objArr2 = this.elementData;
                    _ArraysJvm.m28432h(objArr2, objArr2, objArr2.length - size, 0, iM28360q2);
                } else {
                    Object[] objArr3 = this.elementData;
                    _ArraysJvm.m28432h(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.elementData;
                    _ArraysJvm.m28432h(objArr4, objArr4, 0, size, iM28360q2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.elementData;
                _ArraysJvm.m28432h(objArr5, objArr5, length, i10, iM28360q2);
            } else {
                Object[] objArr6 = this.elementData;
                length += objArr6.length;
                int i11 = iM28360q2 - i10;
                int length2 = objArr6.length - length;
                if (length2 >= i11) {
                    _ArraysJvm.m28432h(objArr6, objArr6, length, i10, iM28360q2);
                } else {
                    _ArraysJvm.m28432h(objArr6, objArr6, length, i10, i10 + length2);
                    Object[] objArr7 = this.elementData;
                    _ArraysJvm.m28432h(objArr7, objArr7, 0, this.head + length2, iM28360q2);
                }
            }
            this.head = length;
            m28350c(m28359o(iM28360q2 - size), elements);
        } else {
            int i12 = iM28360q2 + size;
            if (iM28360q2 < iM28360q) {
                int i13 = size + iM28360q;
                Object[] objArr8 = this.elementData;
                if (i13 <= objArr8.length) {
                    _ArraysJvm.m28432h(objArr8, objArr8, i12, iM28360q2, iM28360q);
                } else if (i12 >= objArr8.length) {
                    _ArraysJvm.m28432h(objArr8, objArr8, i12 - objArr8.length, iM28360q2, iM28360q);
                } else {
                    int length3 = iM28360q - (i13 - objArr8.length);
                    _ArraysJvm.m28432h(objArr8, objArr8, 0, length3, iM28360q);
                    Object[] objArr9 = this.elementData;
                    _ArraysJvm.m28432h(objArr9, objArr9, i12, iM28360q2, length3);
                }
            } else {
                Object[] objArr10 = this.elementData;
                _ArraysJvm.m28432h(objArr10, objArr10, size, 0, iM28360q);
                Object[] objArr11 = this.elementData;
                if (i12 >= objArr11.length) {
                    _ArraysJvm.m28432h(objArr11, objArr11, i12 - objArr11.length, iM28360q2, objArr11.length);
                } else {
                    _ArraysJvm.m28432h(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.elementData;
                    _ArraysJvm.m28432h(objArr12, objArr12, i12, iM28360q2, objArr12.length - size);
                }
            }
            m28350c(iM28360q2, elements);
        }
        return true;
    }

    public ArrayDeque() {
        this.elementData = f31932l;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
