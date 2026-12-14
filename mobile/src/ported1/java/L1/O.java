package L1;

/** UserscriptMeta_N93_3707ec4543.kt */
public final class O implements X3.b {
    public static final L1.O$a l;
    public final String e;
    public final Boolean i;
    public final String j;
    public final Long k;

    static {
        L1.O$a item = new L1.O$a((kotlin.jvm.internal.h) null);
        l = item;
    }

    public O(String text, Boolean item, String text2, Long item2) {
        this.e = text;
        this.i = item;
        this.j = text2;
        this.k = item2;
    }

    public final Boolean a() {
        return this.i;
    }

    public final Long b() {
        return this.k;
    }

    public final String c() {
        return this.e;
    }

    public final String d() {
        return this.j;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L1.O;
            if (flag) {
                L1.O item = (L1.O) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    Boolean item2 = this.i;
                    Boolean item3 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                    if (flag3) {
                        String text3 = this.j;
                        String text4 = item.j;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                        if (flag4) {
                            Long item4 = this.k;
                            Long item5 = item.k;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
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
        String text = this.e;
        if (text != null) {
            int value = text.hashCode();
            int value2 = (value * 31);
            Boolean item = this.i;
            if (item != null) {
                int value3 = item.hashCode();
                int value4 = (value2 + value3);
                int value5 = (value4 * 31);
                String text2 = this.j;
                if (text2 != null) {
                    int value6 = text2.hashCode();
                    int value7 = (value5 + value6);
                    int value8 = (value7 * 31);
                    Long item2 = this.k;
                    if (item2 != null) {
                        int value9 = item2.hashCode();
                        return (value8 + value9);
                    }
                    return (value8 + 0);
                }
                int value10 = (value5 + 0);
                int value11 = (value10 * 31);
                Long item3 = this.k;
                if (item3 != null) {
                    int value12 = item3.hashCode();
                    return (value11 + value12);
                }
                return (value11 + 0);
            }
            int value13 = (value2 + 0);
            int value14 = (value13 * 31);
            String text3 = this.j;
            if (text3 != null) {
                int value15 = text3.hashCode();
                int value16 = (value14 + value15);
                int value17 = (value16 * 31);
                Long item4 = this.k;
                if (item4 != null) {
                    int value18 = item4.hashCode();
                    return (value17 + value18);
                }
                return (value17 + 0);
            }
            int value19 = (value14 + 0);
            int value20 = (value19 * 31);
            Long item5 = this.k;
            if (item5 != null) {
                int value21 = item5.hashCode();
                return (value20 + value21);
            }
            return (value20 + 0);
        }
        int value22 = (0 * 31);
        Boolean item6 = this.i;
        if (item6 != null) {
            int value23 = item6.hashCode();
            int value24 = (value22 + value23);
            int value25 = (value24 * 31);
            String text4 = this.j;
            if (text4 != null) {
                int value26 = text4.hashCode();
                int value27 = (value25 + value26);
                int value28 = (value27 * 31);
                Long item7 = this.k;
                if (item7 != null) {
                    int value29 = item7.hashCode();
                    return (value28 + value29);
                }
                return (value28 + 0);
            }
            int value30 = (value25 + 0);
            int value31 = (value30 * 31);
            Long item8 = this.k;
            if (item8 != null) {
                int value32 = item8.hashCode();
                return (value31 + value32);
            }
            return (value31 + 0);
        }
        int value33 = (value22 + 0);
        int value34 = (value33 * 31);
        String text5 = this.j;
        if (text5 != null) {
            int value35 = text5.hashCode();
            int value36 = (value34 + value35);
            int value37 = (value36 * 31);
            Long item9 = this.k;
            if (item9 != null) {
                int value38 = item9.hashCode();
                return (value37 + value38);
            }
            return (value37 + 0);
        }
        int value39 = (value34 + 0);
        int value40 = (value39 * 31);
        Long item10 = this.k;
        if (item10 != null) {
            int value41 = item10.hashCode();
            return (value40 + value41);
        }
        return (value40 + 0);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        view.e("name", text);
        Boolean item = this.i;
        view.o("enabled", item);
        String text2 = this.j;
        view.e("url", text2);
        Long item2 = this.k;
        view.f("lastTimeDownloaded", item2);
    }

    public String toString() {
        String text = this.e;
        Boolean item = this.i;
        String text2 = this.j;
        Long item2 = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UserscriptMeta_N93_3707ec4543(name=");
        stringBuilder.append(text);
        stringBuilder.append(", enabled=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", url=");
        stringBuilder.append(text2);
        stringBuilder.append(", lastTimeDownloaded=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
