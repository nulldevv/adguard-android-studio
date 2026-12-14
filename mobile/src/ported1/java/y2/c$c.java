package y2;

/** DeepLinkAction.kt */
public final class c$c implements y2.c {
    public final String a;
    public final String b;

    public c$c(String address, String text) {
        kotlin.jvm.internal.p.g((Object) address, "address");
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
            boolean flag = object instanceof y2.c$c;
            if (flag) {
                y2.c$c item = (y2.c$c) object;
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
