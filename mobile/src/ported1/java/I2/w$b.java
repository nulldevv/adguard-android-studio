package I2;

/** ExtensionsViewModel.kt */
public final class w$b {
    public final java.util.List a;
    public final boolean b;
    public final boolean c;
    public final java.util.List d;
    public final boolean e;
    public final java.util.List f;

    public w$b(java.util.List extensions, boolean flag, boolean flag2, java.util.List customExtensions, boolean flag3, java.util.List rows) {
        kotlin.jvm.internal.p.g((Object) extensions, "extensions");
        kotlin.jvm.internal.p.g((Object) customExtensions, "customExtensions");
        kotlin.jvm.internal.p.g((Object) rows, "rows");
        this.a = extensions;
        this.b = flag;
        this.c = flag2;
        this.d = customExtensions;
        this.e = flag3;
        this.f = rows;
    }

    public final java.util.List a() {
        return this.d;
    }

    public final boolean b() {
        return this.e;
    }

    public final java.util.List c() {
        return this.a;
    }

    public final boolean d() {
        return this.b;
    }

    public final boolean e() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.w$b;
            if (flag) {
                I2.w$b item = (I2.w$b) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    boolean flag3 = this.b;
                    boolean flag4 = item.b;
                    if (flag3 == flag4) {
                        boolean flag5 = this.c;
                        boolean flag6 = item.c;
                        if (flag5 == flag6) {
                            java.util.List list3 = this.d;
                            java.util.List list4 = item.d;
                            boolean flag7 = kotlin.jvm.internal.p.b((Object) list3, (Object) list4);
                            if (flag7) {
                                boolean flag8 = this.e;
                                boolean flag9 = item.e;
                                if (flag8 == flag9) {
                                    java.util.List list5 = this.f;
                                    java.util.List list6 = item.f;
                                    boolean flag10 = kotlin.jvm.internal.p.b((Object) list5, (Object) list6);
                                    if (flag10) {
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

    public final java.util.List f() {
        return this.f;
    }

    public int hashCode() {
        java.util.List list = this.a;
        int value = list.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag2 = this.c;
        int value6 = Boolean.hashCode(flag2);
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        java.util.List list2 = this.d;
        int value9 = list2.hashCode();
        int value10 = (value8 + value9);
        int value11 = (value10 * 31);
        boolean flag3 = this.e;
        int value12 = Boolean.hashCode(flag3);
        int value13 = (value11 + value12);
        int value14 = (value13 * 31);
        java.util.List list3 = this.f;
        int value15 = list3.hashCode();
        return (value14 + value15);
    }

    public String toString() {
        java.util.List list = this.a;
        boolean flag = this.b;
        boolean flag2 = this.c;
        java.util.List list2 = this.d;
        boolean flag3 = this.e;
        java.util.List list3 = this.f;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(extensions=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", extensionsEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", fullFunctionalityAvailable=");
        stringBuilder.append(flag2);
        stringBuilder.append(", customExtensions=");
        stringBuilder.append((Object) list2);
        stringBuilder.append(", extensionReinstallFailed=");
        stringBuilder.append(flag3);
        stringBuilder.append(", rows=");
        stringBuilder.append((Object) list3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
