package g3;

/** YoutubeUrlExtractor.kt */
public final class i {
    public static final g3.i a;

    static {
        g3.i item = new g3.i();
        a = item;
    }

    public i() {}

    public final android.os.Bundle a(android.content.Intent intent) {
        kotlin.jvm.internal.p.g((Object) intent, "intent");
        android.os.Bundle bundle = new android.os.Bundle();
        g3.i item = g3.i.a;
        String text = item.b(intent);
        ((android.os.BaseBundle) bundle).putString("youtube_url", text);
        boolean flag = item.c(intent);
        ((android.os.BaseBundle) bundle).putBoolean("youtube_new_video", flag);
        return bundle;
    }

    public final String b(android.content.Intent intent) {
        android.net.Uri uri = intent.getData();
        if (uri == null) {
            String text = intent.getStringExtra("android.intent.extra.TEXT");
            if (text == null) {
                return null;
            }
            String text2 = intent.getStringExtra("android.intent.extra.TEXT");
            H5.c item = H5.c.a;
            String text3 = item.a(text2);
            return text3;
        }
        android.net.Uri uri2 = intent.getData();
        String text4 = String.valueOf((Object) uri2);
        return text4;
    }

    public final boolean c(android.content.Intent intent) {
        String text = intent.getAction();
        boolean flag = kotlin.jvm.internal.p.b((Object) text, (Object) "android.intent.action.SEND");
        if (flag) {
            return true;
        }
        String text2 = intent.getAction();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text2, (Object) "android.intent.action.VIEW");
        if (!flag2) {
            return false;
        }
        return true;
    }
}
