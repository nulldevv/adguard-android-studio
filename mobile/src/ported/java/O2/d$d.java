package O2;

/** ExportUiState.kt */
public final class d$d implements O2.d {
    public final android.net.Uri a;

    public d$d(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        this.a = uri;
    }

    public final android.net.Uri a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O2.d$d;
            if (flag) {
                O2.d$d item = (O2.d$d) object;
                android.net.Uri uri = this.a;
                android.net.Uri uri2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) uri, (Object) uri2);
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
        android.net.Uri uri = this.a;
        return uri.hashCode();
    }

    public String toString() {
        android.net.Uri uri = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Start(uri=");
        stringBuilder.append((Object) uri);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
