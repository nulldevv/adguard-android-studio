package o2;

/** SettingText.kt */
public final class F0$f extends o2.F0 {
    public final String a;
    public final String b;

    public F0$f(String localized, String text) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) localized, "localized");
        this.a = localized;
        this.b = text;
    }

    public final String e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.F0$f;
            if (flag) {
                o2.F0$f item = (o2.F0$f) object;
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

    public final String f() {
        return this.a;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        if (text2 != null) {
            int value3 = text2.hashCode();
            return (value2 + value3);
        }
        return (value2 + 0);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Raw(localized=");
        stringBuilder.append(text);
        stringBuilder.append(", english=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
