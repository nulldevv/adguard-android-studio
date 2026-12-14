package K2;

/** TabConfiguration.kt */
public final class h$a extends K2.h {
    public final int a;
    public final String b;
    public final v2.c$c c;
    public final boolean d;

    public h$a(int value, String initialInput, v2.c$c bundle, boolean flag) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) initialInput, "initialInput");
        kotlin.jvm.internal.p.g((Object) bundle, "bundle");
        this.a = value;
        this.b = initialInput;
        this.c = bundle;
        this.d = flag;
    }

    public final v2.c$c d() {
        return this.c;
    }

    public final String e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof K2.h$a;
            if (flag) {
                K2.h$a item = (K2.h$a) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag2) {
                        v2.c$c item2 = this.c;
                        v2.c$c item3 = item.c;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                        if (flag3) {
                            boolean flag4 = this.d;
                            boolean flag5 = item.d;
                            if (flag4 == flag5) {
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

    public final int f() {
        return this.a;
    }

    public final boolean g() {
        return this.d;
    }

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        String text = this.b;
        int value4 = text.hashCode();
        int value5 = (value3 + value4);
        int value6 = (value5 * 31);
        v2.c$c item = this.c;
        int value7 = item.hashCode();
        int value8 = (value6 + value7);
        int value9 = (value8 * 31);
        boolean flag = this.d;
        int value10 = Boolean.hashCode(flag);
        return (value9 + value10);
    }

    public String toString() {
        int value = this.a;
        String text = this.b;
        v2.c$c item = this.c;
        boolean flag = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Initial(tabsCount=");
        stringBuilder.append(value);
        stringBuilder.append(", initialInput=");
        stringBuilder.append(text);
        stringBuilder.append(", bundle=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", isDarkTheme=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
