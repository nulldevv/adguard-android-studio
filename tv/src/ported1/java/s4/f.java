package s4;

/** TvNavigationViewItem.kt */
public final class f {
    public final int a;
    public final Integer b;
    public final int c;
    public final Integer d;
    public final kotlin.jvm.functions.Function1 e;

    public f(int value, Integer integer, int value2, Integer integer2, kotlin.jvm.functions.Function1 payload) {
        kotlin.jvm.internal.p.f((Object) payload, "payload");
        this.a = value;
        this.b = integer;
        this.c = value2;
        this.d = integer2;
        this.e = payload;
    }

    public final int a() {
        return this.c;
    }

    public final Integer b() {
        return this.d;
    }

    public final kotlin.jvm.functions.Function1 c() {
        return this.e;
    }

    public final int d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof s4.f;
            if (flag) {
                s4.f item = (s4.f) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    Integer integer = this.b;
                    Integer integer2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) integer, (Object) integer2);
                    if (flag2) {
                        int value3 = this.c;
                        int value4 = item.c;
                        if (value3 == value4) {
                            Integer integer3 = this.d;
                            Integer integer4 = item.d;
                            boolean flag3 = kotlin.jvm.internal.p.a((Object) integer3, (Object) integer4);
                            if (flag3) {
                                kotlin.jvm.functions.Function1 function1 = this.e;
                                kotlin.jvm.functions.Function1 function12 = item.e;
                                boolean flag4 = kotlin.jvm.internal.p.a((Object) function1, (Object) function12);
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
            int value7 = this.c;
            int value8 = Integer.hashCode(value7);
            int value9 = (value6 + value8);
            int value10 = (value9 * 31);
            Integer integer2 = this.d;
            if (integer2 != null) {
                int value11 = integer2.hashCode();
                int value12 = (value10 + value11);
                int value13 = (value12 * 31);
                kotlin.jvm.functions.Function1 function1 = this.e;
                int value14 = function1.hashCode();
                return (value13 + value14);
            }
            int value15 = (value10 + 0);
            int value16 = (value15 * 31);
            kotlin.jvm.functions.Function1 function12 = this.e;
            int value17 = function12.hashCode();
            return (value16 + value17);
        }
        int value18 = (value3 + 0);
        int value19 = (value18 * 31);
        int value20 = this.c;
        int value21 = Integer.hashCode(value20);
        int value22 = (value19 + value21);
        int value23 = (value22 * 31);
        Integer integer3 = this.d;
        if (integer3 != null) {
            int value24 = integer3.hashCode();
            int value25 = (value23 + value24);
            int value26 = (value25 * 31);
            kotlin.jvm.functions.Function1 function13 = this.e;
            int value27 = function13.hashCode();
            return (value26 + value27);
        }
        int value28 = (value23 + 0);
        int value29 = (value28 * 31);
        kotlin.jvm.functions.Function1 function14 = this.e;
        int value30 = function14.hashCode();
        return (value29 + value30);
    }

    public String toString() {
        int value = this.a;
        Integer integer = this.b;
        int value2 = this.c;
        Integer integer2 = this.d;
        kotlin.jvm.functions.Function1 function1 = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TvNavigationViewItem(title=");
        stringBuilder.append(value);
        stringBuilder.append(", summary=");
        stringBuilder.append((Object) integer);
        stringBuilder.append(", icon=");
        stringBuilder.append(value2);
        stringBuilder.append(", navDestination=");
        stringBuilder.append((Object) integer2);
        stringBuilder.append(", payload=");
        stringBuilder.append((Object) function1);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
