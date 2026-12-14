package t2;

/** FilterExtensions.kt */
public final class a {
    private a() {}

    public static final boolean a(boolean flag, com.adguard.android.model.filter.FilterGroup filterGroup, boolean flag2, boolean flag3) {
        if (!flag) {
            return false;
        }
        com.adguard.android.model.filter.FilterGroup filterGroup2 = com.adguard.android.model.filter.FilterGroup.Annoyances;
        if (filterGroup != filterGroup2) {
            return false;
        }
        if (!flag2) {
            return false;
        }
        if (flag3) {
            return false;
        }
        return true;
    }

    public static final boolean b(com.adguard.android.management.filtering.a item, p1.d filterWithMeta, boolean flag) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) filterWithMeta, "filterWithMeta");
        p1.a item2 = filterWithMeta.a();
        com.adguard.android.model.filter.FilterGroup filterGroup = item2.c();
        boolean flag2 = item.u();
        java.util.Set set = item.p7();
        int value = filterWithMeta.b();
        Integer integer = Integer.valueOf(value);
        boolean flag3 = set.contains((Object) integer);
        return t2.a.a(flag, filterGroup, flag2, flag3);
    }

    public static final String c(p0.a item, p1.a filter) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) filter, "filter");
        int value = filter.e();
        q1.a item2 = item.P0(value);
        if (item2 == null) {
            return filter.h();
        }
        String text = item2.b();
        if (text != null) {
            return text;
        }
        return filter.h();
    }

    public static final String d(p0.a item, p1.d filterWithMeta) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) filterWithMeta, "filterWithMeta");
        p1.a item2 = filterWithMeta.a();
        return t2.a.c(item, item2);
    }
}
