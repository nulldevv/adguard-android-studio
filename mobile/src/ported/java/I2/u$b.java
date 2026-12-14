package I2;
import C.a;

/** ExtensionDetailsViewModel.kt */
public final class u$b {
    public final a a;
    public final int b;

    public u$b(a extension, int value) {
        kotlin.jvm.internal.p.g((Object) extension, "extension");
        this.a = extension;
        this.b = value;
    }

    public final a a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.u$b;
            if (flag) {
                I2.u$b item = (I2.u$b) object;
                a item2 = this.a;
                a item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    int value = this.b;
                    int value2 = item.b;
                    if (value == value2) {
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
        a item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        int value3 = this.b;
        int value4 = Integer.hashCode(value3);
        return (value2 + value4);
    }

    public String toString() {
        a item = this.a;
        int value = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExtensionRemovedEvent(extension=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", position=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
