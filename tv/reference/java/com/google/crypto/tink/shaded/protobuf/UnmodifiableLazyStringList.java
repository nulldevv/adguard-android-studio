package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r0, reason: use source file name */
/* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
/* JADX INFO: loaded from: classes2.dex */
public class UnmodifiableLazyStringList extends AbstractList<String> implements LazyStringList, RandomAccess {

    /* JADX INFO: renamed from: e */
    public final LazyStringList f11913e;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r0$a */
    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    public class a implements ListIterator<String> {

        /* JADX INFO: renamed from: e */
        public ListIterator<String> f11914e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f11915i;

        public a(int i9) {
            this.f11915i = i9;
            this.f11914e = UnmodifiableLazyStringList.this.f11913e.listIterator(i9);
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void add(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f11914e.next();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String previous() {
            return this.f11914e.previous();
        }

        @Override // java.util.ListIterator
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void set(String str) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public boolean hasNext() {
            return this.f11914e.hasNext();
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.f11914e.hasPrevious();
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.f11914e.nextIndex();
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.f11914e.previousIndex();
        }

        @Override // java.util.ListIterator, java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.r0$b */
    /* JADX INFO: compiled from: UnmodifiableLazyStringList.java */
    public class b implements Iterator<String> {

        /* JADX INFO: renamed from: e */
        public Iterator<String> f11917e;

        public b() {
            this.f11917e = UnmodifiableLazyStringList.this.f11913e.iterator();
        }

        @Override // java.util.Iterator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            return this.f11917e.next();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f11917e.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    public UnmodifiableLazyStringList(LazyStringList lazyStringList) {
        this.f11913e = lazyStringList;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    /* JADX INFO: renamed from: D0 */
    public Object mo13012D0(int i9) {
        return this.f11913e.mo13012D0(i9);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public String get(int i9) {
        return (String) this.f11913e.get(i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    /* JADX INFO: renamed from: i */
    public List<?> mo13018i() {
        return this.f11913e.mo13018i();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public Iterator<String> iterator() {
        return new b();
    }

    @Override // java.util.AbstractList, java.util.List
    public ListIterator<String> listIterator(int i9) {
        return new a(i9);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f11913e.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    /* JADX INFO: renamed from: v0 */
    public void mo13020v0(ByteString byteString) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    /* JADX INFO: renamed from: m */
    public LazyStringList mo13019m() {
        return this;
    }
}
