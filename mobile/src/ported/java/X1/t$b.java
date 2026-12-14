package X1;

/** FiltersScreenSearch.kt */
public final class t$b {
    public final String a;
    public final java.util.List b;

    public t$b(String identifier, java.util.List values) {
        kotlin.jvm.internal.p.g((Object) identifier, "identifier");
        kotlin.jvm.internal.p.g((Object) values, "values");
        this.a = identifier;
        this.b = values;
    }

    public final String a() {
        return this.a;
    }

    public final java.util.List b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof X1.t$b;
            if (flag) {
                X1.t$b item = (X1.t$b) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    java.util.List list = this.b;
                    java.util.List list2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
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
        int value = text.hashCode();
        int value2 = (value * 31);
        java.util.List list = this.b;
        int value3 = list.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        String text = this.a;
        java.util.List list = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ParsedQuery(identifier=");
        stringBuilder.append(text);
        stringBuilder.append(", values=");
        stringBuilder.append((Object) list);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
