package u1;

/** PackageReceiver.kt */
public final class d$b {
    public final String a;
    public final String b;
    public final boolean c;

    public d$b(String action, String packageName, boolean flag) {
        kotlin.jvm.internal.p.g((Object) action, "action");
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        this.a = action;
        this.b = packageName;
        this.c = flag;
    }

    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof u1.d$b;
            if (flag) {
                u1.d$b item = (u1.d$b) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        boolean flag4 = this.c;
                        boolean flag5 = item.c;
                        if (flag4 == flag5) {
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
        return true;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        int value3 = text2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag = this.c;
        int value6 = Boolean.hashCode(flag);
        return (value5 + value6);
    }

    public String toString() {
        String text = this.a;
        boolean flag = this.c;
        String text2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[action=\'");
        stringBuilder.append(text);
        stringBuilder.append("\' appReplaced=");
        stringBuilder.append(flag);
        stringBuilder.append(" packageName=");
        stringBuilder.append(text2);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}
