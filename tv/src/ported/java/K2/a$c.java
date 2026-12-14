package K2;

/** DnsProvidersParser.kt */
public final class a$c {
    public static final K2.a$c$a c;
    public final String a;
    public final String b;

    static {
        K2.a$c$a item = new K2.a$c$a((kotlin.jvm.internal.h) null);
        c = item;
    }

    public a$c(String text, String text2) {
        this.a = text;
        this.b = text2;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof K2.a$c;
            if (flag) {
                K2.a$c item = (K2.a$c) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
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
        stringBuilder.append("LocalizationEntryJson(name=");
        stringBuilder.append(text);
        stringBuilder.append(", description=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
