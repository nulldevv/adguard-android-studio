package H0;

/** PlusState.kt */
public final class i$k implements H0.i {
    public final String e;
    public final F0.a i;

    public i$k(String text, F0.a item) {
        this.e = text;
        this.i = item;
    }

    public final F0.a a() {
        return this.i;
    }

    public final String b() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.i$k;
            if (flag) {
                H0.i$k item = (H0.i$k) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    F0.a item2 = this.i;
                    F0.a item3 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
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
            F0.a item = this.i;
            if (item != null) {
                int value3 = item.hashCode();
                return (value2 + value3);
            }
            return (value2 + 0);
        }
        int value4 = (0 * 31);
        F0.a item2 = this.i;
        if (item2 != null) {
            int value5 = item2.hashCode();
            return (value4 + value5);
        }
        return (value4 + 0);
    }

    public void serialize(f3.b item) {
        H0.i$h.a((H0.i) this, item);
    }

    public String toString() {
        String text = this.e;
        F0.a item = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Free(licenseKey=");
        stringBuilder.append(text);
        stringBuilder.append(", extTrialInfo=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
