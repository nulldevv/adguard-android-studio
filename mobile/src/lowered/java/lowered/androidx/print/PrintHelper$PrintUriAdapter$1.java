package lowered.androidx.print;

/** PrintHelper.java (androidx.print.PrintHelper$PrintUriAdapter$1) */
public final class PrintHelper$PrintUriAdapter$1 {
    /** Landroidx/print/PrintHelper$PrintUriAdapter; */
    public Object this$1;
    /** Landroid/os/CancellationSignal; */
    public Object val$cancellationSignal;
    /** Landroid/print/PrintDocumentAdapter$LayoutResultCallback; */
    public Object val$layoutResultCallback;
    /** Landroid/print/PrintAttributes; */
    public Object val$newPrintAttributes;
    /** Landroid/print/PrintAttributes; */
    public Object val$oldPrintAttributes;

    /** <init>(Landroidx/print/PrintHelper$PrintUriAdapter;Landroid/os/CancellationSignal;Landroid/print/PrintAttributes;Landroid/print/PrintAttributes;Landroid/print/PrintDocumentAdapter$LayoutResultCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).this$1 = arg1;
        ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).val$cancellationSignal = arg2;
        ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).val$newPrintAttributes = arg3;
        ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).val$oldPrintAttributes = arg4;
        ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).val$layoutResultCallback = arg5;
        ((api.android.os.AsyncTask) self).$init();
        return;
    }

    /** doInBackground([Landroid/net/Uri;)Landroid/graphics/Bitmap; */
    public static Object doInBackground(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).this$1;
                        o0 = ((api.androidx.print.PrintHelper$PrintUriAdapter) arg1).this$0;
                        arg1 = ((api.androidx.print.PrintHelper$PrintUriAdapter) arg1).mImageFile;
                        arg1 = ((api.androidx.print.PrintHelper) o0).loadConstrainedBitmap(arg1);
                    } catch (caught.api.java.io.FileNotFoundException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** doInBackground([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object doInBackground$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.net.Uri[].class);
        arg1 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).doInBackground(arg1);
        return arg1;
    }

    /** onCancelled(Landroid/graphics/Bitmap;)V */
    public static void onCancelled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        arg1 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).val$layoutResultCallback;
        ((api.android.print.PrintDocumentAdapter$LayoutResultCallback) arg1).onLayoutCancelled();
        arg1 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).this$1;
        i0 = 0;
        o0 = null;
        ((api.androidx.print.PrintHelper$PrintUriAdapter) arg1).mLoadBitmap = o0;
        return;
    }

    /** onCancelled(Ljava/lang/Object;)V */
    public static void onCancelled$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.graphics.Bitmap.class);
        ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).onCancelled(arg1);
        return;
    }

    /** onPostExecute(Landroid/graphics/Bitmap;)V */
    public static void onPostExecute(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.os.AsyncTask) self).$parent$onPostExecute(arg1);
                    if (arg1 == null) { block = 11; continue; }
                case 1:
                    i0 = api.androidx.print.PrintHelper.PRINT_ACTIVITY_RESPECTS_ORIENTATION;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).this$1;
                    o0 = ((api.androidx.print.PrintHelper$PrintUriAdapter) o0).this$0;
                    i0 = ((api.androidx.print.PrintHelper) o0).mOrientation;
                    if (i0 != 0) { block = 11; continue; }
                case 3:
                    bridge.Runtime.lock(self);
                case 4:
                    try {
                        o0 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).this$1;
                        o0 = ((api.androidx.print.PrintHelper$PrintUriAdapter) o0).mAttributes;
                        o0 = ((api.android.print.PrintAttributes) o0).getMediaSize();
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    if (o0 == null) { block = 11; continue; }
                case 6:
                    i0 = ((api.android.print.PrintAttributes$MediaSize) o0).isPortrait();
                    i1 = api.androidx.print.PrintHelper.isPortrait(arg1);
                    if (i0 == i1) { block = 11; continue; }
                case 7:
                    o7 = api.android.graphics.Matrix.$allocate();
                    ((api.android.graphics.Matrix) o7).$init();
                    i0 = 0x42b40000;
                    ((api.android.graphics.Matrix) o7).postRotate(Float.intBitsToFloat(i0));
                    i5 = ((api.android.graphics.Bitmap) arg1).getWidth();
                    i6 = ((api.android.graphics.Bitmap) arg1).getHeight();
                    i8 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    o2 = arg1;
                    arg1 = api.android.graphics.Bitmap.createBitmap(o2, i3, i4, i5, i6, o7, i8);
                    block = 11; continue;
                case 8:
                    arg1 = caughtError;
                case 9:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
                case 11:
                    o0 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).this$1;
                    ((api.androidx.print.PrintHelper$PrintUriAdapter) o0).mBitmap = arg1;
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 13; continue; }
                case 12:
                    arg1 = api.android.print.PrintDocumentInfo$Builder.$allocate();
                    o1 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).this$1;
                    o1 = ((api.androidx.print.PrintHelper$PrintUriAdapter) o1).mJobName;
                    ((api.android.print.PrintDocumentInfo$Builder) arg1).$init(o1);
                    i1 = 1;
                    arg1 = ((api.android.print.PrintDocumentInfo$Builder) arg1).setContentType(i1);
                    arg1 = ((api.android.print.PrintDocumentInfo$Builder) arg1).setPageCount(i1);
                    arg1 = ((api.android.print.PrintDocumentInfo$Builder) arg1).build();
                    o2 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).val$newPrintAttributes;
                    o3 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).val$oldPrintAttributes;
                    i2 = ((api.android.print.PrintAttributes) o2).$equals(o3);
                    i1 = i1 ^ i2;
                    o2 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).val$layoutResultCallback;
                    ((api.android.print.PrintDocumentAdapter$LayoutResultCallback) o2).onLayoutFinished(arg1, i1);
                    block = 14; continue;
                case 13:
                    arg1 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).val$layoutResultCallback;
                    ((api.android.print.PrintDocumentAdapter$LayoutResultCallback) arg1).onLayoutFailed(o0);
                case 14:
                    arg1 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).this$1;
                    ((api.androidx.print.PrintHelper$PrintUriAdapter) arg1).mLoadBitmap = o0;
                    return;
            }
        }
    }

    /** onPostExecute(Ljava/lang/Object;)V */
    public static void onPostExecute$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.android.graphics.Bitmap.class);
        ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).onPostExecute(arg1);
        return;
    }

    /** onPreExecute()V */
    public static void onPreExecute(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.print.PrintHelper$PrintUriAdapter$1) self).val$cancellationSignal;
        o1 = api.androidx.print.PrintHelper$PrintUriAdapter$1$1.$allocate();
        ((api.androidx.print.PrintHelper$PrintUriAdapter$1$1) o1).$init(self);
        ((api.android.os.CancellationSignal) o0).setOnCancelListener(o1);
        return;
    }
}
