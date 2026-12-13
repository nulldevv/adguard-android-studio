package p390k8;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: k8.n, reason: use source file name */
/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public class LazyStringArrayList2 extends AbstractList<String> implements RandomAccess, LazyStringList2 {

    /* JADX INFO: renamed from: i */
    public static final LazyStringList2 f36642i = new LazyStringArrayList2().mo34117n();

    /* JADX INFO: renamed from: e */
    public final List<Object> f36643e;

    public LazyStringArrayList2() {
        this.f36643e = new ArrayList();
    }

    /* JADX INFO: renamed from: b */
    public static ByteString4 m34109b(Object obj) {
        if (obj instanceof ByteString4) {
            return (ByteString4) obj;
        }
        return obj instanceof String ? ByteString4.m33880g((String) obj) : ByteString4.m33878d((byte[]) obj);
    }

    /* JADX INFO: renamed from: c */
    public static String m34110c(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof ByteString4 ? ((ByteString4) obj).m33894y() : Internal3.m34091b((byte[]) obj);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i10, String str) {
        this.f36643e.add(i10, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f36643e.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public String get(int i10) {
        Object obj = this.f36643e.get(i10);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString4) {
            ByteString4 byteString4 = (ByteString4) obj;
            String strM33894y = byteString4.m33894y();
            if (byteString4.mo33887m()) {
                this.f36643e.set(i10, strM33894y);
            }
            return strM33894y;
        }
        byte[] bArr = (byte[]) obj;
        String strM34091b = Internal3.m34091b(bArr);
        if (Internal3.m34090a(bArr)) {
            this.f36643e.set(i10, strM34091b);
        }
        return strM34091b;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public String remove(int i10) {
        Object objRemove = this.f36643e.remove(i10);
        ((AbstractList) this).modCount++;
        return m34110c(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String set(int i10, String str) {
        return m34110c(this.f36643e.set(i10, str));
    }

    @Override // p390k8.LazyStringList2
    /* JADX INFO: renamed from: i */
    public List<?> mo34115i() {
        return Collections.unmodifiableList(this.f36643e);
    }

    @Override // p390k8.LazyStringList2
    /* JADX INFO: renamed from: l0 */
    public void mo34116l0(ByteString4 byteString4) {
        this.f36643e.add(byteString4);
        ((AbstractList) this).modCount++;
    }

    @Override // p390k8.LazyStringList2
    /* JADX INFO: renamed from: n */
    public LazyStringList2 mo34117n() {
        return new UnmodifiableLazyStringList2(this);
    }

    @Override // p390k8.LazyStringList2
    /* JADX INFO: renamed from: s0 */
    public ByteString4 mo34118s0(int i10) {
        Object obj = this.f36643e.get(i10);
        ByteString4 byteString4M34109b = m34109b(obj);
        if (byteString4M34109b != obj) {
            this.f36643e.set(i10, byteString4M34109b);
        }
        return byteString4M34109b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f36643e.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i10, Collection<? extends String> collection) {
        if (collection instanceof LazyStringList2) {
            collection = ((LazyStringList2) collection).mo34115i();
        }
        boolean zAddAll = this.f36643e.addAll(i10, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public LazyStringArrayList2(LazyStringList2 lazyStringList2) {
        this.f36643e = new ArrayList(lazyStringList2.size());
        addAll(lazyStringList2);
    }
}
