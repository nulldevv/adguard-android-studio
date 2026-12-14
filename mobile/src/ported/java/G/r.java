package G;

/** TlsConnectionDetails.kt */
public final class r {
    public final String a;
    public final String b;
    public final boolean c;
    public final boolean d;

    public r(String protocol, String cipher, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.g((Object) protocol, "protocol");
        kotlin.jvm.internal.p.g((Object) cipher, "cipher");
        this.a = protocol;
        this.b = cipher;
        this.c = flag;
        this.d = flag2;
    }

    public final String a() {
        return this.b;
    }

    public final boolean b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof G.r;
            if (flag) {
                G.r item = (G.r) object;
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
                            boolean flag6 = this.d;
                            boolean flag7 = item.d;
                            if (flag6 == flag7) {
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
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        boolean flag2 = this.d;
        int value9 = Boolean.hashCode(flag2);
        return (value8 + value9);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        boolean flag = this.c;
        boolean flag2 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TlsConnectionDetails(protocol=");
        stringBuilder.append(text);
        stringBuilder.append(", cipher=");
        stringBuilder.append(text2);
        stringBuilder.append(", ech=");
        stringBuilder.append(flag);
        stringBuilder.append(", quic=");
        stringBuilder.append(flag2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
