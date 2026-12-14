package s4;

/** TvNavigationTopViewItem.kt */
public final class e {
    public final int a;
    public final Integer b;
    public final String c;
    public final int d;
    public final B6.a e;

    public e(int value, Integer integer, String text, int value2, B6.a payload) {
        kotlin.jvm.internal.p.f((Object) payload, "payload");
        this.a = value;
        this.b = integer;
        this.c = text;
        this.d = value2;
        this.e = payload;
    }

    public final String a() {
        return this.c;
    }

    public final int b() {
        return this.d;
    }

    public final Integer c() {
        return this.b;
    }

    public final int d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof s4.e;
            if (flag) {
                s4.e item = (s4.e) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    Integer integer = this.b;
                    Integer integer2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) integer, (Object) integer2);
                    if (flag2) {
                        String text = this.c;
                        String text2 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                        if (flag3) {
                            int value3 = this.d;
                            int value4 = item.d;
                            if (value3 == value4) {
                                B6.a item2 = this.e;
                                B6.a item3 = item.e;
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
        Integer integer = this.b;
        if (integer != null) {
            int value4 = integer.hashCode();
            int value5 = (value3 + value4);
            int value6 = (value5 * 31);
            String text = this.c;
            if (text != null) {
                int value7 = text.hashCode();
                int value8 = (value6 + value7);
                int value9 = (value8 * 31);
                int value10 = this.d;
                int value11 = Integer.hashCode(value10);
                int value12 = (value9 + value11);
                int value13 = (value12 * 31);
                B6.a item = this.e;
                int value14 = item.hashCode();
                return (value13 + value14);
            }
            int value15 = (value6 + 0);
            int value16 = (value15 * 31);
            int value17 = this.d;
            int value18 = Integer.hashCode(value17);
            int value19 = (value16 + value18);
            int value20 = (value19 * 31);
            B6.a item2 = this.e;
            int value21 = item2.hashCode();
            return (value20 + value21);
        }
        int value22 = (value3 + 0);
        int value23 = (value22 * 31);
        String text2 = this.c;
        if (text2 != null) {
            int value24 = text2.hashCode();
            int value25 = (value23 + value24);
            int value26 = (value25 * 31);
            int value27 = this.d;
            int value28 = Integer.hashCode(value27);
            int value29 = (value26 + value28);
            int value30 = (value29 * 31);
            B6.a item3 = this.e;
            int value31 = item3.hashCode();
            return (value30 + value31);
        }
        int value32 = (value23 + 0);
        int value33 = (value32 * 31);
        int value34 = this.d;
        int value35 = Integer.hashCode(value34);
        int value36 = (value33 + value35);
        int value37 = (value36 * 31);
        B6.a item4 = this.e;
        int value38 = item4.hashCode();
        return (value37 + value38);
    }

    public String toString() {
        int value = this.a;
        Integer integer = this.b;
        String text = this.c;
        int value2 = this.d;
        B6.a item = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TvNavigationTopViewItem(title=");
        stringBuilder.append(value);
        stringBuilder.append(", summary=");
        stringBuilder.append((Object) integer);
        stringBuilder.append(", email=");
        stringBuilder.append(text);
        stringBuilder.append(", icon=");
        stringBuilder.append(value2);
        stringBuilder.append(", payload=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
