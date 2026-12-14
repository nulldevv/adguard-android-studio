package f4;

/** TvSoftInputModeAssistant.kt */
public final class e$b$b extends f4.e$b {
    public final int a;

    public e$b$b(int value) {
        super((kotlin.jvm.internal.h) null);
        this.a = value;
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof f4.e$b$b;
            if (flag) {
                f4.e$b$b item = (f4.e$b$b) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int value = this.a;
        return Integer.hashCode(value);
    }

    public String toString() {
        int value = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Visible(height=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
