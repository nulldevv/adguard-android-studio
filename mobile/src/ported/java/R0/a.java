package R0;

/** PromotionCampaign.kt */
public final class a {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public a(String title, String subtitle, String text, String text2) {
        kotlin.jvm.internal.p.g((Object) title, "title");
        kotlin.jvm.internal.p.g((Object) subtitle, "subtitle");
        this.a = title;
        this.b = subtitle;
        this.c = text;
        this.d = text2;
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof R0.a;
            if (flag) {
                R0.a item = (R0.a) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        String text5 = this.c;
                        String text6 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
                        if (flag4) {
                            String text7 = this.d;
                            String text8 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) text7, (Object) text8);
                            if (flag5) {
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
        String text3 = this.c;
        if (text3 != null) {
            int value6 = text3.hashCode();
            int value7 = (value5 + value6);
            int value8 = (value7 * 31);
            String text4 = this.d;
            if (text4 != null) {
                int value9 = text4.hashCode();
                return (value8 + value9);
            }
            return (value8 + 0);
        }
        int value10 = (value5 + 0);
        int value11 = (value10 * 31);
        String text5 = this.d;
        if (text5 != null) {
            int value12 = text5.hashCode();
            return (value11 + value12);
        }
        return (value11 + 0);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        String text3 = this.c;
        String text4 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PromotionCampaign(title=");
        stringBuilder.append(text);
        stringBuilder.append(", subtitle=");
        stringBuilder.append(text2);
        stringBuilder.append(", buttonText=");
        stringBuilder.append(text3);
        stringBuilder.append(", buttonUrl=");
        stringBuilder.append(text4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
