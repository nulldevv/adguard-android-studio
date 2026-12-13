package com.google.crypto.tink.shaded.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.H, reason: use source file name */
/* JADX INFO: compiled from: ListFieldSchema.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ListFieldSchema {

    /* JADX INFO: renamed from: a */
    public static final ListFieldSchema f26140a;

    /* JADX INFO: renamed from: b */
    public static final ListFieldSchema f26141b;

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.H$b */
    /* JADX INFO: compiled from: ListFieldSchema.java */
    public static final class b extends ListFieldSchema {

        /* JADX INFO: renamed from: c */
        public static final Class<?> f26142c = Collections.unmodifiableList(Collections.emptyList()).getClass();

        public b() {
            super();
        }

        /* JADX INFO: renamed from: f */
        public static <E> List<E> m25005f(Object obj, long j10) {
            return (List) UnsafeUtil.m25729C(obj, j10);
        }

        /* JADX INFO: renamed from: g */
        public static <L> List<L> m25006g(Object obj, long j10, int i10) {
            Object obj2;
            List<L> listMo24966D;
            List<L> listM25005f = m25005f(obj, j10);
            if (listM25005f.isEmpty()) {
                if (listM25005f instanceof LazyStringList) {
                    listMo24966D = new LazyStringArrayList(i10);
                } else {
                    listMo24966D = ((listM25005f instanceof PrimitiveNonBoxingCollection) && (listM25005f instanceof Internal2.i)) ? ((Internal2.i) listM25005f).mo24966D(i10) : new ArrayList<>(i10);
                }
                UnsafeUtil.m25744R(obj, j10, listMo24966D);
                return listMo24966D;
            }
            if (f26142c.isAssignableFrom(listM25005f.getClass())) {
                ArrayList arrayList = new ArrayList(listM25005f.size() + i10);
                arrayList.addAll(listM25005f);
                UnsafeUtil.m25744R(obj, j10, arrayList);
                obj2 = arrayList;
            } else {
                if (!(listM25005f instanceof UnmodifiableLazyStringList)) {
                    if (!(listM25005f instanceof PrimitiveNonBoxingCollection) || !(listM25005f instanceof Internal2.i)) {
                        return listM25005f;
                    }
                    Internal2.i iVar = (Internal2.i) listM25005f;
                    if (iVar.mo24967P0()) {
                        return listM25005f;
                    }
                    Internal2.i iVarMo24966D = iVar.mo24966D(listM25005f.size() + i10);
                    UnsafeUtil.m25744R(obj, j10, iVarMo24966D);
                    return iVarMo24966D;
                }
                LazyStringArrayList lazyStringArrayList = new LazyStringArrayList(listM25005f.size() + i10);
                lazyStringArrayList.addAll((UnmodifiableLazyStringList) listM25005f);
                UnsafeUtil.m25744R(obj, j10, lazyStringArrayList);
                obj2 = lazyStringArrayList;
            }
            return (List<L>) obj2;
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: c */
        public void mo25002c(Object obj, long j10) {
            Object objUnmodifiableList;
            List list = (List) UnsafeUtil.m25729C(obj, j10);
            if (list instanceof LazyStringList) {
                objUnmodifiableList = ((LazyStringList) list).mo24998n();
            } else {
                if (f26142c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof PrimitiveNonBoxingCollection) && (list instanceof Internal2.i)) {
                    Internal2.i iVar = (Internal2.i) list;
                    if (iVar.mo24967P0()) {
                        iVar.mo24968v();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            UnsafeUtil.m25744R(obj, j10, objUnmodifiableList);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: d */
        public <E> void mo25003d(Object obj, Object obj2, long j10) {
            List listM25005f = m25005f(obj2, j10);
            List listM25006g = m25006g(obj, j10, listM25005f.size());
            int size = listM25006g.size();
            int size2 = listM25005f.size();
            if (size > 0 && size2 > 0) {
                listM25006g.addAll(listM25005f);
            }
            if (size > 0) {
                listM25005f = listM25006g;
            }
            UnsafeUtil.m25744R(obj, j10, listM25005f);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: e */
        public <L> List<L> mo25004e(Object obj, long j10) {
            return m25006g(obj, j10, 10);
        }
    }

    /* JADX INFO: renamed from: com.google.crypto.tink.shaded.protobuf.H$c */
    /* JADX INFO: compiled from: ListFieldSchema.java */
    public static final class c extends ListFieldSchema {
        public c() {
            super();
        }

        /* JADX INFO: renamed from: f */
        public static <E> Internal2.i<E> m25007f(Object obj, long j10) {
            return (Internal2.i) UnsafeUtil.m25729C(obj, j10);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: c */
        public void mo25002c(Object obj, long j10) {
            m25007f(obj, j10).mo24968v();
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: d */
        public <E> void mo25003d(Object obj, Object obj2, long j10) {
            Internal2.i iVarM25007f = m25007f(obj, j10);
            Internal2.i iVarM25007f2 = m25007f(obj2, j10);
            int size = iVarM25007f.size();
            int size2 = iVarM25007f2.size();
            if (size > 0 && size2 > 0) {
                if (!iVarM25007f.mo24967P0()) {
                    iVarM25007f = iVarM25007f.mo24966D(size2 + size);
                }
                iVarM25007f.addAll(iVarM25007f2);
            }
            if (size > 0) {
                iVarM25007f2 = iVarM25007f;
            }
            UnsafeUtil.m25744R(obj, j10, iVarM25007f2);
        }

        @Override // com.google.crypto.tink.shaded.protobuf.ListFieldSchema
        /* JADX INFO: renamed from: e */
        public <L> List<L> mo25004e(Object obj, long j10) {
            Internal2.i iVarM25007f = m25007f(obj, j10);
            if (iVarM25007f.mo24967P0()) {
                return iVarM25007f;
            }
            int size = iVarM25007f.size();
            Internal2.i iVarMo24966D = iVarM25007f.mo24966D(size == 0 ? 10 : size * 2);
            UnsafeUtil.m25744R(obj, j10, iVarMo24966D);
            return iVarMo24966D;
        }
    }

    static {
        f26140a = new b();
        f26141b = new c();
    }

    public ListFieldSchema() {
    }

    /* JADX INFO: renamed from: a */
    public static ListFieldSchema m25000a() {
        return f26140a;
    }

    /* JADX INFO: renamed from: b */
    public static ListFieldSchema m25001b() {
        return f26141b;
    }

    /* JADX INFO: renamed from: c */
    public abstract void mo25002c(Object obj, long j10);

    /* JADX INFO: renamed from: d */
    public abstract <L> void mo25003d(Object obj, Object obj2, long j10);

    /* JADX INFO: renamed from: e */
    public abstract <L> List<L> mo25004e(Object obj, long j10);
}
