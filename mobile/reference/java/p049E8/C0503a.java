package p049E8;

import java.util.ArrayList;

/* JADX INFO: renamed from: E8.a */
/* JADX INFO: compiled from: TypeSystemContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class C0503a extends ArrayList<InterfaceC0514l> implements InterfaceC0513k {
    public C0503a(int i10) {
        super(i10);
    }

    /* JADX INFO: renamed from: a */
    public /* bridge */ boolean m3055a(InterfaceC0514l interfaceC0514l) {
        return super.contains(interfaceC0514l);
    }

    /* JADX INFO: renamed from: b */
    public /* bridge */ int m3056b() {
        return super.size();
    }

    /* JADX INFO: renamed from: c */
    public /* bridge */ int m3057c(InterfaceC0514l interfaceC0514l) {
        return super.indexOf(interfaceC0514l);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof InterfaceC0514l) {
            return m3055a((InterfaceC0514l) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public /* bridge */ int m3058d(InterfaceC0514l interfaceC0514l) {
        return super.lastIndexOf(interfaceC0514l);
    }

    /* JADX INFO: renamed from: e */
    public /* bridge */ boolean m3059e(InterfaceC0514l interfaceC0514l) {
        return super.remove(interfaceC0514l);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof InterfaceC0514l) {
            return m3057c((InterfaceC0514l) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof InterfaceC0514l) {
            return m3058d((InterfaceC0514l) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof InterfaceC0514l) {
            return m3059e((InterfaceC0514l) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return m3056b();
    }
}
