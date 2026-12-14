package i0;

/** IntegrationFlowState.kt */
public final class b$b extends i0.b {
    public final boolean b;

    public b$b(boolean flag) {
        super((kotlin.jvm.internal.h) null);
        this.b = flag;
    }

    public final boolean a() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof i0.b$b;
            if (flag) {
                i0.b$b item = (i0.b$b) object;
                boolean flag2 = this.b;
                boolean flag3 = item.b;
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
        boolean flag = this.b;
        return Boolean.hashCode(flag);
    }

    public String toString() {
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Available(enabled=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
