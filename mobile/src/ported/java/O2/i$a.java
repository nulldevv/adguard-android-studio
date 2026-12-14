package O2;

/** ImportUiState.kt */
public final class i$a implements O2.i {
    public final boolean a;

    public i$a(boolean flag) {
        this.a = flag;
    }

    public final boolean a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O2.i$a;
            if (flag) {
                O2.i$a item = (O2.i$a) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        boolean flag = this.a;
        return Boolean.hashCode(flag);
    }

    public String toString() {
        boolean flag = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ApplyAnnoyances(enabled=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
