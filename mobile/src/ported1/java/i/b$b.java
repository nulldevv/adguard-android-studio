package i;

/** ApkStorage.kt */
public final class b$b {
    public final java.io.File a;
    public final boolean b;

    public b$b(java.io.File file, boolean flag) {
        kotlin.jvm.internal.p.g((Object) file, "file");
        this.a = file;
        this.b = flag;
    }

    public final java.io.File a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof i.b$b;
            if (flag) {
                i.b$b item = (i.b$b) object;
                java.io.File file = this.a;
                java.io.File file2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) file, (Object) file2);
                if (flag2) {
                    boolean flag3 = this.b;
                    boolean flag4 = item.b;
                    if (flag3 == flag4) {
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
        java.io.File file = this.a;
        int value = file.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public String toString() {
        java.io.File file = this.a;
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Directory(file=");
        stringBuilder.append((Object) file);
        stringBuilder.append(", public=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
