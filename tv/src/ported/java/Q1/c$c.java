package Q1;

/** DeepLinkAction.kt */
public final class c$c implements Q1.c {
    public final String a;
    public final String b;

    public c$c(String address, String text) {
        kotlin.jvm.internal.p.f((Object) address, "address");
        this.a = address;
        this.b = text;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof Q1.c$c;
            if (flag) {
                Q1.c$c item = (Q1.c$c) object;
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
        stringBuilder.append("AddDnsServer(address=");
        stringBuilder.append(text);
        stringBuilder.append(", name=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
