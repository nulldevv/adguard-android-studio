package I2;

/** ExtensionEditorViewModel.kt */
public final class v$g$c implements I2.v$g {
    public final I2.v$h a;
    public final String b;

    public v$g$c(I2.v$h kind, String text) {
        kotlin.jvm.internal.p.g((Object) kind, "kind");
        this.a = kind;
        this.b = text;
    }

    public v$g$c(I2.v$h item, String text, int value, kotlin.jvm.internal.h item2) {
        this(item, ((value & 2) != 0 ? null : text));
    }

    public final String a() {
        return this.b;
    }

    public final I2.v$h b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.v$g$c;
            if (flag) {
                I2.v$g$c item = (I2.v$g$c) object;
                I2.v$h item2 = this.a;
                I2.v$h item3 = item.a;
                if (item2 == item3) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag2) {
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
        I2.v$h item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        String text = this.b;
        if (text != null) {
            int value3 = text.hashCode();
            return (value2 + value3);
        }
        return (value2 + 0);
    }

    public String toString() {
        I2.v$h item = this.a;
        String text = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Success(kind=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", extensionName=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
