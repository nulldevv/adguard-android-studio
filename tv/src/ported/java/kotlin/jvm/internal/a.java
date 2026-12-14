package kotlin.jvm.internal;

/** AdaptedFunctionReference.java */
public class a implements kotlin.jvm.internal.l, java.io.Serializable {
    public final Object e;
    public final Class i;
    public final String j;
    public final String k;
    public final boolean l;
    public final int m;
    public final int n;

    public a(int value, Object object, Class type, String text, String text2, int value2) {
        this.e = object;
        this.i = type;
        this.j = text;
        this.k = text2;
        int value3 = (value2 & 1);
        if (value3 != 1) {
            this.l = false;
            this.m = value;
            int value4 = (value2 >> 1);
            this.n = value4;
            return;
        }
        this.l = true;
        this.m = value;
        int value5 = (value2 >> 1);
        this.n = value5;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof kotlin.jvm.internal.a;
            if (flag) {
                kotlin.jvm.internal.a item = (kotlin.jvm.internal.a) object;
                boolean flag2 = this.l;
                boolean flag3 = item.l;
                if (flag2 != flag3) {
                    return false;
                }
                int value = this.m;
                int value2 = item.m;
                if (value != value2) {
                    return false;
                }
                int value3 = this.n;
                int value4 = item.n;
                if (value3 != value4) {
                    return false;
                }
                Object object2 = this.e;
                Object object3 = item.e;
                boolean flag4 = kotlin.jvm.internal.p.a(object2, object3);
                if (!flag4) {
                    return false;
                }
                Class type = this.i;
                Class type2 = item.i;
                boolean flag5 = kotlin.jvm.internal.p.a((Object) type, (Object) type2);
                if (!flag5) {
                    return false;
                }
                String text = this.j;
                String text2 = item.j;
                boolean flag6 = text.equals((Object) text2);
                if (!flag6) {
                    return false;
                }
                String text3 = this.k;
                String text4 = item.k;
                boolean flag7 = text3.equals((Object) text4);
                if (!flag7) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public int getArity() {
        return this.m;
    }

    public int hashCode() {
        Object object = this.e;
        if (object == null) {
            int value = (0 * 31);
            Class type = this.i;
            if (type == null) {
                int value2 = (value + 0);
                int value3 = (value2 * 31);
                String text = this.j;
                int value4 = text.hashCode();
                int value5 = (value3 + value4);
                int value6 = (value5 * 31);
                String text2 = this.k;
                int value7 = text2.hashCode();
                int value8 = (value6 + value7);
                int value9 = (value8 * 31);
                boolean flag = this.l;
                if (!flag) {
                    int value10 = (value9 + 1237);
                    int value11 = (value10 * 31);
                    int value12 = this.m;
                    int value13 = (value11 + value12);
                    int value14 = (value13 * 31);
                    int value15 = this.n;
                    return (value14 + value15);
                }
                int value16 = (value9 + 1231);
                int value17 = (value16 * 31);
                int value18 = this.m;
                int value19 = (value17 + value18);
                int value20 = (value19 * 31);
                int value21 = this.n;
                return (value20 + value21);
            }
            int value22 = type.hashCode();
            int value23 = (value + value22);
            int value24 = (value23 * 31);
            String text3 = this.j;
            int value25 = text3.hashCode();
            int value26 = (value24 + value25);
            int value27 = (value26 * 31);
            String text4 = this.k;
            int value28 = text4.hashCode();
            int value29 = (value27 + value28);
            int value30 = (value29 * 31);
            boolean flag2 = this.l;
            if (!flag2) {
                int value31 = (value30 + 1237);
                int value32 = (value31 * 31);
                int value33 = this.m;
                int value34 = (value32 + value33);
                int value35 = (value34 * 31);
                int value36 = this.n;
                return (value35 + value36);
            }
            int value37 = (value30 + 1231);
            int value38 = (value37 * 31);
            int value39 = this.m;
            int value40 = (value38 + value39);
            int value41 = (value40 * 31);
            int value42 = this.n;
            return (value41 + value42);
        }
        int value43 = object.hashCode();
        int value44 = (value43 * 31);
        Class type2 = this.i;
        if (type2 == null) {
            int value45 = (value44 + 0);
            int value46 = (value45 * 31);
            String text5 = this.j;
            int value47 = text5.hashCode();
            int value48 = (value46 + value47);
            int value49 = (value48 * 31);
            String text6 = this.k;
            int value50 = text6.hashCode();
            int value51 = (value49 + value50);
            int value52 = (value51 * 31);
            boolean flag3 = this.l;
            if (!flag3) {
                int value53 = (value52 + 1237);
                int value54 = (value53 * 31);
                int value55 = this.m;
                int value56 = (value54 + value55);
                int value57 = (value56 * 31);
                int value58 = this.n;
                return (value57 + value58);
            }
            int value59 = (value52 + 1231);
            int value60 = (value59 * 31);
            int value61 = this.m;
            int value62 = (value60 + value61);
            int value63 = (value62 * 31);
            int value64 = this.n;
            return (value63 + value64);
        }
        int value65 = type2.hashCode();
        int value66 = (value44 + value65);
        int value67 = (value66 * 31);
        String text7 = this.j;
        int value68 = text7.hashCode();
        int value69 = (value67 + value68);
        int value70 = (value69 * 31);
        String text8 = this.k;
        int value71 = text8.hashCode();
        int value72 = (value70 + value71);
        int value73 = (value72 * 31);
        boolean flag4 = this.l;
        if (!flag4) {
            int value74 = (value73 + 1237);
            int value75 = (value74 * 31);
            int value76 = this.m;
            int value77 = (value75 + value76);
            int value78 = (value77 * 31);
            int value79 = this.n;
            return (value78 + value79);
        }
        int value80 = (value73 + 1231);
        int value81 = (value80 * 31);
        int value82 = this.m;
        int value83 = (value81 + value82);
        int value84 = (value83 * 31);
        int value85 = this.n;
        return (value84 + value85);
    }

    public String toString() {
        return kotlin.jvm.internal.G.i((kotlin.jvm.internal.l) this);
    }
}
