package t1;

/** Company.kt */
public final class c {
    public static final t1.c$a g;
    public final String a;
    public final String b;
    public final String c;
    public final com.adguard.android.model.statistics.generated.CompanyCategory d;
    public java.util.HashSet e;
    public final String f;

    static {
        t1.c$a item = new t1.c$a((kotlin.jvm.internal.h) null);
        g = item;
    }

    public c(String name, String displayName, String url, com.adguard.android.model.statistics.generated.CompanyCategory category, java.util.HashSet domains, String text) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) displayName, "displayName");
        kotlin.jvm.internal.p.g((Object) url, "url");
        kotlin.jvm.internal.p.g((Object) category, "category");
        kotlin.jvm.internal.p.g((Object) domains, "domains");
        this.a = name;
        this.b = displayName;
        this.c = url;
        this.d = category;
        this.e = domains;
        this.f = text;
    }

    public final com.adguard.android.model.statistics.generated.CompanyCategory a() {
        return this.d;
    }

    public final String b() {
        return this.f;
    }

    public final String c() {
        return this.b;
    }

    public final java.util.HashSet d() {
        return this.e;
    }

    public final String e() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof t1.c;
            if (flag) {
                t1.c item = (t1.c) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        String text5 = this.c;
                        String text6 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
                        if (flag4) {
                            com.adguard.android.model.statistics.generated.CompanyCategory companyCategory = this.d;
                            com.adguard.android.model.statistics.generated.CompanyCategory companyCategory2 = item.d;
                            if (companyCategory == companyCategory2) {
                                java.util.HashSet hashSet = this.e;
                                java.util.HashSet hashSet2 = item.e;
                                boolean flag5 = kotlin.jvm.internal.p.b((Object) hashSet, (Object) hashSet2);
                                if (flag5) {
                                    String text7 = this.f;
                                    String text8 = item.f;
                                    boolean flag6 = kotlin.jvm.internal.p.b((Object) text7, (Object) text8);
                                    if (flag6) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final String f() {
        return this.c;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        int value3 = text2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text3 = this.c;
        int value6 = text3.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        com.adguard.android.model.statistics.generated.CompanyCategory companyCategory = this.d;
        int value9 = companyCategory.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        java.util.HashSet hashSet = this.e;
        int value12 = hashSet.hashCode();
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        String text4 = this.f;
        if (text4 != null) {
            int value15 = text4.hashCode();
            return (value14 + value15);
        }
        return (value14 + 0);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        String text3 = this.c;
        com.adguard.android.model.statistics.generated.CompanyCategory companyCategory = this.d;
        java.util.HashSet hashSet = this.e;
        String text4 = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Company(name=");
        stringBuilder.append(text);
        stringBuilder.append(", displayName=");
        stringBuilder.append(text2);
        stringBuilder.append(", url=");
        stringBuilder.append(text3);
        stringBuilder.append(", category=");
        stringBuilder.append((Object) companyCategory);
        stringBuilder.append(", domains=");
        stringBuilder.append((Object) hashSet);
        stringBuilder.append(", companyId=");
        stringBuilder.append(text4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
