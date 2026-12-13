package p522kotlin.jvm.internal;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0108b;
import p016B6.InterfaceC0109c;
import p016B6.InterfaceC0110d;
import p016B6.InterfaceC0111e;
import p016B6.InterfaceC0112f;
import p016B6.InterfaceC0113g;
import p016B6.InterfaceC0114h;
import p016B6.InterfaceC0115i;
import p016B6.InterfaceC0116j;
import p016B6.InterfaceC0117k;
import p016B6.InterfaceC0118l;
import p016B6.InterfaceC0119m;
import p016B6.InterfaceC0120n;
import p016B6.InterfaceC0121o;
import p016B6.InterfaceC0122p;
import p016B6.InterfaceC0123q;
import p016B6.InterfaceC0124r;
import p016B6.InterfaceC0125s;
import p016B6.InterfaceC0126t;
import p016B6.InterfaceC0127u;
import p025C6.KMarkers;
import p025C6.KMarkers2;
import p025C6.KMarkers3;
import p025C6.KMarkers4;
import p025C6.KMarkers5;
import p025C6.KMarkers6;
import p522kotlin.Function;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: kotlin.jvm.internal.L, reason: use source file name */
/* JADX INFO: compiled from: TypeIntrinsics.java */
/* JADX INFO: loaded from: classes2.dex */
public class TypeIntrinsics {
    /* JADX INFO: renamed from: a */
    public static Collection m19822a(Object obj) {
        if ((obj instanceof KMarkers) && !(obj instanceof KMarkers2)) {
            m19839r(obj, "kotlin.collections.MutableCollection");
        }
        return m19828g(obj);
    }

    /* JADX INFO: renamed from: b */
    public static Iterable m19823b(Object obj) {
        if ((obj instanceof KMarkers) && !(obj instanceof KMarkers3)) {
            m19839r(obj, "kotlin.collections.MutableIterable");
        }
        return m19829h(obj);
    }

    /* JADX INFO: renamed from: c */
    public static List m19824c(Object obj) {
        if ((obj instanceof KMarkers) && !(obj instanceof KMarkers4)) {
            m19839r(obj, "kotlin.collections.MutableList");
        }
        return m19830i(obj);
    }

    /* JADX INFO: renamed from: d */
    public static Map m19825d(Object obj) {
        if ((obj instanceof KMarkers) && !(obj instanceof KMarkers5)) {
            m19839r(obj, "kotlin.collections.MutableMap");
        }
        return m19831j(obj);
    }

    /* JADX INFO: renamed from: e */
    public static Set m19826e(Object obj) {
        if ((obj instanceof KMarkers) && !(obj instanceof KMarkers6)) {
            m19839r(obj, "kotlin.collections.MutableSet");
        }
        return m19832k(obj);
    }

    /* JADX INFO: renamed from: f */
    public static Object m19827f(Object obj, int i9) {
        if (obj != null && !m19834m(obj, i9)) {
            m19839r(obj, "kotlin.jvm.functions.Function" + i9);
        }
        return obj;
    }

    /* JADX INFO: renamed from: g */
    public static Collection m19828g(Object obj) {
        try {
            return (Collection) obj;
        } catch (ClassCastException e9) {
            throw m19838q(e9);
        }
    }

    /* JADX INFO: renamed from: h */
    public static Iterable m19829h(Object obj) {
        try {
            return (Iterable) obj;
        } catch (ClassCastException e9) {
            throw m19838q(e9);
        }
    }

    /* JADX INFO: renamed from: i */
    public static List m19830i(Object obj) {
        try {
            return (List) obj;
        } catch (ClassCastException e9) {
            throw m19838q(e9);
        }
    }

    /* JADX INFO: renamed from: j */
    public static Map m19831j(Object obj) {
        try {
            return (Map) obj;
        } catch (ClassCastException e9) {
            throw m19838q(e9);
        }
    }

    /* JADX INFO: renamed from: k */
    public static Set m19832k(Object obj) {
        try {
            return (Set) obj;
        } catch (ClassCastException e9) {
            throw m19838q(e9);
        }
    }

    /* JADX INFO: renamed from: l */
    public static int m19833l(Object obj) {
        if (obj instanceof FunctionBase) {
            return ((FunctionBase) obj).getArity();
        }
        if (obj instanceof InterfaceC0107a) {
            return 0;
        }
        if (obj instanceof Function1) {
            return 1;
        }
        if (obj instanceof Function2) {
            return 2;
        }
        if (obj instanceof InterfaceC0121o) {
            return 3;
        }
        if (obj instanceof InterfaceC0122p) {
            return 4;
        }
        if (obj instanceof InterfaceC0123q) {
            return 5;
        }
        if (obj instanceof InterfaceC0124r) {
            return 6;
        }
        if (obj instanceof InterfaceC0125s) {
            return 7;
        }
        if (obj instanceof InterfaceC0126t) {
            return 8;
        }
        if (obj instanceof InterfaceC0127u) {
            return 9;
        }
        if (obj instanceof InterfaceC0108b) {
            return 10;
        }
        if (obj instanceof InterfaceC0109c) {
            return 11;
        }
        if (obj instanceof InterfaceC0110d) {
            return 12;
        }
        if (obj instanceof InterfaceC0111e) {
            return 13;
        }
        if (obj instanceof InterfaceC0112f) {
            return 14;
        }
        if (obj instanceof InterfaceC0113g) {
            return 15;
        }
        if (obj instanceof InterfaceC0114h) {
            return 16;
        }
        if (obj instanceof InterfaceC0115i) {
            return 17;
        }
        if (obj instanceof InterfaceC0116j) {
            return 18;
        }
        if (obj instanceof InterfaceC0117k) {
            return 19;
        }
        if (obj instanceof InterfaceC0118l) {
            return 20;
        }
        if (obj instanceof InterfaceC0119m) {
            return 21;
        }
        return obj instanceof InterfaceC0120n ? 22 : -1;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m19834m(Object obj, int i9) {
        return (obj instanceof Function) && m19833l(obj) == i9;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m19835n(Object obj) {
        return (obj instanceof List) && (!(obj instanceof KMarkers) || (obj instanceof KMarkers4));
    }

    /* JADX INFO: renamed from: o */
    public static boolean m19836o(Object obj) {
        return (obj instanceof Map) && (!(obj instanceof KMarkers) || (obj instanceof KMarkers5));
    }

    /* JADX INFO: renamed from: p */
    public static <T extends Throwable> T m19837p(T t9) {
        return (T) Intrinsics.m19867n(t9, TypeIntrinsics.class.getName());
    }

    /* JADX INFO: renamed from: q */
    public static ClassCastException m19838q(ClassCastException classCastException) {
        throw ((ClassCastException) m19837p(classCastException));
    }

    /* JADX INFO: renamed from: r */
    public static void m19839r(Object obj, String str) {
        m19840s((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
    }

    /* JADX INFO: renamed from: s */
    public static void m19840s(String str) {
        throw m19838q(new ClassCastException(str));
    }
}
