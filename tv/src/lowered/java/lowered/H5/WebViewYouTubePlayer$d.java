package lowered.H5;

/** WebViewYouTubePlayer.kt (H5.d) */
public final class WebViewYouTubePlayer$d {

    /** a(Landroid/view/View;Ljava/lang/CharSequence;)V */
    public static void a(Object view, Object text) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.f(view, o0);
                    view = ((api.android.view.View) view).getContext();
                    o0 = "clipboard";
                    view = ((api.android.content.Context) view).getSystemService(o0);
                    i0 = (view instanceof api.android.content.ClipboardManager ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    view = bridge.Runtime.cast(view, api.android.content.ClipboardManager.class);
                    block = 3; continue;
                case 2:
                    view = o1;
                case 3:
                    if (view == null) { block = 5; continue; }
                case 4:
                    text = api.android.content.ClipData.newPlainText(o1, text);
                    ((api.android.content.ClipboardManager) view).setPrimaryClip(text);
                case 5:
                    return;
            }
        }
    }

    /** b(Ljava/io/InputStream;)Ljava/lang/String; */
    public static Object b(Object inputStream) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "inputStream";
                    api.kotlin.jvm.internal.Intrinsics.f(inputStream, o0);
                case 1:
                    try {
                        o0 = api.java.io.BufferedReader.$allocate();
                        o1 = api.java.io.InputStreamReader.$allocate();
                        o2 = "utf-8";
                        ((api.java.io.InputStreamReader) o1).$init$2(inputStream, o2);
                        ((api.java.io.BufferedReader) o0).$init(o1);
                        o3 = api.y6.ReadWrite$o.e(o0);
                        o4 = "\n";
                        i10 = 62;
                        i11 = 0;
                        o11 = null;
                        i5 = 0;
                        o5 = null;
                        i6 = 0;
                        o6 = null;
                        i7 = 0;
                        o7 = null;
                        i8 = 0;
                        o8 = null;
                        i9 = 0;
                        o9 = null;
                        o0 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    i1 = 0;
                    o1 = null;
                    api.y6.Closeable.a(inputStream, o1);
                    return o0;
                case 3:
                    o0 = caughtError;
                    block = 5; continue;
                case 4:
                    try {
                        o0 = api.java.lang.RuntimeException.$allocate();
                        o1 = "Can\'t parse HTML file.";
                        ((api.java.lang.RuntimeException) o0).$init(o1);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    o1 = caughtError;
                    api.y6.Closeable.a(inputStream, o0);
                    throw (Throwable) o1;
            }
        }
    }
}
