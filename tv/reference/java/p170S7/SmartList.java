package p170S7;

import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;

/* JADX INFO: renamed from: S7.f, reason: use source file name */
/* JADX INFO: compiled from: SmartList.java */
/* JADX INFO: loaded from: classes3.dex */
public class SmartList<E> extends AbstractList<E> implements RandomAccess {

    /* JADX INFO: renamed from: e */
    public int f5372e;

    /* JADX INFO: renamed from: i */
    public Object f5373i;

    /* JADX INFO: renamed from: S7.f$b */
    /* JADX INFO: compiled from: SmartList.java */
    public static class b<T> implements Iterator<T> {

        /* JADX INFO: renamed from: e */
        public static final b f5374e = new b();

        /* JADX INFO: renamed from: a */
        public static <T> b<T> m6184a() {
            return f5374e;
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

    /* JADX INFO: renamed from: S7.f$c */
    /* JADX INFO: compiled from: SmartList.java */
    public class c extends d<E> {

        /* JADX INFO: renamed from: i */
        public final int f5375i;

        public c() {
            super();
            this.f5375i = ((AbstractList) SmartList.this).modCount;
        }

        @Override // p170S7.SmartList.d
        /* JADX INFO: renamed from: a */
        public void mo6185a() {
            if (((AbstractList) SmartList.this).modCount == this.f5375i) {
                return;
            }
            throw new ConcurrentModificationException("ModCount: " + ((AbstractList) SmartList.this).modCount + "; expected: " + this.f5375i);
        }

        @Override // p170S7.SmartList.d
        /* JADX INFO: renamed from: b */
        public E mo6186b() {
            return (E) SmartList.this.f5373i;
        }

        @Override // java.util.Iterator
        public void remove() {
            mo6185a();
            SmartList.this.clear();
        }
    }

    /* JADX INFO: renamed from: S7.f$d */
    /* JADX INFO: compiled from: SmartList.java */
    public static abstract class d<T> implements Iterator<T> {

        /* JADX INFO: renamed from: e */
        public boolean f5377e;

        public d() {
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo6185a();

        /* JADX INFO: renamed from: b */
        public abstract T mo6186b();

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return !this.f5377e;
        }

        @Override // java.util.Iterator
        public final T next() {
            if (this.f5377e) {
                throw new NoSuchElementException();
            }
            this.f5377e = true;
            mo6185a();
            return mo6186b();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m6179a(int i9) {
        String str = (i9 == 2 || i9 == 3 || i9 == 5 || i9 == 6 || i9 == 7) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 2 || i9 == 3 || i9 == 5 || i9 == 6 || i9 == 7) ? 2 : 3];
        switch (i9) {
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
        if (i9 == 2 || i9 == 3) {
            objArr[1] = "iterator";
        } else if (i9 == 5 || i9 == 6 || i9 == 7) {
            objArr[1] = "toArray";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/SmartList";
        }
        switch (i9) {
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
        if (i9 != 2 && i9 != 3 && i9 != 5 && i9 != 6 && i9 != 7) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e9) {
        int i9 = this.f5372e;
        if (i9 == 0) {
            this.f5373i = e9;
        } else if (i9 == 1) {
            this.f5373i = new Object[]{this.f5373i, e9};
        } else {
            Object[] objArr = (Object[]) this.f5373i;
            int length = objArr.length;
            if (i9 >= length) {
                int i10 = ((length * 3) / 2) + 1;
                int i11 = i9 + 1;
                if (i10 < i11) {
                    i10 = i11;
                }
                Object[] objArr2 = new Object[i10];
                this.f5373i = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
                objArr = objArr2;
            }
            objArr[this.f5372e] = e9;
        }
        this.f5372e++;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f5373i = null;
        this.f5372e = 0;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i9) {
        int i10;
        if (i9 >= 0 && i9 < (i10 = this.f5372e)) {
            return i10 == 1 ? (E) this.f5373i : (E) ((Object[]) this.f5373i)[i9];
        }
        throw new IndexOutOfBoundsException("Index: " + i9 + ", Size: " + this.f5372e);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<E> iterator() {
        int i9 = this.f5372e;
        if (i9 == 0) {
            b bVarM6184a = b.m6184a();
            if (bVarM6184a == null) {
                m6179a(2);
            }
            return bVarM6184a;
        }
        if (i9 == 1) {
            return new c();
        }
        Iterator<E> it = super.iterator();
        if (it == null) {
            m6179a(3);
        }
        return it;
    }

    @Override // java.util.AbstractList, java.util.List
    public E remove(int i9) {
        int i10;
        E e9;
        if (i9 < 0 || i9 >= (i10 = this.f5372e)) {
            throw new IndexOutOfBoundsException("Index: " + i9 + ", Size: " + this.f5372e);
        }
        if (i10 == 1) {
            e9 = (E) this.f5373i;
            this.f5373i = null;
        } else {
            Object[] objArr = (Object[]) this.f5373i;
            Object obj = objArr[i9];
            if (i10 == 2) {
                this.f5373i = objArr[1 - i9];
            } else {
                int i11 = (i10 - i9) - 1;
                if (i11 > 0) {
                    System.arraycopy(objArr, i9 + 1, objArr, i9, i11);
                }
                objArr[this.f5372e - 1] = null;
            }
            e9 = (E) obj;
        }
        this.f5372e--;
        ((AbstractList) this).modCount++;
        return e9;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i9, E e9) {
        int i10;
        if (i9 < 0 || i9 >= (i10 = this.f5372e)) {
            throw new IndexOutOfBoundsException("Index: " + i9 + ", Size: " + this.f5372e);
        }
        if (i10 == 1) {
            E e10 = (E) this.f5373i;
            this.f5373i = e9;
            return e10;
        }
        Object[] objArr = (Object[]) this.f5373i;
        E e11 = (E) objArr[i9];
        objArr[i9] = e9;
        return e11;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f5372e;
    }

    @Override // java.util.List
    public void sort(Comparator<? super E> comparator) {
        int i9 = this.f5372e;
        if (i9 >= 2) {
            Arrays.sort((Object[]) this.f5373i, 0, i9, comparator);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public <T> T[] toArray(T[] tArr) {
        if (tArr == 0) {
            m6179a(4);
        }
        int length = tArr.length;
        int i9 = this.f5372e;
        if (i9 == 1) {
            if (length == 0) {
                T[] tArr2 = (T[]) ((Object[]) Array.newInstance(tArr.getClass().getComponentType(), 1));
                tArr2[0] = this.f5373i;
                return tArr2;
            }
            tArr[0] = this.f5373i;
        } else {
            if (length < i9) {
                T[] tArr3 = (T[]) Arrays.copyOf((Object[]) this.f5373i, i9, tArr.getClass());
                if (tArr3 == null) {
                    m6179a(6);
                }
                return tArr3;
            }
            if (i9 != 0) {
                System.arraycopy(this.f5373i, 0, tArr, 0, i9);
            }
        }
        int i10 = this.f5372e;
        if (length > i10) {
            tArr[i10] = 0;
        }
        return tArr;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i9, E e9) {
        int i10;
        if (i9 >= 0 && i9 <= (i10 = this.f5372e)) {
            if (i10 == 0) {
                this.f5373i = e9;
            } else if (i10 == 1 && i9 == 0) {
                this.f5373i = new Object[]{e9, this.f5373i};
            } else {
                Object[] objArr = new Object[i10 + 1];
                if (i10 == 1) {
                    objArr[0] = this.f5373i;
                } else {
                    Object[] objArr2 = (Object[]) this.f5373i;
                    System.arraycopy(objArr2, 0, objArr, 0, i9);
                    System.arraycopy(objArr2, i9, objArr, i9 + 1, this.f5372e - i9);
                }
                objArr[i9] = e9;
                this.f5373i = objArr;
            }
            this.f5372e++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("Index: " + i9 + ", Size: " + this.f5372e);
    }
}
