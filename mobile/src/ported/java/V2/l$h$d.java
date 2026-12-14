package V2;

/** RecentActivityViewModel.kt */
public final class l$h$d extends V2.l$h {
    public final String a;
    public final android.net.Uri b;

    public l$h$d(String text, android.net.Uri uri) {
        super((kotlin.jvm.internal.h) null);
        this.a = text;
        this.b = uri;
    }

    public final String a() {
        return this.a;
    }

    public final android.net.Uri b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof V2.l$h$d;
            if (flag) {
                V2.l$h$d item = (V2.l$h$d) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    android.net.Uri uri = this.b;
                    android.net.Uri uri2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) uri, (Object) uri2);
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
        String text = this.a;
        if (text != null) {
            int value = text.hashCode();
            int value2 = (value * 31);
            android.net.Uri uri = this.b;
            if (uri != null) {
                int value3 = uri.hashCode();
                return (value2 + value3);
            }
            return (value2 + 0);
        }
        int value4 = (0 * 31);
        android.net.Uri uri2 = this.b;
        if (uri2 != null) {
            int value5 = uri2.hashCode();
            return (value4 + value5);
        }
        return (value4 + 0);
    }

    public String toString() {
        String text = this.a;
        android.net.Uri uri = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Success(fileName=");
        stringBuilder.append(text);
        stringBuilder.append(", uri=");
        stringBuilder.append((Object) uri);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
