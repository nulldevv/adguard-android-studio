package lowered.androidx.palette.graphics;

/** Palette.java (androidx.palette.graphics.Palette$Builder$1) */
public final class Palette$Builder$1 {
    /** Landroidx/palette/graphics/Palette$Builder; */
    public Object this$0;
    /** Landroidx/palette/graphics/Palette$PaletteAsyncListener; */
    public Object val$listener;

    /** <init>(Landroidx/palette/graphics/Palette$Builder;Landroidx/palette/graphics/Palette$PaletteAsyncListener;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.palette.graphics.Palette$Builder$1) self).this$0 = arg1;
        ((api.androidx.palette.graphics.Palette$Builder$1) self).val$listener = arg2;
        ((api.android.os.AsyncTask) self).$init();
        return;
    }

    /** doInBackground([Landroid/graphics/Bitmap;)Landroidx/palette/graphics/Palette; */
    public static Object doInBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.androidx.palette.graphics.Palette$Builder$1) self).this$0;
                        arg1 = ((api.androidx.palette.graphics.Palette$Builder) arg1).generate();
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    o0 = "Palette";
                    o1 = "Exception thrown during async generate";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o0, o1, arg1);
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** doInBackground([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object doInBackground$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.graphics.Bitmap[].class);
        arg1 = ((api.androidx.palette.graphics.Palette$Builder$1) self).doInBackground(arg1);
        return arg1;
    }

    /** onPostExecute(Landroidx/palette/graphics/Palette;)V */
    public static void onPostExecute(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.palette.graphics.Palette$Builder$1) self).val$listener;
        ((api.androidx.palette.graphics.Palette$PaletteAsyncListener) o0).onGenerated(arg1);
        return;
    }

    /** onPostExecute(Ljava/lang/Object;)V */
    public static void onPostExecute$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.palette.graphics.Palette.class);
        ((api.androidx.palette.graphics.Palette$Builder$1) self).onPostExecute(arg1);
        return;
    }
}
