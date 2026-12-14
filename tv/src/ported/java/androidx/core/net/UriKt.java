package androidx.core.net;

/** Uri.kt */
public final class UriKt {
    private UriKt() {}

    public static final java.io.File toFile(android.net.Uri uri) {
        String text = uri.getScheme();
        boolean flag = kotlin.jvm.internal.p.a((Object) text, (Object) "file");
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Uri lacks \'file\' scheme: ");
            stringBuilder.append((Object) uri);
            String text2 = stringBuilder.toString();
            String text3 = text2.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text3);
            throw illegalArgumentException;
        }
        String text4 = uri.getPath();
        if (text4 == null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Uri path is null: ");
            stringBuilder2.append((Object) uri);
            String text5 = stringBuilder2.toString();
            String text6 = text5.toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text6);
            throw illegalArgumentException2;
        }
        return new java.io.File(text4);
    }

    public static final android.net.Uri toUri(java.io.File file) {
        return android.net.Uri.fromFile(file);
    }

    public static final android.net.Uri toUri(String text) {
        return android.net.Uri.parse(text);
    }
}
