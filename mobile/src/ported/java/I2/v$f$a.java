package I2;
import I2.v$f;
import C.a;

/** ExtensionEditorViewModel.kt */
public final class v$f$a implements v$f {
    public final a a;

    public v$f$a(a extension) {
        kotlin.jvm.internal.p.g((Object) extension, "extension");
        this.a = extension;
    }

    public final a a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.v$f$a;
            if (flag) {
                I2.v$f$a item = (I2.v$f$a) object;
                a item2 = this.a;
                a item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        a item = this.a;
        return item.hashCode();
    }

    public String toString() {
        a item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DuplicateName(extension=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
