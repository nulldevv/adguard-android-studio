package p109K8;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: renamed from: K8.f, reason: use source file name */
/* JADX INFO: compiled from: SmartList.java */
/* JADX INFO: loaded from: classes3.dex */
public class SmartList<E> extends AbstractList<E> implements RandomAccess {

    /* JADX INFO: renamed from: e */
    public int f6163e;

    /* JADX INFO: renamed from: i */
    public Object f6164i;

    /* JADX INFO: renamed from: K8.f$b */
    /* JADX INFO: compiled from: SmartList.java */
    public static class b<T> implements Iterator<T> {

        /* JADX INFO: renamed from: e */
        public static final b f6165e = new b();

        /* JADX INFO: renamed from: a */
        public static <T> b<T> m7258a() {
            return f6165e;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return false;
        }

        @Override // java.util.Iterator
        public T next() {
            throw new NoSuchElementException();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: K8.f$c */
    /* JADX INFO: compiled from: SmartList.java */
    public class c extends d<E> {

        /* JADX INFO: renamed from: i */
        public final int f6166i;

        public c() {
            super();
            this.f6166i = ((AbstractList) SmartList.this).modCount;
        }

        @Override // p109K8.SmartList.d
        /* JADX INFO: renamed from: a */
        public void mo7259a() {
            if (((AbstractList) SmartList.this).modCount == this.f6166i) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) SmartList.this).modCount + "; expected: " + this.f6166i);
        }

        @Override // p109K8.SmartList.d
        /* JADX INFO: renamed from: b */
        public E mo7260b() {
            return (E) SmartList.this.f6164i;
        }

        @Override // java.util.Iterator
        public void remove() {
            mo7259a();
            SmartList.this.clear();
        }
    }

    /* JADX INFO: renamed from: K8.f$d */
    /* JADX INFO: compiled from: SmartList.java */
    public static abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: e */
        public boolean f6168e;

        public d() {
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo7259a();

        /* JADX INFO: renamed from: b */
        public abstract T mo7260b();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f6168e;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f6168e) {
                throw new NoSuchElementException();
            }
            this.f6168e = true;
            mo7259a();
            return mo7260b();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7253a(int i10) {
        String str = (i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 2 || i10 == 3 || i10 == 5 || i10 == 6 || i10 == 7) ? 2 : 3];
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
                break;
            case 4:
                objArr[0] = "a";
                break;
            default:
                objArr[0] = "elements";
                break;
        }
        if (i10 == 2 || i10 == 3) {
            objArr[1] = "iterator";
        } else if (i10 == 5 || i10 == 6 || i10 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i10) {
            case 2:
            case 3:
            case 5:
            case 6:
            case 7:
                break;
            case 4:
                objArr[2] = "toArray";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 2 && i10 != 3 && i10 != 5 && i10 != 6 && i10 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e10) {
        int i10 = this.f6163e;
        if (i10 == 0) {
            this.f6164i = e10;
        } else if (i10 == 1) {
            this.f6164i = new Object[]{this.f6164i, e10};
        } else {
            Object[] objArr = (Object[]) this.f6164i;
            int length = objArr.length;
            if (i10 >= length) {
                int i11 = ((length * 3) / 2) + 1;
                int i12 = i10 + 1;
                if (i11 < i12) {
                    i11 = i12;
                }
                Object[] objArr2 = new Object[i11];
                this.f6164i = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f6163e] = e10;
        }
        this.f6163e++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f6164i = null;
        this.f6163e = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i10) {
        int i11;
        if (i10 >= 0 && i10 < (i11 = this.f6163e)) {
            return i11 == 1 ? (E) this.f6164i : (E) ((Object[]) this.f6164i)[i10];
        }
        throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f6163e);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        int i10 = this.f6163e;
        if (i10 == 0) {
            b bVarM7258a = b.m7258a();
            if (bVarM7258a == null) {
                m7253a(2);
            }
            return bVarM7258a;
        }
        if (i10 == 1) {
            return new c();
        }
        Iterator<E> it = super.iterator();
        if (it == null) {
            m7253a(3);
        }
        return it;
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i10) {
        int i11;
        E e10;
        if (i10 < 0 || i10 >= (i11 = this.f6163e)) {
            throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f6163e);
        }
        if (i11 == 1) {
            e10 = (E) this.f6164i;
            this.f6164i = null;
        } else {
            Object[] objArr = (Object[]) this.f6164i;
            Object obj = objArr[i10];
            if (i11 == 2) {
                this.f6164i = objArr[1 - i10];
            } else {
                int i12 = (i11 - i10) - 1;
                if (i12 > 0) {
                    System.arraycopy(objArr, i10 + 1, objArr, i10, i12);
                }
                objArr[this.f6163e - 1] = null;
            }
            e10 = (E) obj;
        }
        this.f6163e--;
        ((AbstractList) this).modCount++;
        return e10;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i10, E e10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f6163e)) {
            throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f6163e);
        }
        if (i11 == 1) {
            E e11 = (E) this.f6164i;
            this.f6164i = e10;
            return e11;
        }
        Object[] objArr = (Object[]) this.f6164i;
        E e12 = (E) objArr[i10];
        objArr[i10] = e10;
        return e12;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f6163e;
    }

    @Override // java.util.List
    public void sort(Comparator<? super E> comparator) {
        int i10 = this.f6163e;
        if (i10 >= 2) {
            Arrays.sort((Object[]) this.f6164i, 0, i10, comparator);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        if (tArr == 0) {
            m7253a(4);
        }
        int length = tArr.length;
        int i10 = this.f6163e;
        if (i10 == 1) {
            if (length == 0) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
                tArr2[0] = this.f6164i;
                return tArr2;
            }
            tArr[0] = this.f6164i;
        } else {
            if (length < i10) {
                T[] tArr3 = (T[]) Arrays.copyOf((Object[]) this.f6164i, i10, tArr.getClass());
                if (tArr3 == null) {
                    m7253a(6);
                }
                return tArr3;
            }
            if (i10 != 0) {
                System.arraycopy(this.f6164i, 0, tArr, 0, i10);
            }
        }
        int i11 = this.f6163e;
        if (length > i11) {
            tArr[i11] = 0;
        }
        return tArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i10, E e10) {
        int i11;
        if (i10 >= 0 && i10 <= (i11 = this.f6163e)) {
            if (i11 == 0) {
                this.f6164i = e10;
            } else if (i11 == 1 && i10 == 0) {
                this.f6164i = new Object[]{e10, this.f6164i};
            } else {
                Object[] objArr = new Object[i11 + 1];
                if (i11 == 1) {
                    objArr[0] = this.f6164i;
                } else {
                    Object[] objArr2 = (Object[]) this.f6164i;
                    System.arraycopy(objArr2, 0, objArr, 0, i10);
                    System.arraycopy(objArr2, i10, objArr, i10 + 1, this.f6163e - i10);
                }
                objArr[i10] = e10;
                this.f6164i = objArr;
            }
            this.f6163e++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i10 + ", Size: " + this.f6163e);
    }
}
