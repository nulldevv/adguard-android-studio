package z3;

/** DialogViewExtensions.kt */
public final class i {
    public final int a;
    public final int b;

    public i(int value, int value2) {
        this.a = value;
        this.b = value2;
    }

    public final int a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof z3.i;
            if (flag) {
                z3.i item = (z3.i) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    int value3 = this.b;
                    int value4 = item.b;
                    if (value3 == value4) {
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
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        int value4 = this.b;
        int value5 = Integer.hashCode(value4);
        return (value3 + value5);
    }

    public String toString() {
        int value = this.a;
        int value2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LandscapePreviewIds(previewContainerId=");
        stringBuilder.append(value);
        stringBuilder.append(", contentContainerId=");
        stringBuilder.append(value2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
