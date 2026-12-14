package I2;

/** ExtensionEditorViewModel.kt */
public final class v$g$b implements I2.v$g {
    public final I2.v$c a;

    public v$g$b(I2.v$c error) {
        kotlin.jvm.internal.p.g((Object) error, "error");
        this.a = error;
    }

    public final I2.v$c a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.v$g$b;
            if (flag) {
                I2.v$g$b item = (I2.v$g$b) object;
                I2.v$c item2 = this.a;
                I2.v$c item3 = item.a;
                if (item2 == item3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        I2.v$c item = this.a;
        return item.hashCode();
    }

    public String toString() {
        I2.v$c item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SourceError(error=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
