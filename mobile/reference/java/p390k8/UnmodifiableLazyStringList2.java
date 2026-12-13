package p390k8;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: k8.x, reason: use source file name */
/* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
/* JADX INFO: loaded from: classes3.dex */
public class UnmodifiableLazyStringList2 extends AbstractList<String> implements RandomAccess, LazyStringList2 {

    /* JADX INFO: renamed from: e */
    public final LazyStringList2 f36686e;

    /* JADX INFO: renamed from: k8.x$a */
    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    public class a implements ListIterator<String> {

        /* JADX INFO: renamed from: e */
        public ListIterator<String> f36687e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f36688i;

        public a(int i10) {
            this.f36688i = i10;
            this.f36687e = UnmodifiableLazyStringList2.this.f36686e.listIterator(i10);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f36687e.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f36687e.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f36687e.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f36687e.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f36687e.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f36687e.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: k8.x$b */
    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    public class b implements Iterator<String> {

        /* JADX INFO: renamed from: e */
        public Iterator<String> f36690e;

        public b() {
            this.f36690e = UnmodifiableLazyStringList2.this.f36686e.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f36690e.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f36690e.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public UnmodifiableLazyStringList2(LazyStringList2 lazyStringList2) {
        this.f36686e = lazyStringList2;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        return this.f36686e.get(i10);
    }

    @Override // p390k8.LazyStringList2
    /* JADX INFO: renamed from: i */
    public List<?> mo34115i() {
        return this.f36686e.mo34115i();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // p390k8.LazyStringList2
    /* JADX INFO: renamed from: l0 */
    public void mo34116l0(ByteString4 byteString4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i10) {
        return new a(i10);
    }

    @Override // p390k8.LazyStringList2
    /* JADX INFO: renamed from: s0 */
    public ByteString4 mo34118s0(int i10) {
        return this.f36686e.mo34118s0(i10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f36686e.size();
    }

    @Override // p390k8.LazyStringList2
    /* JADX INFO: renamed from: n */
    public LazyStringList2 mo34117n() {
        return this;
    }
}
