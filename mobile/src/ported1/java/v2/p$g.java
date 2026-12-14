package v2;

/** PrivateBrowserDialog.kt */
public final class p$g {
    public static final v2.p$g$a c;
    public static final v2.p$g d;
    public final String a;
    public final String b;

    static {
        v2.p$g$a item = new v2.p$g$a((kotlin.jvm.internal.h) null);
        c = item;
        v2.p$g item2 = new v2.p$g((String) null, (String) null);
        d = item2;
    }

    public p$g(String text, String text2) {
        this.a = text;
        this.b = text2;
    }

    public static final v2.p$g a() {
        return v2.p$g.d;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof v2.p$g;
            if (flag) {
                v2.p$g item = (v2.p$g) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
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

    public int hashCode() {
        String text = this.a;
        if (text != null) {
            int value = text.hashCode();
            int value2 = (value * 31);
            String text2 = this.b;
            if (text2 != null) {
                int value3 = text2.hashCode();
                return (value2 + value3);
            }
            return (value2 + 0);
        }
        int value4 = (0 * 31);
        String text3 = this.b;
        if (text3 != null) {
            int value5 = text3.hashCode();
            return (value4 + value5);
        }
        return (value4 + 0);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LogInCredentials(login=");
        stringBuilder.append(text);
        stringBuilder.append(", password=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
