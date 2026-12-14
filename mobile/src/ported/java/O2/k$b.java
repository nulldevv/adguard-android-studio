package O2;

/** ImportUiState.kt */
public final class k$b implements O2.k {
    public final java.util.List a;
    public final String b;

    public k$b(java.util.List filters, String policy) {
        kotlin.jvm.internal.p.g((Object) filters, "filters");
        kotlin.jvm.internal.p.g((Object) policy, "policy");
        this.a = filters;
        this.b = policy;
    }

    public final java.util.List a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O2.k$b;
            if (flag) {
                O2.k$b item = (O2.k$b) object;
                java.util.List list = this.a;
                java.util.List list2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) list, (Object) list2);
                if (flag2) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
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
        java.util.List list = this.a;
        int value = list.hashCode();
        int value2 = (value * 31);
        String text = this.b;
        int value3 = text.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        java.util.List list = this.a;
        String text = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AnnoyancesConsent(filters=");
        stringBuilder.append((Object) list);
        stringBuilder.append(", policy=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
