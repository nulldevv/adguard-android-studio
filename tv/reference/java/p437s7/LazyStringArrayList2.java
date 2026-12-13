package p437s7;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: renamed from: s7.n, reason: use source file name */
/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes3.dex */
public class LazyStringArrayList2 extends AbstractList<String> implements RandomAccess, LazyStringList2 {

    /* JADX INFO: renamed from: i */
    public static final LazyStringList2 f20321i = new LazyStringArrayList2().mo24177m();

    /* JADX INFO: renamed from: e */
    public final List<Object> f20322e;

    public LazyStringArrayList2() {
        this.f20322e = new ArrayList();
    }

    /* JADX INFO: renamed from: b */
    public static ByteString4 m24169b(Object obj) {
        if (obj instanceof ByteString4) {
            return (ByteString4) obj;
        }
        return obj instanceof String ? ByteString4.m23940g((String) obj) : ByteString4.m23938d((byte[]) obj);
    }

    /* JADX INFO: renamed from: c */
    public static String m24170c(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof ByteString4 ? ((ByteString4) obj).m23954y() : Internal3.m24151b((byte[]) obj);
    }

    @Override // p437s7.LazyStringList2
    /* JADX INFO: renamed from: A0 */
    public void mo24171A0(ByteString4 byteString4) {
        this.f20322e.add(byteString4);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void add(int i9, String str) {
        this.f20322e.add(i9, str);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        this.f20322e.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public String get(int i9) {
        Object obj = this.f20322e.get(i9);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof ByteString4) {
            ByteString4 byteString4 = (ByteString4) obj;
            String strM23954y = byteString4.m23954y();
            if (byteString4.mo23947n()) {
                this.f20322e.set(i9, strM23954y);
            }
            return strM23954y;
        }
        byte[] bArr = (byte[]) obj;
        String strM24151b = Internal3.m24151b(bArr);
        if (Internal3.m24150a(bArr)) {
            this.f20322e.set(i9, strM24151b);
        }
        return strM24151b;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public String remove(int i9) {
        Object objRemove = this.f20322e.remove(i9);
        ((AbstractList) this).modCount++;
        return m24170c(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String set(int i9, String str) {
        return m24170c(this.f20322e.set(i9, str));
    }

    @Override // p437s7.LazyStringList2
    /* JADX INFO: renamed from: i */
    public List<?> mo24176i() {
        return Collections.unmodifiableList(this.f20322e);
    }

    @Override // p437s7.LazyStringList2
    /* JADX INFO: renamed from: m */
    public LazyStringList2 mo24177m() {
        return new UnmodifiableLazyStringList2(this);
    }

    @Override // p437s7.LazyStringList2
    /* JADX INFO: renamed from: s0 */
    public ByteString4 mo24178s0(int i9) {
        Object obj = this.f20322e.get(i9);
        ByteString4 byteString4M24169b = m24169b(obj);
        if (byteString4M24169b != obj) {
            this.f20322e.set(i9, byteString4M24169b);
        }
        return byteString4M24169b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f20322e.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public boolean addAll(int i9, Collection<? extends String> collection) {
        if (collection instanceof LazyStringList2) {
            collection = ((LazyStringList2) collection).mo24176i();
        }
        boolean zAddAll = this.f20322e.addAll(i9, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    public LazyStringArrayList2(LazyStringList2 lazyStringList2) {
        this.f20322e = new ArrayList(lazyStringList2.size());
        addAll(lazyStringList2);
    }
}
