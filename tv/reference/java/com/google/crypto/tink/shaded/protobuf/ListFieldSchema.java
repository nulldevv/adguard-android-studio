package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.H, reason: use source file name */
/* JADX INFO: compiled from: ListFieldSchema.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ListFieldSchema {

    /* JADX INFO: renamed from: a */
    public static final ListFieldSchema f11753a;

    /* JADX INFO: renamed from: b */
    public static final ListFieldSchema f11754b;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.H$b */
    /* JADX INFO: compiled from: ListFieldSchema.java */
    public static final class b extends ListFieldSchema {

        /* JADX INFO: renamed from: c */
        public static final Class<?> f11755c = Collections.unmodifiableList(Collections.emptyList()).getClass();

        public b() {
            super();
        }

        /* JADX INFO: renamed from: f */
        public static <E> List<E> m13026f(Object obj, long j9) {
            return (List) UnsafeUtil.m13750C(obj, j9);
        }

        /* JADX INFO: renamed from: g */
        public static <L> List<L> m13027g(Object obj, long j9, int i9) {
            Object obj2;
            List<L> listMo12987B;
            List<L> listM13026f = m13026f(obj, j9);
            if (listM13026f.isEmpty()) {
                if (listM13026f instanceof LazyStringList) {
                    listMo12987B = new LazyStringArrayList(i9);
                } else {
                    listMo12987B = ((listM13026f instanceof PrimitiveNonBoxingCollection) && (listM13026f instanceof Internal2.i)) ? ((Internal2.i) listM13026f).mo12987B(i9) : new ArrayList<>(i9);
                }
                UnsafeUtil.m13765R(obj, j9, listMo12987B);
                return listMo12987B;
            }
            if (f11755c.isAssignableFrom(listM13026f.getClass())) {
                ArrayList arrayList = new ArrayList(listM13026f.size() + i9);
                arrayList.addAll(listM13026f);
                UnsafeUtil.m13765R(obj, j9, arrayList);
                obj2 = arrayList;
            } else {
                if (!(listM13026f instanceof UnmodifiableLazyStringList)) {
                    if (!(listM13026f instanceof PrimitiveNonBoxingCollection) || !(listM13026f instanceof Internal2.i)) {
                        return listM13026f;
                    }
                    Internal2.i iVar = (Internal2.i) listM13026f;
                    if (iVar.mo12988H0()) {
                        return listM13026f;
                    }
                    Internal2.i iVarMo12987B = iVar.mo12987B(listM13026f.size() + i9);
                    UnsafeUtil.m13765R(obj, j9, iVarMo12987B);
                    return iVarMo12987B;
                }
                LazyStringArrayList lazyStringArrayList = new LazyStringArrayList(listM13026f.size() + i9);
                lazyStringArrayList.addAll((UnmodifiableLazyStringList) listM13026f);
                UnsafeUtil.m13765R(obj, j9, lazyStringArrayList);
                obj2 = lazyStringArrayList;
            }
            return (List<L>) obj2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: c */
        public void mo13023c(Object obj, long j9) {
            Object objUnmodifiableList;
            List list = (List) UnsafeUtil.m13750C(obj, j9);
            if (list instanceof LazyStringList) {
                objUnmodifiableList = ((LazyStringList) list).mo13019m();
            } else {
                if (f11755c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof PrimitiveNonBoxingCollection) && (list instanceof Internal2.i)) {
                    Internal2.i iVar = (Internal2.i) list;
                    if (iVar.mo12988H0()) {
                        iVar.mo12989u();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            UnsafeUtil.m13765R(obj, j9, objUnmodifiableList);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: d */
        public <E> void mo13024d(Object obj, Object obj2, long j9) {
            List listM13026f = m13026f(obj2, j9);
            List listM13027g = m13027g(obj, j9, listM13026f.size());
            int size = listM13027g.size();
            int size2 = listM13026f.size();
            if (size > 0 && size2 > 0) {
                listM13027g.addAll(listM13026f);
            }
            if (size > 0) {
                listM13026f = listM13027g;
            }
            UnsafeUtil.m13765R(obj, j9, listM13026f);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: e */
        public <L> List<L> mo13025e(Object obj, long j9) {
            return m13027g(obj, j9, 10);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.H$c */
    /* JADX INFO: compiled from: ListFieldSchema.java */
    public static final class c extends ListFieldSchema {
        public c() {
            super();
        }

        /* JADX INFO: renamed from: f */
        public static <E> Internal2.i<E> m13028f(Object obj, long j9) {
            return (Internal2.i) UnsafeUtil.m13750C(obj, j9);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: c */
        public void mo13023c(Object obj, long j9) {
            m13028f(obj, j9).mo12989u();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: d */
        public <E> void mo13024d(Object obj, Object obj2, long j9) {
            Internal2.i iVarM13028f = m13028f(obj, j9);
            Internal2.i iVarM13028f2 = m13028f(obj2, j9);
            int size = iVarM13028f.size();
            int size2 = iVarM13028f2.size();
            if (size > 0 && size2 > 0) {
                if (!iVarM13028f.mo12988H0()) {
                    iVarM13028f = iVarM13028f.mo12987B(size2 + size);
                }
                iVarM13028f.addAll(iVarM13028f2);
            }
            if (size > 0) {
                iVarM13028f2 = iVarM13028f;
            }
            UnsafeUtil.m13765R(obj, j9, iVarM13028f2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: e */
        public <L> List<L> mo13025e(Object obj, long j9) {
            Internal2.i iVarM13028f = m13028f(obj, j9);
            if (iVarM13028f.mo12988H0()) {
                return iVarM13028f;
            }
            int size = iVarM13028f.size();
            Internal2.i iVarMo12987B = iVarM13028f.mo12987B(size == 0 ? 10 : size * 2);
            UnsafeUtil.m13765R(obj, j9, iVarMo12987B);
            return iVarMo12987B;
        }
    }

    static {
        f11753a = new b();
        f11754b = new c();
    }

    public ListFieldSchema() {
    }

    /* JADX INFO: renamed from: a */
    public static ListFieldSchema m13021a() {
        return f11753a;
    }

    /* JADX INFO: renamed from: b */
    public static ListFieldSchema m13022b() {
        return f11754b;
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo13023c(Object obj, long j9);

    /* JADX INFO: renamed from: d */
    public abstract <L> void mo13024d(Object obj, Object obj2, long j9);

    /* JADX INFO: renamed from: e */
    public abstract <L> List<L> mo13025e(Object obj, long j9);
}
