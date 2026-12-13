package p335f8;

import java.util.ArrayList;
import java.util.List;
import p313d8.C7959c;
import p313d8.C7965i;
import p313d8.C7970n;
import p313d8.C7973q;
import p313d8.C7974r;
import p313d8.C7975s;
import p313d8.C7977u;
import p334f7.Iterables2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f8.f, reason: use source file name */
/* JADX INFO: compiled from: protoTypeTableUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class protoTypeTableUtil {
    /* JADX INFO: renamed from: a */
    public static final C7973q m28687a(C7973q c7973q, TypeTable typeTable) {
        Intrinsics3.m34267g(c7973q, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        if (c7973q.m27217k0()) {
            return c7973q.m27200R();
        }
        if (c7973q.m27218l0()) {
            return typeTable.m28707a(c7973q.m27201S());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final List<C7973q> m28688b(C7959c c7959c, TypeTable typeTable) {
        Intrinsics3.m34267g(c7959c, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        List<C7973q> listM26666y0 = c7959c.m26666y0();
        if (!(!listM26666y0.isEmpty())) {
            listM26666y0 = null;
        }
        if (listM26666y0 == null) {
            List<Integer> listM26665x0 = c7959c.m26665x0();
            Intrinsics3.m34266f(listM26665x0, "getContextReceiverTypeIdList(...)");
            listM26666y0 = new ArrayList<>(Iterables2.m28635x(listM26665x0, 10));
            for (Integer num : listM26665x0) {
                Intrinsics3.m34264d(num);
                listM26666y0.add(typeTable.m28707a(num.intValue()));
            }
        }
        return listM26666y0;
    }

    /* JADX INFO: renamed from: c */
    public static final List<C7973q> m28689c(C7965i c7965i, TypeTable typeTable) {
        Intrinsics3.m34267g(c7965i, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        List<C7973q> listM26894Z = c7965i.m26894Z();
        if (!(!listM26894Z.isEmpty())) {
            listM26894Z = null;
        }
        if (listM26894Z == null) {
            List<Integer> listM26893Y = c7965i.m26893Y();
            Intrinsics3.m34266f(listM26893Y, "getContextReceiverTypeIdList(...)");
            listM26894Z = new ArrayList<>(Iterables2.m28635x(listM26893Y, 10));
            for (Integer num : listM26893Y) {
                Intrinsics3.m34264d(num);
                listM26894Z.add(typeTable.m28707a(num.intValue()));
            }
        }
        return listM26894Z;
    }

    /* JADX INFO: renamed from: d */
    public static final List<C7973q> m28690d(C7970n c7970n, TypeTable typeTable) {
        Intrinsics3.m34267g(c7970n, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        List<C7973q> listM27056Y = c7970n.m27056Y();
        if (!(!listM27056Y.isEmpty())) {
            listM27056Y = null;
        }
        if (listM27056Y == null) {
            List<Integer> listM27055W = c7970n.m27055W();
            Intrinsics3.m34266f(listM27055W, "getContextReceiverTypeIdList(...)");
            listM27056Y = new ArrayList<>(Iterables2.m28635x(listM27055W, 10));
            for (Integer num : listM27055W) {
                Intrinsics3.m34264d(num);
                listM27056Y.add(typeTable.m28707a(num.intValue()));
            }
        }
        return listM27056Y;
    }

    /* JADX INFO: renamed from: e */
    public static final C7973q m28691e(C7974r c7974r, TypeTable typeTable) {
        Intrinsics3.m34267g(c7974r, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        if (c7974r.m27316e0()) {
            C7973q c7973qM27306T = c7974r.m27306T();
            Intrinsics3.m34266f(c7973qM27306T, "getExpandedType(...)");
            return c7973qM27306T;
        }
        if (c7974r.m27317f0()) {
            return typeTable.m28707a(c7974r.m27307U());
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias".toString());
    }

    /* JADX INFO: renamed from: f */
    public static final C7973q m28692f(C7973q c7973q, TypeTable typeTable) {
        Intrinsics3.m34267g(c7973q, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        if (c7973q.m27222p0()) {
            return c7973q.m27209c0();
        }
        if (c7973q.m27223q0()) {
            return typeTable.m28707a(c7973q.m27210d0());
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m28693g(C7965i c7965i) {
        Intrinsics3.m34267g(c7965i, "<this>");
        return c7965i.m26916w0() || c7965i.m26917x0();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m28694h(C7970n c7970n) {
        Intrinsics3.m34267g(c7970n, "<this>");
        return c7970n.m27076t0() || c7970n.m27077u0();
    }

    /* JADX INFO: renamed from: i */
    public static final C7973q m28695i(C7959c c7959c, TypeTable typeTable) {
        Intrinsics3.m34267g(c7959c, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        if (c7959c.m26654p1()) {
            return c7959c.m26622K0();
        }
        if (c7959c.m26655q1()) {
            return typeTable.m28707a(c7959c.m26623L0());
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final C7973q m28696j(C7973q c7973q, TypeTable typeTable) {
        Intrinsics3.m34267g(c7973q, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        if (c7973q.m27225s0()) {
            return c7973q.m27212f0();
        }
        if (c7973q.m27226t0()) {
            return typeTable.m28707a(c7973q.m27213g0());
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final C7973q m28697k(C7965i c7965i, TypeTable typeTable) {
        Intrinsics3.m34267g(c7965i, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        if (c7965i.m26916w0()) {
            return c7965i.m26900g0();
        }
        if (c7965i.m26917x0()) {
            return typeTable.m28707a(c7965i.m26901h0());
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final C7973q m28698l(C7970n c7970n, TypeTable typeTable) {
        Intrinsics3.m34267g(c7970n, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        if (c7970n.m27076t0()) {
            return c7970n.m27062f0();
        }
        if (c7970n.m27077u0()) {
            return typeTable.m28707a(c7970n.m27063g0());
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final C7973q m28699m(C7965i c7965i, TypeTable typeTable) {
        Intrinsics3.m34267g(c7965i, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        if (c7965i.m26918y0()) {
            C7973q c7973qM26902i0 = c7965i.m26902i0();
            Intrinsics3.m34266f(c7973qM26902i0, "getReturnType(...)");
            return c7973qM26902i0;
        }
        if (c7965i.m26919z0()) {
            return typeTable.m28707a(c7965i.m26903j0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function".toString());
    }

    /* JADX INFO: renamed from: n */
    public static final C7973q m28700n(C7970n c7970n, TypeTable typeTable) {
        Intrinsics3.m34267g(c7970n, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        if (c7970n.m27078v0()) {
            C7973q c7973qM27064h0 = c7970n.m27064h0();
            Intrinsics3.m34266f(c7973qM27064h0, "getReturnType(...)");
            return c7973qM27064h0;
        }
        if (c7970n.m27079w0()) {
            return typeTable.m28707a(c7970n.m27065i0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property".toString());
    }

    /* JADX INFO: renamed from: o */
    public static final List<C7973q> m28701o(C7959c c7959c, TypeTable typeTable) {
        Intrinsics3.m34267g(c7959c, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        List<C7973q> listM26640b1 = c7959c.m26640b1();
        if (!(!listM26640b1.isEmpty())) {
            listM26640b1 = null;
        }
        if (listM26640b1 == null) {
            List<Integer> listM26639a1 = c7959c.m26639a1();
            Intrinsics3.m34266f(listM26639a1, "getSupertypeIdList(...)");
            listM26640b1 = new ArrayList<>(Iterables2.m28635x(listM26639a1, 10));
            for (Integer num : listM26639a1) {
                Intrinsics3.m34264d(num);
                listM26640b1.add(typeTable.m28707a(num.intValue()));
            }
        }
        return listM26640b1;
    }

    /* JADX INFO: renamed from: p */
    public static final C7973q m28702p(C7973q.b bVar, TypeTable typeTable) {
        Intrinsics3.m34267g(bVar, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        if (bVar.m27241B()) {
            return bVar.m27246y();
        }
        if (bVar.m27242C()) {
            return typeTable.m28707a(bVar.m27247z());
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static final C7973q m28703q(C7977u c7977u, TypeTable typeTable) {
        Intrinsics3.m34267g(c7977u, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        if (c7977u.m27435S()) {
            C7973q c7973qM27429M = c7977u.m27429M();
            Intrinsics3.m34266f(c7973qM27429M, "getType(...)");
            return c7973qM27429M;
        }
        if (c7977u.m27436T()) {
            return typeTable.m28707a(c7977u.m27430N());
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter".toString());
    }

    /* JADX INFO: renamed from: r */
    public static final C7973q m28704r(C7974r c7974r, TypeTable typeTable) {
        Intrinsics3.m34267g(c7974r, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        if (c7974r.m27320i0()) {
            C7973q c7973qM27313b0 = c7974r.m27313b0();
            Intrinsics3.m34266f(c7973qM27313b0, "getUnderlyingType(...)");
            return c7973qM27313b0;
        }
        if (c7974r.m27321j0()) {
            return typeTable.m28707a(c7974r.m27314c0());
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias".toString());
    }

    /* JADX INFO: renamed from: s */
    public static final List<C7973q> m28705s(C7975s c7975s, TypeTable typeTable) {
        Intrinsics3.m34267g(c7975s, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        List<C7973q> listM27363S = c7975s.m27363S();
        if (!(!listM27363S.isEmpty())) {
            listM27363S = null;
        }
        if (listM27363S == null) {
            List<Integer> listM27362R = c7975s.m27362R();
            Intrinsics3.m34266f(listM27362R, "getUpperBoundIdList(...)");
            listM27363S = new ArrayList<>(Iterables2.m28635x(listM27362R, 10));
            for (Integer num : listM27362R) {
                Intrinsics3.m34264d(num);
                listM27363S.add(typeTable.m28707a(num.intValue()));
            }
        }
        return listM27363S;
    }

    /* JADX INFO: renamed from: t */
    public static final C7973q m28706t(C7977u c7977u, TypeTable typeTable) {
        Intrinsics3.m34267g(c7977u, "<this>");
        Intrinsics3.m34267g(typeTable, "typeTable");
        if (c7977u.m27437U()) {
            return c7977u.m27431O();
        }
        if (c7977u.m27438V()) {
            return typeTable.m28707a(c7977u.m27432P());
        }
        return null;
    }
}
