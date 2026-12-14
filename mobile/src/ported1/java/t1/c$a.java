package t1;

/** Company.kt */
public final class c$a {
    public c$a() {}

    public c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public static t1.c b(t1.c$a item, String text, String text2, String text3, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                int value4 = (value & 4);
                if (value4 == 0) {
                    return item.a(text, text2, text3);
                }
                return item.a(text, text2, "");
            }
            int value5 = (value & 4);
            if (value5 == 0) {
                return item.a(text, "", text3);
            }
            return item.a(text, "", "");
        }
        int value6 = (value & 2);
        if (value6 == 0) {
            int value7 = (value & 4);
            if (value7 == 0) {
                return item.a("", text2, text3);
            }
            return item.a("", text2, "");
        }
        int value8 = (value & 4);
        if (value8 == 0) {
            return item.a("", "", text3);
        }
        return item.a("", "", "");
    }

    public final t1.c a(String name, String displayName, String url) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) displayName, "displayName");
        kotlin.jvm.internal.p.g((Object) url, "url");
        com.adguard.android.model.statistics.generated.CompanyCategory companyCategory = com.adguard.android.model.statistics.generated.CompanyCategory.OTHER;
        java.util.HashSet hashSet = new java.util.HashSet();
        t1.c item = new t1.c(name, displayName, url, companyCategory, hashSet, (String) null);
        return item;
    }
}
