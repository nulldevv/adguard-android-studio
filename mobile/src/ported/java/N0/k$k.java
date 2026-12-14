package N0;

/** PlusState.kt */
public final class k$k implements N0.k {
    public final String e;
    public final L0.a i;

    public k$k(String text, L0.a item) {
        this.e = text;
        this.i = item;
    }

    public final L0.a a() {
        return this.i;
    }

    public final String b() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N0.k$k;
            if (flag) {
                N0.k$k item = (N0.k$k) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    L0.a item2 = this.i;
                    L0.a item3 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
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
        String text = this.e;
        if (text != null) {
            int value = text.hashCode();
            int value2 = (value * 31);
            L0.a item = this.i;
            if (item != null) {
                int value3 = item.hashCode();
                return (value2 + value3);
            }
            return (value2 + 0);
        }
        int value4 = (0 * 31);
        L0.a item2 = this.i;
        if (item2 != null) {
            int value5 = item2.hashCode();
            return (value4 + value5);
        }
        return (value4 + 0);
    }

    public void serialize(c4.b item) {
        N0.k$h.a((N0.k) this, item);
    }

    public String toString() {
        String text = this.e;
        L0.a item = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Free(licenseKey=");
        stringBuilder.append(text);
        stringBuilder.append(", extTrialInfo=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
