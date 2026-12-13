package p568kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10178b;
import p488t7.InterfaceC10179c;
import p488t7.InterfaceC10180d;
import p488t7.InterfaceC10181e;
import p488t7.InterfaceC10182f;
import p488t7.InterfaceC10183g;
import p488t7.InterfaceC10184h;
import p488t7.InterfaceC10185i;
import p488t7.InterfaceC10186j;
import p488t7.InterfaceC10187k;
import p488t7.InterfaceC10188l;
import p488t7.InterfaceC10189m;
import p488t7.InterfaceC10190n;
import p488t7.InterfaceC10191o;
import p488t7.InterfaceC10192p;
import p488t7.InterfaceC10193q;
import p488t7.InterfaceC10194r;
import p488t7.InterfaceC10195s;
import p488t7.InterfaceC10196t;
import p488t7.InterfaceC10197u;
import p499u7.KMarkers;
import p499u7.KMarkers2;
import p499u7.KMarkers3;
import p499u7.KMarkers4;
import p499u7.KMarkers5;
import p499u7.KMarkers6;
import p568kotlin.Function;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: kotlin.jvm.internal.M, reason: use source file name */
/* JADX INFO: compiled from: TypeIntrinsics.java */
/* JADX INFO: loaded from: classes3.dex */
public class TypeIntrinsics {
    /* JADX INFO: renamed from: a */
    public static Collection m34229a(Object obj) {
        if ((obj instanceof KMarkers) && !(obj instanceof KMarkers2)) {
            m34246r(obj, "kotlin.collections.MutableCollection");
        }
        return m34235g(obj);
    }

    /* JADX INFO: renamed from: b */
    public static Iterable m34230b(Object obj) {
        if ((obj instanceof KMarkers) && !(obj instanceof KMarkers3)) {
            m34246r(obj, "kotlin.collections.MutableIterable");
        }
        return m34236h(obj);
    }

    /* JADX INFO: renamed from: c */
    public static List m34231c(Object obj) {
        if ((obj instanceof KMarkers) && !(obj instanceof KMarkers4)) {
            m34246r(obj, "kotlin.collections.MutableList");
        }
        return m34237i(obj);
    }

    /* JADX INFO: renamed from: d */
    public static Map m34232d(Object obj) {
        if ((obj instanceof KMarkers) && !(obj instanceof KMarkers5)) {
            m34246r(obj, "kotlin.collections.MutableMap");
        }
        return m34238j(obj);
    }

    /* JADX INFO: renamed from: e */
    public static Set m34233e(Object obj) {
        if ((obj instanceof KMarkers) && !(obj instanceof KMarkers6)) {
            m34246r(obj, "kotlin.collections.MutableSet");
        }
        return m34239k(obj);
    }

    /* JADX INFO: renamed from: f */
    public static Object m34234f(Object obj, int i10) {
        if (obj != null && !m34241m(obj, i10)) {
            m34246r(obj, "kotlin.jvm.functions.Function" + i10);
        }
        return obj;
    }

    /* JADX INFO: renamed from: g */
    public static Collection m34235g(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e10) {
            throw m34245q(e10);
        }
    }

    /* JADX INFO: renamed from: h */
    public static Iterable m34236h(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e10) {
            throw m34245q(e10);
        }
    }

    /* JADX INFO: renamed from: i */
    public static List m34237i(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e10) {
            throw m34245q(e10);
        }
    }

    /* JADX INFO: renamed from: j */
    public static Map m34238j(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e10) {
            throw m34245q(e10);
        }
    }

    /* JADX INFO: renamed from: k */
    public static Set m34239k(Object obj) {
        try {
            return (Set) obj;
        } catch (ClassCastException e10) {
            throw m34245q(e10);
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m34240l(Object obj) {
        if (obj instanceof FunctionBase) {
            return ((FunctionBase) obj).getArity();
        }
        if (obj instanceof InterfaceC10177a) {
            return 0;
        }
        if (obj instanceof Function1) {
            return 1;
        }
        if (obj instanceof Function2) {
            return 2;
        }
        if (obj instanceof InterfaceC10191o) {
            return 3;
        }
        if (obj instanceof InterfaceC10192p) {
            return 4;
        }
        if (obj instanceof InterfaceC10193q) {
            return 5;
        }
        if (obj instanceof InterfaceC10194r) {
            return 6;
        }
        if (obj instanceof InterfaceC10195s) {
            return 7;
        }
        if (obj instanceof InterfaceC10196t) {
            return 8;
        }
        if (obj instanceof InterfaceC10197u) {
            return 9;
        }
        if (obj instanceof InterfaceC10178b) {
            return 10;
        }
        if (obj instanceof InterfaceC10179c) {
            return 11;
        }
        if (obj instanceof InterfaceC10180d) {
            return 12;
        }
        if (obj instanceof InterfaceC10181e) {
            return 13;
        }
        if (obj instanceof InterfaceC10182f) {
            return 14;
        }
        if (obj instanceof InterfaceC10183g) {
            return 15;
        }
        if (obj instanceof InterfaceC10184h) {
            return 16;
        }
        if (obj instanceof InterfaceC10185i) {
            return 17;
        }
        if (obj instanceof InterfaceC10186j) {
            return 18;
        }
        if (obj instanceof InterfaceC10187k) {
            return 19;
        }
        if (obj instanceof InterfaceC10188l) {
            return 20;
        }
        if (obj instanceof InterfaceC10189m) {
            return 21;
        }
        return obj instanceof InterfaceC10190n ? 22 : -1;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m34241m(Object obj, int i10) {
        return (obj instanceof Function) && m34240l(obj) == i10;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m34242n(Object obj) {
        return (obj instanceof List) && (!(obj instanceof KMarkers) || (obj instanceof KMarkers4));
    }

    /* JADX INFO: renamed from: o */
    public static boolean m34243o(Object obj) {
        return (obj instanceof Map) && (!(obj instanceof KMarkers) || (obj instanceof KMarkers5));
    }

    /* JADX INFO: renamed from: p */
    public static <T extends Throwable> T m34244p(T t10) {
        return (T) Intrinsics3.m34275o(t10, TypeIntrinsics.class.getName());
    }

    /* JADX INFO: renamed from: q */
    public static ClassCastException m34245q(ClassCastException classCastException) {
        throw ((ClassCastException) m34244p(classCastException));
    }

    /* JADX INFO: renamed from: r */
    public static void m34246r(Object obj, String str) {
        m34247s((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    /* JADX INFO: renamed from: s */
    public static void m34247s(String str) {
        throw m34245q(new ClassCastException(str));
    }
}
