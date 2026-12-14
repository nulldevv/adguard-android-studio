package O2;

/** ImportUiState.kt */
public final class i$u implements O2.i {
    public final android.net.Uri a;

    public i$u(android.net.Uri uri) {
        kotlin.jvm.internal.p.g((Object) uri, "uri");
        this.a = uri;
    }

    public final android.net.Uri a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof O2.i$u;
            if (flag) {
                O2.i$u item = (O2.i$u) object;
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
