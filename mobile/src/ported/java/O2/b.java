package O2;

/** ExportUiState.kt */
public final class b {
    public final android.net.Uri a;
    public final j0.d b;

    public b(android.net.Uri uri, j0.d requisite) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        kotlin.jvm.internal.p.g((Object) requisite, "requisite");
        this.a = uri;
        this.b = requisite;
    }

    public final j0.d a() {
        return this.b;
    }

    public final android.net.Uri b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O2.b;
            if (flag) {
                O2.b item = (O2.b) object;
                android.net.Uri uri = this.a;
                android.net.Uri uri2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) uri, (Object) uri2);
                if (flag2) {
                    j0.d item2 = this.b;
                    j0.d item3 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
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
        android.net.Uri uri = this.a;
        int value = uri.hashCode();
        int value2 = (value * 31);
        j0.d item = this.b;
        int value3 = item.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        android.net.Uri uri = this.a;
        j0.d item = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DataForExport(uri=");
        stringBuilder.append((Object) uri);
        stringBuilder.append(", requisite=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
