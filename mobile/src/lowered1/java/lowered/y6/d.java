package lowered.y6;

/** y6.d */
public final class d {

    /** a(Landroid/view/View;Ljava/lang/CharSequence;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    arg1 = ((api.android.view.View) arg1).getContext();
                    o0 = "clipboard";
                    arg1 = ((api.android.content.Context) arg1).getSystemService(o0);
                    i0 = (arg1 instanceof api.android.content.ClipboardManager ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ClipboardManager.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    arg2 = api.android.content.ClipData.newPlainText(o1, arg2);
                    ((api.android.content.ClipboardManager) arg1).setPrimaryClip(arg2);
                case 5:
                    return;
            }
        }
    }

    /** b(Ljava/io/InputStream;)Ljava/lang/String; */
    public static Object b(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "inputStream";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                case 1:
                    try {
                        o0 = api.java.io.BufferedReader.$allocate();
                        o1 = api.java.io.InputStreamReader.$allocate();
                        o2 = "utf-8";
                        ((api.java.io.InputStreamReader) o1).$init$2(arg1, o2);
                        ((api.java.io.BufferedReader) o0).$init(o1);
                        o3 = api.q7.o.e(o0);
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
                        o0 = api.f7.q.u0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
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
                    api.q7.c.a(arg1, o1);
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
                    api.q7.c.a(arg1, o0);
                    throw (Throwable) o1;
            }
        }
    }
}
