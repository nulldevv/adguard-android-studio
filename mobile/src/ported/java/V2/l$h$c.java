package V2;

/** RecentActivityViewModel.kt */
public final class l$h$c extends V2.l$h {
    public final int a;

    public l$h$c(int value) {
        super((kotlin.jvm.internal.h) null);
        this.a = value;
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof V2.l$h$c;
            if (flag) {
                V2.l$h$c item = (V2.l$h$c) object;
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
        stringBuilder.append("InProgress(percentage=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
