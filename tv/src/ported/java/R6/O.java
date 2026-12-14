package R6;

/** PackageFragmentProvider.kt */
public final class O {
    private O() {}

    public static final void a(R6.M item, q7.c fqName, java.util.Collection packageFragments) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        kotlin.jvm.internal.p.f((Object) packageFragments, "packageFragments");
        boolean flag = item instanceof R6.P;
        if (!flag) {
            java.util.List list = item.b(fqName);
            packageFragments.addAll((java.util.Collection) list);
            return;
        }
        R6.P item2 = (R6.P) item;
        item2.a(fqName, packageFragments);
    }

    public static final boolean b(R6.M item, q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        boolean flag = item instanceof R6.P;
        if (!flag) {
            java.util.List list = R6.O.c(item, fqName);
            return list.isEmpty();
        }
        R6.P item2 = (R6.P) item;
        boolean flag2 = item2.c(fqName);
        return flag2;
    }

    public static final java.util.List c(R6.M item, q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        R6.O.a(item, fqName, (java.util.Collection) arrayList);
        return arrayList;
    }
}
