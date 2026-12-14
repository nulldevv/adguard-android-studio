package K2;

/** TabConfiguration.kt */
public final class h$f extends K2.h implements K2.e {
    public final boolean a;
    public final java.util.List b;
    public final java.util.List c;
    public final String d;
    public final boolean e;

    public h$f(boolean flag, java.util.List searchQueryList, java.util.List popularWebsite, String searchEngineName, boolean flag2) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) searchQueryList, "searchQueryList");
        kotlin.jvm.internal.p.g((Object) popularWebsite, "popularWebsite");
        kotlin.jvm.internal.p.g((Object) searchEngineName, "searchEngineName");
        this.a = flag;
        this.b = searchQueryList;
        this.c = popularWebsite;
        this.d = searchEngineName;
        this.e = flag2;
    }

    public java.util.List a() {
        return this.b;
    }

    public java.util.List b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }

    public boolean d() {
        return this.e;
    }

    public boolean e() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof K2.h$f;
            if (flag) {
                K2.h$f item = (K2.h$f) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag4 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                    if (flag4) {
                        java.util.List list3 = this.c;
                        java.util.List list4 = item.c;
                        boolean flag5 = kotlin.jvm.internal.p.b((Object) list3, (Object) list4);
                        if (flag5) {
                            String text = this.d;
                            String text2 = item.d;
                            boolean flag6 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                            if (flag6) {
                                boolean flag7 = this.e;
                                boolean flag8 = item.e;
                                if (flag7 == flag8) {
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
        return true;
    }

    public int hashCode() {
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        java.util.List list = this.b;
        int value3 = list.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        java.util.List list2 = this.c;
        int value6 = list2.hashCode();
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        String text = this.d;
        int value9 = text.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        boolean flag2 = this.e;
        int value12 = Boolean.hashCode(flag2);
        return (value11 + value12);
    }

    public String toString() {
        boolean flag = this.a;
        java.util.List list = this.b;
        java.util.List list2 = this.c;
        String text = this.d;
        boolean flag2 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Search(searchSuggestionsEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", searchQueryList=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", popularWebsite=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(", searchEngineName=");
        stringBuilder.append(text);
        stringBuilder.append(", enabledSearchSuggestionsDialogWasShown=");
        stringBuilder.append(flag2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
