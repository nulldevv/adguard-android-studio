package S0;

/** PromotionCtaResponse.kt */
public final class a {
    public static final S0.a$a c;
    public final String a;
    public final String b;

    static {
        S0.a$a item = new S0.a$a((kotlin.jvm.internal.h) null);
        c = item;
    }

    public a(String text, String text2) {
        this.a = text;
        this.b = text2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof S0.a;
            if (flag) {
                S0.a item = (S0.a) object;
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
        stringBuilder.append("PromotionCtaResponse(buttonText=");
        stringBuilder.append(text);
        stringBuilder.append(", buttonUrl=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
