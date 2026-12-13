package p387n7;

import java.util.ArrayList;
import java.util.List;
import p367l7.C6529c;
import p367l7.C6535i;
import p367l7.C6540n;
import p367l7.C6543q;
import p367l7.C6544r;
import p367l7.C6545s;
import p367l7.C6547u;
import p386n6.Iterables2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n7.f, reason: use source file name */
/* JADX INFO: compiled from: protoTypeTableUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class protoTypeTableUtil {
    /* JADX INFO: renamed from: a */
    public static final C6543q m22388a(C6543q c6543q, TypeTable typeTable) {
        Intrinsics.m19859f(c6543q, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        if (c6543q.m20830k0()) {
            return c6543q.m20813R();
        }
        if (c6543q.m20831l0()) {
            return typeTable.m22408a(c6543q.m20814S());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final List<C6543q> m22389b(C6529c c6529c, TypeTable typeTable) {
        Intrinsics.m19859f(c6529c, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        List<C6543q> listM20279y0 = c6529c.m20279y0();
        if (!(!listM20279y0.isEmpty())) {
            listM20279y0 = null;
        }
        if (listM20279y0 == null) {
            List<Integer> listM20278x0 = c6529c.m20278x0();
            Intrinsics.m19858e(listM20278x0, "getContextReceiverTypeIdList(...)");
            listM20279y0 = new ArrayList<>(Iterables2.m22336x(listM20278x0, 10));
            for (Integer num : listM20278x0) {
                Intrinsics.m19856c(num);
                listM20279y0.add(typeTable.m22408a(num.intValue()));
            }
        }
        return listM20279y0;
    }

    /* JADX INFO: renamed from: c */
    public static final List<C6543q> m22390c(C6535i c6535i, TypeTable typeTable) {
        Intrinsics.m19859f(c6535i, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        List<C6543q> listM20507Z = c6535i.m20507Z();
        if (!(!listM20507Z.isEmpty())) {
            listM20507Z = null;
        }
        if (listM20507Z == null) {
            List<Integer> listM20506Y = c6535i.m20506Y();
            Intrinsics.m19858e(listM20506Y, "getContextReceiverTypeIdList(...)");
            listM20507Z = new ArrayList<>(Iterables2.m22336x(listM20506Y, 10));
            for (Integer num : listM20506Y) {
                Intrinsics.m19856c(num);
                listM20507Z.add(typeTable.m22408a(num.intValue()));
            }
        }
        return listM20507Z;
    }

    /* JADX INFO: renamed from: d */
    public static final List<C6543q> m22391d(C6540n c6540n, TypeTable typeTable) {
        Intrinsics.m19859f(c6540n, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        List<C6543q> listM20669Y = c6540n.m20669Y();
        if (!(!listM20669Y.isEmpty())) {
            listM20669Y = null;
        }
        if (listM20669Y == null) {
            List<Integer> listM20668X = c6540n.m20668X();
            Intrinsics.m19858e(listM20668X, "getContextReceiverTypeIdList(...)");
            listM20669Y = new ArrayList<>(Iterables2.m22336x(listM20668X, 10));
            for (Integer num : listM20668X) {
                Intrinsics.m19856c(num);
                listM20669Y.add(typeTable.m22408a(num.intValue()));
            }
        }
        return listM20669Y;
    }

    /* JADX INFO: renamed from: e */
    public static final C6543q m22392e(C6544r c6544r, TypeTable typeTable) {
        Intrinsics.m19859f(c6544r, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        if (c6544r.m20929e0()) {
            C6543q c6543qM20919T = c6544r.m20919T();
            Intrinsics.m19858e(c6543qM20919T, "getExpandedType(...)");
            return c6543qM20919T;
        }
        if (c6544r.m20930f0()) {
            return typeTable.m22408a(c6544r.m20920U());
        }
        throw new IllegalStateException("No expandedType in ProtoBuf.TypeAlias".toString());
    }

    /* JADX INFO: renamed from: f */
    public static final C6543q m22393f(C6543q c6543q, TypeTable typeTable) {
        Intrinsics.m19859f(c6543q, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        if (c6543q.m20835p0()) {
            return c6543q.m20822c0();
        }
        if (c6543q.m20836q0()) {
            return typeTable.m22408a(c6543q.m20823d0());
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m22394g(C6535i c6535i) {
        Intrinsics.m19859f(c6535i, "<this>");
        return c6535i.m20529w0() || c6535i.m20530x0();
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m22395h(C6540n c6540n) {
        Intrinsics.m19859f(c6540n, "<this>");
        return c6540n.m20689t0() || c6540n.m20690u0();
    }

    /* JADX INFO: renamed from: i */
    public static final C6543q m22396i(C6529c c6529c, TypeTable typeTable) {
        Intrinsics.m19859f(c6529c, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        if (c6529c.m20267p1()) {
            return c6529c.m20235K0();
        }
        if (c6529c.m20268q1()) {
            return typeTable.m22408a(c6529c.m20236L0());
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    public static final C6543q m22397j(C6543q c6543q, TypeTable typeTable) {
        Intrinsics.m19859f(c6543q, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        if (c6543q.m20838s0()) {
            return c6543q.m20825f0();
        }
        if (c6543q.m20839t0()) {
            return typeTable.m22408a(c6543q.m20826g0());
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    public static final C6543q m22398k(C6535i c6535i, TypeTable typeTable) {
        Intrinsics.m19859f(c6535i, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        if (c6535i.m20529w0()) {
            return c6535i.m20513g0();
        }
        if (c6535i.m20530x0()) {
            return typeTable.m22408a(c6535i.m20514h0());
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public static final C6543q m22399l(C6540n c6540n, TypeTable typeTable) {
        Intrinsics.m19859f(c6540n, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        if (c6540n.m20689t0()) {
            return c6540n.m20675f0();
        }
        if (c6540n.m20690u0()) {
            return typeTable.m22408a(c6540n.m20676g0());
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static final C6543q m22400m(C6535i c6535i, TypeTable typeTable) {
        Intrinsics.m19859f(c6535i, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        if (c6535i.m20531y0()) {
            C6543q c6543qM20515i0 = c6535i.m20515i0();
            Intrinsics.m19858e(c6543qM20515i0, "getReturnType(...)");
            return c6543qM20515i0;
        }
        if (c6535i.m20532z0()) {
            return typeTable.m22408a(c6535i.m20516j0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Function".toString());
    }

    /* JADX INFO: renamed from: n */
    public static final C6543q m22401n(C6540n c6540n, TypeTable typeTable) {
        Intrinsics.m19859f(c6540n, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        if (c6540n.m20691v0()) {
            C6543q c6543qM20677h0 = c6540n.m20677h0();
            Intrinsics.m19858e(c6543qM20677h0, "getReturnType(...)");
            return c6543qM20677h0;
        }
        if (c6540n.m20692w0()) {
            return typeTable.m22408a(c6540n.m20678i0());
        }
        throw new IllegalStateException("No returnType in ProtoBuf.Property".toString());
    }

    /* JADX INFO: renamed from: o */
    public static final List<C6543q> m22402o(C6529c c6529c, TypeTable typeTable) {
        Intrinsics.m19859f(c6529c, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        List<C6543q> listM20253b1 = c6529c.m20253b1();
        if (!(!listM20253b1.isEmpty())) {
            listM20253b1 = null;
        }
        if (listM20253b1 == null) {
            List<Integer> listM20252a1 = c6529c.m20252a1();
            Intrinsics.m19858e(listM20252a1, "getSupertypeIdList(...)");
            listM20253b1 = new ArrayList<>(Iterables2.m22336x(listM20252a1, 10));
            for (Integer num : listM20252a1) {
                Intrinsics.m19856c(num);
                listM20253b1.add(typeTable.m22408a(num.intValue()));
            }
        }
        return listM20253b1;
    }

    /* JADX INFO: renamed from: p */
    public static final C6543q m22403p(C6543q.b bVar, TypeTable typeTable) {
        Intrinsics.m19859f(bVar, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        if (bVar.m20854B()) {
            return bVar.m20859y();
        }
        if (bVar.m20855C()) {
            return typeTable.m22408a(bVar.m20860z());
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    public static final C6543q m22404q(C6547u c6547u, TypeTable typeTable) {
        Intrinsics.m19859f(c6547u, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        if (c6547u.m21048S()) {
            C6543q c6543qM21042M = c6547u.m21042M();
            Intrinsics.m19858e(c6543qM21042M, "getType(...)");
            return c6543qM21042M;
        }
        if (c6547u.m21049T()) {
            return typeTable.m22408a(c6547u.m21043N());
        }
        throw new IllegalStateException("No type in ProtoBuf.ValueParameter".toString());
    }

    /* JADX INFO: renamed from: r */
    public static final C6543q m22405r(C6544r c6544r, TypeTable typeTable) {
        Intrinsics.m19859f(c6544r, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        if (c6544r.m20933i0()) {
            C6543q c6543qM20926b0 = c6544r.m20926b0();
            Intrinsics.m19858e(c6543qM20926b0, "getUnderlyingType(...)");
            return c6543qM20926b0;
        }
        if (c6544r.m20934j0()) {
            return typeTable.m22408a(c6544r.m20927c0());
        }
        throw new IllegalStateException("No underlyingType in ProtoBuf.TypeAlias".toString());
    }

    /* JADX INFO: renamed from: s */
    public static final List<C6543q> m22406s(C6545s c6545s, TypeTable typeTable) {
        Intrinsics.m19859f(c6545s, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        List<C6543q> listM20976S = c6545s.m20976S();
        if (!(!listM20976S.isEmpty())) {
            listM20976S = null;
        }
        if (listM20976S == null) {
            List<Integer> listM20975R = c6545s.m20975R();
            Intrinsics.m19858e(listM20975R, "getUpperBoundIdList(...)");
            listM20976S = new ArrayList<>(Iterables2.m22336x(listM20975R, 10));
            for (Integer num : listM20975R) {
                Intrinsics.m19856c(num);
                listM20976S.add(typeTable.m22408a(num.intValue()));
            }
        }
        return listM20976S;
    }

    /* JADX INFO: renamed from: t */
    public static final C6543q m22407t(C6547u c6547u, TypeTable typeTable) {
        Intrinsics.m19859f(c6547u, "<this>");
        Intrinsics.m19859f(typeTable, "typeTable");
        if (c6547u.m21050U()) {
            return c6547u.m21044O();
        }
        if (c6547u.m21051V()) {
            return typeTable.m22408a(c6547u.m21045P());
        }
        return null;
    }
}
