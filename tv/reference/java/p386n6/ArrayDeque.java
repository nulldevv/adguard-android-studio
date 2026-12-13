package p386n6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p070H6._Ranges;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n6.h, reason: use source file name */
/* JADX INFO: compiled from: ArrayDeque.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\"\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0007\u0018\u0000 \u0011*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0001GB\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\n\u0010\u0006J\u0017\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\f\u0010\u0006J\u0017\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u000fJ%\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00028\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001e\u001a\u00028\u0000¢\u0006\u0004\b\u001e\u0010\u001cJ\u000f\u0010\u001f\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b\u001f\u0010\u001cJ\u0015\u0010!\u001a\u00020\t2\u0006\u0010 \u001a\u00028\u0000¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\t2\u0006\u0010 \u001a\u00028\u0000¢\u0006\u0004\b#\u0010\"J\r\u0010$\u001a\u00028\u0000¢\u0006\u0004\b$\u0010\u001cJ\u000f\u0010%\u001a\u0004\u0018\u00018\u0000¢\u0006\u0004\b%\u0010\u001cJ\r\u0010&\u001a\u00028\u0000¢\u0006\u0004\b&\u0010\u001cJ\u0017\u0010'\u001a\u00020\u00182\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b'\u0010(J\u001f\u0010'\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b'\u0010)J\u001d\u0010*\u001a\u00020\u00182\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b*\u0010+J%\u0010*\u001a\u00020\u00182\u0006\u0010\r\u001a\u00020\u00032\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b*\u0010,J\u0018\u0010-\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b-\u0010.J \u0010/\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010 \u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b/\u00100J\u0018\u00101\u001a\u00020\u00182\u0006\u0010 \u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b1\u0010(J\u0017\u00102\u001a\u00020\u00032\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b2\u00103J\u0017\u00104\u001a\u00020\u00032\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b4\u00103J\u0017\u00105\u001a\u00020\u00182\u0006\u0010 \u001a\u00028\u0000H\u0016¢\u0006\u0004\b5\u0010(J\u0017\u00106\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b6\u0010.J\u001d\u00107\u001a\u00020\u00182\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b7\u0010+J\u001d\u00108\u001a\u00020\u00182\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u0014H\u0016¢\u0006\u0004\b8\u0010+J\u000f\u00109\u001a\u00020\tH\u0016¢\u0006\u0004\b9\u0010\u0007J)\u0010=\u001a\b\u0012\u0004\u0012\u00028\u00010;\"\u0004\b\u0001\u0010:2\f\u0010<\u001a\b\u0012\u0004\u0012\u00028\u00010;H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010=\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0;H\u0016¢\u0006\u0004\b=\u0010@R\u0016\u0010B\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010AR\u001e\u0010E\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010?0;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010DR$\u0010I\u001a\u00020\u00032\u0006\u0010F\u001a\u00020\u00038\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\u001d\u0010A\u001a\u0004\bG\u0010H¨\u0006J"}, m19802d2 = {"Ln6/h;", "E", "Ln6/e;", "", "initialCapacity", "<init>", "(I)V", "()V", "minCapacity", "Lm6/E;", "g", "newCapacity", DateTokenConverter.CONVERTER_KEY, "index", "r", "(I)I", "q", "k", "e", "internalIndex", "", "elements", "c", "(ILjava/util/Collection;)V", "", "isEmpty", "()Z", "h", "()Ljava/lang/Object;", "j", "l", "p", "element", "addFirst", "(Ljava/lang/Object;)V", "addLast", "removeFirst", "s", "removeLast", "add", "(Ljava/lang/Object;)Z", "(ILjava/lang/Object;)V", "addAll", "(Ljava/util/Collection;)Z", "(ILjava/util/Collection;)Z", "get", "(I)Ljava/lang/Object;", "set", "(ILjava/lang/Object;)Ljava/lang/Object;", "contains", "indexOf", "(Ljava/lang/Object;)I", "lastIndexOf", "remove", "b", "removeAll", "retainAll", "clear", "T", "", "array", "toArray", "([Ljava/lang/Object;)[Ljava/lang/Object;", "", "()[Ljava/lang/Object;", "I", "head", IntegerTokenConverter.CONVERTER_KEY, "[Ljava/lang/Object;", "elementData", "<set-?>", "a", "()I", "size", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ArrayDeque<E> extends AbstractMutableList<E> {

    /* JADX INFO: renamed from: l */
    public static final Object[] f18822l = new Object[0];

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public int head;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Object[] elementData;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public int size;

    public ArrayDeque(int i9) {
        Object[] objArr;
        if (i9 == 0) {
            objArr = f18822l;
        } else {
            if (i9 <= 0) {
                throw new IllegalArgumentException("Illegal Capacity: " + i9);
            }
            objArr = new Object[i9];
        }
        this.elementData = objArr;
    }

    @Override // p386n6.AbstractMutableList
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
        Intrinsics.m19859f(elements, "elements");
        if (elements.isEmpty()) {
            return false;
        }
        m22061g(size() + elements.size());
        m22058c(m22068r(this.head + size()), elements);
        return true;
    }

    public final void addFirst(E element) {
        m22061g(size() + 1);
        int iM22060e = m22060e(this.head);
        this.head = iM22060e;
        this.elementData[iM22060e] = element;
        this.size = size() + 1;
    }

    public final void addLast(E element) {
        m22061g(size() + 1);
        this.elementData[m22068r(this.head + size())] = element;
        this.size = size() + 1;
    }

    @Override // p386n6.AbstractMutableList
    /* JADX INFO: renamed from: b */
    public E mo4176b(int index) {
        AbstractList.INSTANCE.m22047b(index, size());
        if (index == Collections5.m22327o(this)) {
            return removeLast();
        }
        if (index == 0) {
            return removeFirst();
        }
        int iM22068r = m22068r(this.head + index);
        E e9 = (E) this.elementData[iM22068r];
        if (index < (size() >> 1)) {
            int i9 = this.head;
            if (iM22068r >= i9) {
                Object[] objArr = this.elementData;
                _ArraysJvm.m22138h(objArr, objArr, i9 + 1, i9, iM22068r);
            } else {
                Object[] objArr2 = this.elementData;
                _ArraysJvm.m22138h(objArr2, objArr2, 1, 0, iM22068r);
                Object[] objArr3 = this.elementData;
                objArr3[0] = objArr3[objArr3.length - 1];
                int i10 = this.head;
                _ArraysJvm.m22138h(objArr3, objArr3, i10 + 1, i10, objArr3.length - 1);
            }
            Object[] objArr4 = this.elementData;
            int i11 = this.head;
            objArr4[i11] = null;
            this.head = m22064k(i11);
        } else {
            int iM22068r2 = m22068r(this.head + Collections5.m22327o(this));
            if (iM22068r <= iM22068r2) {
                Object[] objArr5 = this.elementData;
                _ArraysJvm.m22138h(objArr5, objArr5, iM22068r, iM22068r + 1, iM22068r2 + 1);
            } else {
                Object[] objArr6 = this.elementData;
                _ArraysJvm.m22138h(objArr6, objArr6, iM22068r, iM22068r + 1, objArr6.length);
                Object[] objArr7 = this.elementData;
                objArr7[objArr7.length - 1] = objArr7[0];
                _ArraysJvm.m22138h(objArr7, objArr7, 0, 1, iM22068r2 + 1);
            }
            this.elementData[iM22068r2] = null;
        }
        this.size = size() - 1;
        return e9;
    }

    /* JADX INFO: renamed from: c */
    public final void m22058c(int internalIndex, Collection<? extends E> elements) {
        Iterator<? extends E> it = elements.iterator();
        int length = this.elementData.length;
        while (internalIndex < length && it.hasNext()) {
            this.elementData[internalIndex] = it.next();
            internalIndex++;
        }
        int i9 = this.head;
        for (int i10 = 0; i10 < i9 && it.hasNext(); i10++) {
            this.elementData[i10] = it.next();
        }
        this.size = size() + elements.size();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        int iM22068r = m22068r(this.head + size());
        int i9 = this.head;
        if (i9 < iM22068r) {
            _ArraysJvm.m22144n(this.elementData, null, i9, iM22068r);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            _ArraysJvm.m22144n(objArr, null, this.head, objArr.length);
            _ArraysJvm.m22144n(this.elementData, null, 0, iM22068r);
        }
        this.head = 0;
        this.size = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object element) {
        return indexOf(element) != -1;
    }

    /* JADX INFO: renamed from: d */
    public final void m22059d(int newCapacity) {
        Object[] objArr = new Object[newCapacity];
        Object[] objArr2 = this.elementData;
        _ArraysJvm.m22138h(objArr2, objArr, 0, this.head, objArr2.length);
        Object[] objArr3 = this.elementData;
        int length = objArr3.length;
        int i9 = this.head;
        _ArraysJvm.m22138h(objArr3, objArr, length - i9, 0, i9);
        this.head = 0;
        this.elementData = objArr;
    }

    /* JADX INFO: renamed from: e */
    public final int m22060e(int index) {
        return index == 0 ? _Arrays.m22180M(this.elementData) : index - 1;
    }

    /* JADX INFO: renamed from: g */
    public final void m22061g(int minCapacity) {
        if (minCapacity < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.elementData;
        if (minCapacity <= objArr.length) {
            return;
        }
        if (objArr == f18822l) {
            this.elementData = new Object[_Ranges.m2279c(minCapacity, 10)];
        } else {
            m22059d(AbstractList.INSTANCE.m22050e(objArr.length, minCapacity));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int index) {
        AbstractList.INSTANCE.m22047b(index, size());
        return (E) this.elementData[m22068r(this.head + index)];
    }

    /* JADX INFO: renamed from: h */
    public final E m22062h() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[this.head];
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object element) {
        int i9;
        int iM22068r = m22068r(this.head + size());
        int length = this.head;
        if (length < iM22068r) {
            while (length < iM22068r) {
                if (Intrinsics.m19854a(element, this.elementData[length])) {
                    i9 = this.head;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iM22068r) {
            return -1;
        }
        int length2 = this.elementData.length;
        while (length < length2) {
            if (Intrinsics.m19854a(element, this.elementData[length])) {
                i9 = this.head;
            } else {
                length++;
            }
        }
        for (int i10 = 0; i10 < iM22068r; i10++) {
            if (Intrinsics.m19854a(element, this.elementData[i10])) {
                length = i10 + this.elementData.length;
                i9 = this.head;
            }
        }
        return -1;
        return length - i9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean isEmpty() {
        return size() == 0;
    }

    /* JADX INFO: renamed from: j */
    public final E m22063j() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[this.head];
    }

    /* JADX INFO: renamed from: k */
    public final int m22064k(int index) {
        if (index == _Arrays.m22180M(this.elementData)) {
            return 0;
        }
        return index + 1;
    }

    /* JADX INFO: renamed from: l */
    public final E m22065l() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        return (E) this.elementData[m22068r(this.head + Collections5.m22327o(this))];
    }

    @Override // java.util.AbstractList, java.util.List
    public int lastIndexOf(Object element) {
        int iM22180M;
        int i9;
        int iM22068r = m22068r(this.head + size());
        int i10 = this.head;
        if (i10 < iM22068r) {
            iM22180M = iM22068r - 1;
            if (i10 <= iM22180M) {
                while (!Intrinsics.m19854a(element, this.elementData[iM22180M])) {
                    if (iM22180M != i10) {
                        iM22180M--;
                    }
                }
                i9 = this.head;
                return iM22180M - i9;
            }
            return -1;
        }
        if (i10 > iM22068r) {
            for (int i11 = iM22068r - 1; -1 < i11; i11--) {
                if (Intrinsics.m19854a(element, this.elementData[i11])) {
                    iM22180M = i11 + this.elementData.length;
                    i9 = this.head;
                    return iM22180M - i9;
                }
            }
            iM22180M = _Arrays.m22180M(this.elementData);
            int i12 = this.head;
            if (i12 <= iM22180M) {
                while (!Intrinsics.m19854a(element, this.elementData[iM22180M])) {
                    if (iM22180M != i12) {
                        iM22180M--;
                    }
                }
                i9 = this.head;
                return iM22180M - i9;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: p */
    public final E m22066p() {
        if (isEmpty()) {
            return null;
        }
        return (E) this.elementData[m22068r(this.head + Collections5.m22327o(this))];
    }

    /* JADX INFO: renamed from: q */
    public final int m22067q(int index) {
        return index < 0 ? index + this.elementData.length : index;
    }

    /* JADX INFO: renamed from: r */
    public final int m22068r(int index) {
        Object[] objArr = this.elementData;
        return index >= objArr.length ? index - objArr.length : index;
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
        int iM22068r;
        Intrinsics.m19859f(elements, "elements");
        boolean z9 = false;
        z9 = false;
        z9 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iM22068r2 = m22068r(this.head + size());
            int i9 = this.head;
            if (i9 < iM22068r2) {
                iM22068r = i9;
                while (i9 < iM22068r2) {
                    Object obj = this.elementData[i9];
                    if (!elements.contains(obj)) {
                        this.elementData[iM22068r] = obj;
                        iM22068r++;
                    } else {
                        z9 = true;
                    }
                    i9++;
                }
                _ArraysJvm.m22144n(this.elementData, null, iM22068r, iM22068r2);
            } else {
                int length = this.elementData.length;
                boolean z10 = false;
                int i10 = i9;
                while (i9 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i9];
                    objArr[i9] = null;
                    if (!elements.contains(obj2)) {
                        this.elementData[i10] = obj2;
                        i10++;
                    } else {
                        z10 = true;
                    }
                    i9++;
                }
                iM22068r = m22068r(i10);
                for (int i11 = 0; i11 < iM22068r2; i11++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (!elements.contains(obj3)) {
                        this.elementData[iM22068r] = obj3;
                        iM22068r = m22064k(iM22068r);
                    } else {
                        z10 = true;
                    }
                }
                z9 = z10;
            }
            if (z9) {
                this.size = m22067q(iM22068r - this.head);
            }
        }
        return z9;
    }

    public final E removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        Object[] objArr = this.elementData;
        int i9 = this.head;
        E e9 = (E) objArr[i9];
        objArr[i9] = null;
        this.head = m22064k(i9);
        this.size = size() - 1;
        return e9;
    }

    public final E removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        int iM22068r = m22068r(this.head + Collections5.m22327o(this));
        Object[] objArr = this.elementData;
        E e9 = (E) objArr[iM22068r];
        objArr[iM22068r] = null;
        this.size = size() - 1;
        return e9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean retainAll(Collection<? extends Object> elements) {
        int iM22068r;
        Intrinsics.m19859f(elements, "elements");
        boolean z9 = false;
        z9 = false;
        z9 = false;
        if (!isEmpty() && this.elementData.length != 0) {
            int iM22068r2 = m22068r(this.head + size());
            int i9 = this.head;
            if (i9 < iM22068r2) {
                iM22068r = i9;
                while (i9 < iM22068r2) {
                    Object obj = this.elementData[i9];
                    if (elements.contains(obj)) {
                        this.elementData[iM22068r] = obj;
                        iM22068r++;
                    } else {
                        z9 = true;
                    }
                    i9++;
                }
                _ArraysJvm.m22144n(this.elementData, null, iM22068r, iM22068r2);
            } else {
                int length = this.elementData.length;
                boolean z10 = false;
                int i10 = i9;
                while (i9 < length) {
                    Object[] objArr = this.elementData;
                    Object obj2 = objArr[i9];
                    objArr[i9] = null;
                    if (elements.contains(obj2)) {
                        this.elementData[i10] = obj2;
                        i10++;
                    } else {
                        z10 = true;
                    }
                    i9++;
                }
                iM22068r = m22068r(i10);
                for (int i11 = 0; i11 < iM22068r2; i11++) {
                    Object[] objArr2 = this.elementData;
                    Object obj3 = objArr2[i11];
                    objArr2[i11] = null;
                    if (elements.contains(obj3)) {
                        this.elementData[iM22068r] = obj3;
                        iM22068r = m22064k(iM22068r);
                    } else {
                        z10 = true;
                    }
                }
                z9 = z10;
            }
            if (z9) {
                this.size = m22067q(iM22068r - this.head);
            }
        }
        return z9;
    }

    /* JADX INFO: renamed from: s */
    public final E m22069s() {
        if (isEmpty()) {
            return null;
        }
        return removeFirst();
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int index, E element) {
        AbstractList.INSTANCE.m22047b(index, size());
        int iM22068r = m22068r(this.head + index);
        Object[] objArr = this.elementData;
        E e9 = (E) objArr[iM22068r];
        objArr[iM22068r] = element;
        return e9;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] array) {
        Intrinsics.m19859f(array, "array");
        if (array.length < size()) {
            array = (T[]) ArraysJVM.m22131a(array, size());
        }
        int iM22068r = m22068r(this.head + size());
        int i9 = this.head;
        if (i9 < iM22068r) {
            _ArraysJvm.m22140j(this.elementData, array, 0, i9, iM22068r, 2, null);
        } else if (!isEmpty()) {
            Object[] objArr = this.elementData;
            _ArraysJvm.m22138h(objArr, array, 0, this.head, objArr.length);
            Object[] objArr2 = this.elementData;
            _ArraysJvm.m22138h(objArr2, array, objArr2.length - this.head, 0, iM22068r);
        }
        return (T[]) CollectionsJVM.m22319g(size(), array);
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int index, E element) {
        AbstractList.INSTANCE.m22048c(index, size());
        if (index == size()) {
            addLast(element);
            return;
        }
        if (index == 0) {
            addFirst(element);
            return;
        }
        m22061g(size() + 1);
        int iM22068r = m22068r(this.head + index);
        if (index < ((size() + 1) >> 1)) {
            int iM22060e = m22060e(iM22068r);
            int iM22060e2 = m22060e(this.head);
            int i9 = this.head;
            if (iM22060e >= i9) {
                Object[] objArr = this.elementData;
                objArr[iM22060e2] = objArr[i9];
                _ArraysJvm.m22138h(objArr, objArr, i9, i9 + 1, iM22060e + 1);
            } else {
                Object[] objArr2 = this.elementData;
                _ArraysJvm.m22138h(objArr2, objArr2, i9 - 1, i9, objArr2.length);
                Object[] objArr3 = this.elementData;
                objArr3[objArr3.length - 1] = objArr3[0];
                _ArraysJvm.m22138h(objArr3, objArr3, 0, 1, iM22060e + 1);
            }
            this.elementData[iM22060e] = element;
            this.head = iM22060e2;
        } else {
            int iM22068r2 = m22068r(this.head + size());
            if (iM22068r < iM22068r2) {
                Object[] objArr4 = this.elementData;
                _ArraysJvm.m22138h(objArr4, objArr4, iM22068r + 1, iM22068r, iM22068r2);
            } else {
                Object[] objArr5 = this.elementData;
                _ArraysJvm.m22138h(objArr5, objArr5, 1, 0, iM22068r2);
                Object[] objArr6 = this.elementData;
                objArr6[0] = objArr6[objArr6.length - 1];
                _ArraysJvm.m22138h(objArr6, objArr6, iM22068r + 1, iM22068r, objArr6.length - 1);
            }
            this.elementData[iM22068r] = element;
        }
        this.size = size() + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int index, Collection<? extends E> elements) {
        Intrinsics.m19859f(elements, "elements");
        AbstractList.INSTANCE.m22048c(index, size());
        if (elements.isEmpty()) {
            return false;
        }
        if (index == size()) {
            return addAll(elements);
        }
        m22061g(size() + elements.size());
        int iM22068r = m22068r(this.head + size());
        int iM22068r2 = m22068r(this.head + index);
        int size = elements.size();
        if (index < ((size() + 1) >> 1)) {
            int i9 = this.head;
            int length = i9 - size;
            if (iM22068r2 < i9) {
                Object[] objArr = this.elementData;
                _ArraysJvm.m22138h(objArr, objArr, length, i9, objArr.length);
                if (size >= iM22068r2) {
                    Object[] objArr2 = this.elementData;
                    _ArraysJvm.m22138h(objArr2, objArr2, objArr2.length - size, 0, iM22068r2);
                } else {
                    Object[] objArr3 = this.elementData;
                    _ArraysJvm.m22138h(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.elementData;
                    _ArraysJvm.m22138h(objArr4, objArr4, 0, size, iM22068r2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.elementData;
                _ArraysJvm.m22138h(objArr5, objArr5, length, i9, iM22068r2);
            } else {
                Object[] objArr6 = this.elementData;
                length += objArr6.length;
                int i10 = iM22068r2 - i9;
                int length2 = objArr6.length - length;
                if (length2 >= i10) {
                    _ArraysJvm.m22138h(objArr6, objArr6, length, i9, iM22068r2);
                } else {
                    _ArraysJvm.m22138h(objArr6, objArr6, length, i9, i9 + length2);
                    Object[] objArr7 = this.elementData;
                    _ArraysJvm.m22138h(objArr7, objArr7, 0, this.head + length2, iM22068r2);
                }
            }
            this.head = length;
            m22058c(m22067q(iM22068r2 - size), elements);
        } else {
            int i11 = iM22068r2 + size;
            if (iM22068r2 < iM22068r) {
                int i12 = size + iM22068r;
                Object[] objArr8 = this.elementData;
                if (i12 <= objArr8.length) {
                    _ArraysJvm.m22138h(objArr8, objArr8, i11, iM22068r2, iM22068r);
                } else if (i11 >= objArr8.length) {
                    _ArraysJvm.m22138h(objArr8, objArr8, i11 - objArr8.length, iM22068r2, iM22068r);
                } else {
                    int length3 = iM22068r - (i12 - objArr8.length);
                    _ArraysJvm.m22138h(objArr8, objArr8, 0, length3, iM22068r);
                    Object[] objArr9 = this.elementData;
                    _ArraysJvm.m22138h(objArr9, objArr9, i11, iM22068r2, length3);
                }
            } else {
                Object[] objArr10 = this.elementData;
                _ArraysJvm.m22138h(objArr10, objArr10, size, 0, iM22068r);
                Object[] objArr11 = this.elementData;
                if (i11 >= objArr11.length) {
                    _ArraysJvm.m22138h(objArr11, objArr11, i11 - objArr11.length, iM22068r2, objArr11.length);
                } else {
                    _ArraysJvm.m22138h(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.elementData;
                    _ArraysJvm.m22138h(objArr12, objArr12, i11, iM22068r2, objArr12.length - size);
                }
            }
            m22058c(iM22068r2, elements);
        }
        return true;
    }

    public ArrayDeque() {
        this.elementData = f18822l;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
