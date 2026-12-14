package B4;

/** LocaleInfo.kt */
public final class e {
    public final String a;
    public final String b;
    public final B4.c c;

    public e(String language, String text, B4.c locale) {
        kotlin.jvm.internal.p.f((Object) language, "language");
        kotlin.jvm.internal.p.f((Object) locale, "locale");
        this.a = language;
        this.b = text;
        this.c = locale;
    }

    public final String a() {
        return this.a;
    }

    public final B4.c b() {
        return this.c;
    }

    public final String c() {
        String text = this.b;
        if (text == null) {
            return this.a;
        }
        String text2 = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text2);
        stringBuilder.append("-");
        stringBuilder.append(text);
        String text3 = stringBuilder.toString();
        if (text3 != null) {
            return text3;
        }
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof B4.e;
            if (flag) {
                B4.e item = (B4.e) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
                    if (flag3) {
                        B4.c item2 = this.c;
                        B4.c item3 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                        if (flag4) {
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
        if (text2 != null) {
            int value3 = text2.hashCode();
            int value4 = (value2 + value3);
            int value5 = (value4 * 31);
            B4.c item = this.c;
            int value6 = item.hashCode();
            return (value5 + value6);
        }
        int value7 = (value2 + 0);
        int value8 = (value7 * 31);
        B4.c item2 = this.c;
        int value9 = item2.hashCode();
        return (value8 + value9);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        B4.c item = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LocaleInfo(language=");
        stringBuilder.append(text);
        stringBuilder.append(", country=");
        stringBuilder.append(text2);
        stringBuilder.append(", locale=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
