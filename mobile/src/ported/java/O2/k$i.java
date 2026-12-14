package O2;

/** ImportUiState.kt */
public final class k$i implements O2.k {
    public final java.util.Set a;

    public k$i(java.util.Set skipped) {
        kotlin.jvm.internal.p.g((Object) skipped, "skipped");
        this.a = skipped;
    }

    public final java.util.Set a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O2.k$i;
            if (flag) {
                O2.k$i item = (O2.k$i) object;
                java.util.Set set = this.a;
                java.util.Set set2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) set, (Object) set2);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        java.util.Set set = this.a;
        return set.hashCode();
    }

    public String toString() {
        java.util.Set set = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PartialSuccess(skipped=");
        stringBuilder.append((Object) set);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
