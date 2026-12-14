package D0;

/** Adaptation_N96.kt */
public final class a$b {
    public final int a;
    public final String b;
    public final String c;
    public final String d;

    public a$b(int value, String text, String text2, String text3) {
        this.a = value;
        this.b = text;
        this.c = text2;
        this.d = text3;
    }

    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final String d() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof D0.a$b;
            if (flag) {
                D0.a$b item = (D0.a$b) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag2) {
                        String text3 = this.c;
                        String text4 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                        if (flag3) {
                            String text5 = this.d;
                            String text6 = item.d;
                            boolean flag4 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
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
            return false;
        }
        return true;
    }

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        String text = this.b;
        if (text != null) {
            int value4 = text.hashCode();
            int value5 = (value3 + value4);
            int value6 = (value5 * 31);
            String text2 = this.c;
            if (text2 != null) {
                int value7 = text2.hashCode();
                int value8 = (value6 + value7);
                int value9 = (value8 * 31);
                String text3 = this.d;
                if (text3 != null) {
                    int value10 = text3.hashCode();
                    return (value9 + value10);
                }
                return (value9 + 0);
            }
            int value11 = (value6 + 0);
            int value12 = (value11 * 31);
            String text4 = this.d;
            if (text4 != null) {
                int value13 = text4.hashCode();
                return (value12 + value13);
            }
            return (value12 + 0);
        }
        int value14 = (value3 + 0);
        int value15 = (value14 * 31);
        String text5 = this.c;
        if (text5 != null) {
            int value16 = text5.hashCode();
            int value17 = (value15 + value16);
            int value18 = (value17 * 31);
            String text6 = this.d;
            if (text6 != null) {
                int value19 = text6.hashCode();
                return (value18 + value19);
            }
            return (value18 + 0);
        }
        int value20 = (value15 + 0);
        int value21 = (value20 * 31);
        String text7 = this.d;
        if (text7 != null) {
            int value22 = text7.hashCode();
            return (value21 + value22);
        }
        return (value21 + 0);
    }

    public String toString() {
        int value = this.a;
        String text = this.b;
        String text2 = this.c;
        String text3 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("OldFilterData(id=");
        stringBuilder.append(value);
        stringBuilder.append(", name=");
        stringBuilder.append(text);
        stringBuilder.append(", description=");
        stringBuilder.append(text2);
        stringBuilder.append(", subscriptionUrl=");
        stringBuilder.append(text3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
