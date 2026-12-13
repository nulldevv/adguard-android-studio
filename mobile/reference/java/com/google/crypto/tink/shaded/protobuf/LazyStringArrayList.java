package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.F, reason: use source file name */
/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public class LazyStringArrayList extends AbstractProtobufList<String> implements LazyStringList, RandomAccess {

    /* JADX INFO: renamed from: j */
    public static final LazyStringArrayList f26137j;

    /* JADX INFO: renamed from: k */
    public static final LazyStringList f26138k;

    /* JADX INFO: renamed from: i */
    public final List<Object> f26139i;

    static {
        LazyStringArrayList lazyStringArrayList = new LazyStringArrayList();
        f26137j = lazyStringArrayList;
        lazyStringArrayList.mo24968v();
        f26138k = lazyStringArrayList;
    }

    public LazyStringArrayList() {
        this(10);
    }

    /* JADX INFO: renamed from: c */
    public static String m24990c(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof ByteString3 ? ((ByteString3) obj).m25303A() : Internal2.m24963j((byte[]) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    /* JADX INFO: renamed from: I0 */
    public Object mo24991I0(int i10) {
        return this.f26139i.get(i10);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: P0 */
    public /* bridge */ /* synthetic */ boolean mo24967P0() {
        return super.mo24967P0();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i10, String str) {
        m25182a();
        this.f26139i.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m25182a();
        this.f26139i.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        Object obj = this.f26139i.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString3) {
            ByteString3 byteString3 = (ByteString3) obj;
            String strM25303A = byteString3.m25303A();
            if (byteString3.mo25309l()) {
                this.f26139i.set(i10, strM25303A);
            }
            return strM25303A;
        }
        byte[] bArr = (byte[]) obj;
        String strM24963j = Internal2.m24963j(bArr);
        if (Internal2.m24960g(bArr)) {
            this.f26139i.set(i10, strM24963j);
        }
        return strM24963j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public LazyStringArrayList mo24966D(int i10) {
        if (i10 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i10);
        arrayList.addAll(this.f26139i);
        return new LazyStringArrayList((ArrayList<Object>) arrayList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String remove(int i10) {
        m25182a();
        Object objRemove = this.f26139i.remove(i10);
        ((AbstractList) this).modCount++;
        return m24990c(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public String set(int i10, String str) {
        m25182a();
        return m24990c(this.f26139i.set(i10, str));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    /* JADX INFO: renamed from: i */
    public List<?> mo24997i() {
        return Collections.unmodifiableList(this.f26139i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    /* JADX INFO: renamed from: n */
    public LazyStringList mo24998n() {
        return mo24967P0() ? new UnmodifiableLazyStringList(this) : this;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean removeAll(Collection collection) {
        return super.removeAll(collection);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean retainAll(Collection collection) {
        return super.retainAll(collection);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f26139i.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    /* JADX INFO: renamed from: x0 */
    public void mo24999x0(ByteString3 byteString3) {
        m25182a();
        this.f26139i.add(byteString3);
        ((AbstractList) this).modCount++;
    }

    public LazyStringArrayList(int i10) {
        this((ArrayList<Object>) new ArrayList(i10));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends String> collection) {
        m25182a();
        if (collection instanceof LazyStringList) {
            collection = ((LazyStringList) collection).mo24997i();
        }
        boolean zAddAll = this.f26139i.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public LazyStringArrayList(ArrayList<Object> arrayList) {
        this.f26139i = arrayList;
    }
}
