package n6;

/** Sets.kt */
public class X extends n6.W {
    public X() {
        super();
    }

    public static java.util.Set d() {
        n6.E item = n6.E.e;
        return item;
    }

    public static java.util.HashSet e(Object[] elements) {
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        int length = elements.length;
        int value = n6.L.d(length);
        java.util.HashSet hashSet = new java.util.HashSet(value);
        java.util.Collection collection = n6.m.n0(elements, (java.util.Collection) hashSet);
        return (java.util.HashSet) collection;
    }

    public static java.util.LinkedHashSet f(Object[] elements) {
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        int length = elements.length;
        int value = n6.L.d(length);
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet(value);
        java.util.Collection collection = n6.m.n0(elements, (java.util.Collection) linkedHashSet);
        return (java.util.LinkedHashSet) collection;
    }

    public static java.util.Set g(Object[] elements) {
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        int length = elements.length;
        int value = n6.L.d(length);
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet(value);
        java.util.Collection collection = n6.m.n0(elements, (java.util.Collection) linkedHashSet);
        return (java.util.Set) collection;
    }

    public static final java.util.Set h(java.util.Set set) {
        kotlin.jvm.internal.p.f((Object) set, "<this>");
        int value = set.size();
        if (value == 0) {
            return n6.V.d();
        }
        if (value == 1) {
            java.util.Iterator iterator = set.iterator();
            Object object = iterator.next();
            java.util.Set set2 = n6.V.c(object);
            return set2;
        }
        return set;
    }

    public static java.util.Set i(Object[] elements) {
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        int length = elements.length;
        if (length <= 0) {
            return n6.V.d();
        }
        java.util.Set set = n6.i.G0(elements);
        return set;
    }
}
