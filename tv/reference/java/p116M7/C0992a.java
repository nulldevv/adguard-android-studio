package p116M7;

import java.util.ArrayList;

/* JADX INFO: renamed from: M7.a */
/* JADX INFO: compiled from: TypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0992a extends ArrayList<InterfaceC1003l> implements InterfaceC1002k {
    public C0992a(int i9) {
        super(i9);
    }

    /* JADX INFO: renamed from: a */
    public /* bridge */ boolean m4256a(InterfaceC1003l interfaceC1003l) {
        return super.contains(interfaceC1003l);
    }

    /* JADX INFO: renamed from: b */
    public /* bridge */ int m4257b() {
        return super.size();
    }

    /* JADX INFO: renamed from: c */
    public /* bridge */ int m4258c(InterfaceC1003l interfaceC1003l) {
        return super.indexOf(interfaceC1003l);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof InterfaceC1003l) {
            return m4256a((InterfaceC1003l) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public /* bridge */ int m4259d(InterfaceC1003l interfaceC1003l) {
        return super.lastIndexOf(interfaceC1003l);
    }

    /* JADX INFO: renamed from: e */
    public /* bridge */ boolean m4260e(InterfaceC1003l interfaceC1003l) {
        return super.remove(interfaceC1003l);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof InterfaceC1003l) {
            return m4258c((InterfaceC1003l) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof InterfaceC1003l) {
            return m4259d((InterfaceC1003l) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof InterfaceC1003l) {
            return m4260e((InterfaceC1003l) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return m4257b();
    }
}
