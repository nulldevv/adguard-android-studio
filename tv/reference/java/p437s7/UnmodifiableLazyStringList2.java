package p437s7;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: s7.x, reason: use source file name */
/* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
/* JADX INFO: loaded from: classes3.dex */
public class UnmodifiableLazyStringList2 extends AbstractList<String> implements RandomAccess, LazyStringList2 {

    /* JADX INFO: renamed from: e */
    public final LazyStringList2 f20365e;

    /* JADX INFO: renamed from: s7.x$a */
    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    public class a implements ListIterator<String> {

        /* JADX INFO: renamed from: e */
        public ListIterator<String> f20366e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f20367i;

        public a(int i9) {
            this.f20367i = i9;
            this.f20366e = UnmodifiableLazyStringList2.this.f20365e.listIterator(i9);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f20366e.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f20366e.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f20366e.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f20366e.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f20366e.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f20366e.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: s7.x$b */
    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    public class b implements Iterator<String> {

        /* JADX INFO: renamed from: e */
        public Iterator<String> f20369e;

        public b() {
            this.f20369e = UnmodifiableLazyStringList2.this.f20365e.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f20369e.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f20369e.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public UnmodifiableLazyStringList2(LazyStringList2 lazyStringList2) {
        this.f20365e = lazyStringList2;
    }

    @Override // p437s7.LazyStringList2
    /* JADX INFO: renamed from: A0 */
    public void mo24171A0(ByteString4 byteString4) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get(int i9) {
        return this.f20365e.get(i9);
    }

    @Override // p437s7.LazyStringList2
    /* JADX INFO: renamed from: i */
    public List<?> mo24176i() {
        return this.f20365e.mo24176i();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i9) {
        return new a(i9);
    }

    @Override // p437s7.LazyStringList2
    /* JADX INFO: renamed from: s0 */
    public ByteString4 mo24178s0(int i9) {
        return this.f20365e.mo24178s0(i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20365e.size();
    }

    @Override // p437s7.LazyStringList2
    /* JADX INFO: renamed from: m */
    public LazyStringList2 mo24177m() {
        return this;
    }
}
