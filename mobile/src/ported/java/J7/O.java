package J7;

/** PackageFragmentProvider.kt */
public final class O {
    private O() {}

    public static final void a(J7.M item, i8.c fqName, java.util.Collection packageFragments) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        kotlin.jvm.internal.p.g((Object) packageFragments, "packageFragments");
        boolean flag = item instanceof J7.P;
        if (!flag) {
            java.util.List list = item.a(fqName);
            packageFragments.addAll((java.util.Collection) list);
            return;
        }
        J7.P item2 = (J7.P) item;
        item2.b(fqName, packageFragments);
    }

    public static final boolean b(J7.M item, i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        boolean flag = item instanceof J7.P;
        if (!flag) {
            java.util.List list = J7.O.c(item, fqName);
            return list.isEmpty();
        }
        J7.P item2 = (J7.P) item;
        boolean flag2 = item2.c(fqName);
        return flag2;
    }

    public static final java.util.List c(J7.M item, i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        J7.O.a(item, fqName, (java.util.Collection) arrayList);
        return arrayList;
    }
}
