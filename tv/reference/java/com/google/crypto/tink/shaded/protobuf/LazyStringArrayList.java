package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.F, reason: use source file name */
/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
public class LazyStringArrayList extends AbstractProtobufList<String> implements LazyStringList, RandomAccess {

    /* JADX INFO: renamed from: j */
    public static final LazyStringArrayList f11750j;

    /* JADX INFO: renamed from: k */
    public static final LazyStringList f11751k;

    /* JADX INFO: renamed from: i */
    public final List<Object> f11752i;

    static {
        LazyStringArrayList lazyStringArrayList = new LazyStringArrayList();
        f11750j = lazyStringArrayList;
        lazyStringArrayList.mo12989u();
        f11751k = lazyStringArrayList;
    }

    public LazyStringArrayList() {
        this(10);
    }

    /* JADX INFO: renamed from: c */
    public static String m13011c(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof ByteString ? ((ByteString) obj).m13324A() : Internal2.m12984j((byte[]) obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    /* JADX INFO: renamed from: D0 */
    public Object mo13012D0(int i9) {
        return this.f11752i.get(i9);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: H0 */
    public /* bridge */ /* synthetic */ boolean mo12988H0() {
        return super.mo12988H0();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i9, String str) {
        m13203a();
        this.f11752i.add(i9, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        m13203a();
        this.f11752i.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public String get(int i9) {
        Object obj = this.f11752i.get(i9);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString) {
            ByteString byteString = (ByteString) obj;
            String strM13324A = byteString.m13324A();
            if (byteString.mo13330l()) {
                this.f11752i.set(i9, strM13324A);
            }
            return strM13324A;
        }
        byte[] bArr = (byte[]) obj;
        String strM12984j = Internal2.m12984j(bArr);
        if (Internal2.m12981g(bArr)) {
            this.f11752i.set(i9, strM12984j);
        }
        return strM12984j;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.Internal2.i
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public LazyStringArrayList mo12987B(int i9) {
        if (i9 < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i9);
        arrayList.addAll(this.f11752i);
        return new LazyStringArrayList((ArrayList<Object>) arrayList);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String remove(int i9) {
        m13203a();
        Object objRemove = this.f11752i.remove(i9);
        ((AbstractList) this).modCount++;
        return m13011c(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public String set(int i9, String str) {
        m13203a();
        return m13011c(this.f11752i.set(i9, str));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ int hashCode() {
        return super.hashCode();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    /* JADX INFO: renamed from: i */
    public List<?> mo13018i() {
        return Collections.unmodifiableList(this.f11752i);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    /* JADX INFO: renamed from: m */
    public LazyStringList mo13019m() {
        return mo12988H0() ? new UnmodifiableLazyStringList(this) : this;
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
        return this.f11752i.size();
    }

    @Override // com.google.crypto.tink.shaded.protobuf.LazyStringList
    /* JADX INFO: renamed from: v0 */
    public void mo13020v0(ByteString byteString) {
        m13203a();
        this.f11752i.add(byteString);
        ((AbstractList) this).modCount++;
    }

    public LazyStringArrayList(int i9) {
        this((ArrayList<Object>) new ArrayList(i9));
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean add(Object obj) {
        return super.add(obj);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractList, java.util.List
    public boolean addAll(int i9, Collection<? extends String> collection) {
        m13203a();
        if (collection instanceof LazyStringList) {
            collection = ((LazyStringList) collection).mo13018i();
        }
        boolean zAddAll = this.f11752i.addAll(i9, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractProtobufList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public /* bridge */ /* synthetic */ boolean remove(Object obj) {
        return super.remove(obj);
    }

    public LazyStringArrayList(ArrayList<Object> arrayList) {
        this.f11752i = arrayList;
    }
}
