package o2;

/** SettingText.kt */
public final class F0$c extends o2.F0 {
    public final java.util.List a;
    public final String b;

    public F0$c(java.util.List parts, String separator) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) parts, "parts");
        kotlin.jvm.internal.p.g((Object) separator, "separator");
        this.a = parts;
        this.b = separator;
    }

    public F0$c(java.util.List list, String text, int value, kotlin.jvm.internal.h item) {
        this(list, ((value & 2) != 0 ? "\n" : text));
    }

    public final java.util.List e() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.F0$c;
            if (flag) {
                o2.F0$c item = (o2.F0$c) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag3) {
                        return true;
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
        return this.b;
    }

    public int hashCode() {
        java.util.List list = this.a;
        int value = list.hashCode();
        int value2 = (value * 31);
        String text = this.b;
        int value3 = text.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        java.util.List list = this.a;
        String text = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Joined(parts=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", separator=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
