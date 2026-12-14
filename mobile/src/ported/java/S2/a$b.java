package S2;

/** HttpsExclusionsViewModel.kt */
public final class a$b {
    public final String a;
    public final boolean b;
    public final boolean c;

    public a$b(String rule, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.g((Object) rule, "rule");
        this.a = rule;
        this.b = flag;
        this.c = flag2;
    }

    public final boolean a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof S2.a$b;
            if (flag) {
                S2.a$b item = (S2.a$b) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    boolean flag3 = this.b;
                    boolean flag4 = item.b;
                    if (flag3 == flag4) {
                        boolean flag5 = this.c;
                        boolean flag6 = item.c;
                        if (flag5 == flag6) {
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
        return true;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag2 = this.c;
        int value6 = Boolean.hashCode(flag2);
        return (value5 + value6);
    }

    public String toString() {
        String text = this.a;
        boolean flag = this.b;
        boolean flag2 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PreparedRule(rule=");
        stringBuilder.append(text);
        stringBuilder.append(", enabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", ruleIncludedSubdomains=");
        stringBuilder.append(flag2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
