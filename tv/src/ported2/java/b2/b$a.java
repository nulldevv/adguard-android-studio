package b2;

/** TvAdBlockingViewModel.kt */
public final class b$a {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;

    public b$a(boolean flag, boolean flag2, boolean flag3, boolean flag4) {
        this.a = flag;
        this.b = flag2;
        this.c = flag3;
        this.d = flag4;
    }

    public final boolean a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.b;
    }

    public final boolean d() {
        return this.d;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.b$a;
            if (flag) {
                b2.b$a item = (b2.b$a) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    boolean flag4 = this.b;
                    boolean flag5 = item.b;
                    if (flag4 == flag5) {
                        boolean flag6 = this.c;
                        boolean flag7 = item.c;
                        if (flag6 == flag7) {
                            boolean flag8 = this.d;
                            boolean flag9 = item.d;
                            if (flag8 == flag9) {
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
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        boolean flag2 = this.b;
        int value3 = Boolean.hashCode(flag2);
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag3 = this.c;
        int value6 = Boolean.hashCode(flag3);
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        boolean flag4 = this.d;
        int value9 = Boolean.hashCode(flag4);
        return (value8 + value9);
    }

    public String toString() {
        boolean flag = this.a;
        boolean flag2 = this.b;
        boolean flag3 = this.c;
        boolean flag4 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Configuration(adBlockingEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", basicProtectionEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(", allowListEnabled=");
        stringBuilder.append(flag3);
        stringBuilder.append(", userRulesEnabled=");
        stringBuilder.append(flag4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
