package lowered.androidx.print;

/** PrintHelper.java (androidx.print.PrintHelper$PrintUriAdapter) */
public final class PrintHelper$PrintUriAdapter {
    /** Landroid/print/PrintAttributes; */
    public Object mAttributes;
    /** Landroid/graphics/Bitmap; */
    public Object mBitmap;
    /** Landroidx/print/PrintHelper$OnPrintFinishCallback; */
    public Object mCallback;
    public int mFittingMode;
    /** Landroid/net/Uri; */
    public Object mImageFile;
    public String mJobName;
    /** Landroid/os/AsyncTask; */
    public Object mLoadBitmap;
    /** Landroidx/print/PrintHelper; */
    public Object this$0;

    /** <init>(Landroidx/print/PrintHelper;Ljava/lang/String;Landroid/net/Uri;Landroidx/print/PrintHelper$OnPrintFinishCallback;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        int iA1 = 0;
        ((api.androidx.print.PrintHelper$PrintUriAdapter) self).this$0 = arg1;
        ((api.android.print.PrintDocumentAdapter) self).$init();
        ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mJobName = arg2;
        ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mImageFile = arg3;
        ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mCallback = arg4;
        ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mFittingMode = arg5;
        iA1 = 0;
        arg1 = null;
        ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mBitmap = arg1;
        return;
    }

    /** cancelLoad()V */
    public static void cancelLoad(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.print.PrintHelper$PrintUriAdapter) self).this$0;
                    o0 = ((api.androidx.print.PrintHelper) o0).mLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.androidx.print.PrintHelper$PrintUriAdapter) self).this$0;
                        o2 = ((api.androidx.print.PrintHelper) o1).mDecodeOptions;
                        if (o2 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        i2 = 0;
                        o2 = null;
                        ((api.androidx.print.PrintHelper) o1).mDecodeOptions = o2;
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        o1 = caughtError;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    throw (Throwable) o1;
            }
        }
    }

    /** onFinish()V */
    public static void onFinish(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.print.PrintDocumentAdapter) self).$parent$onFinish();
                    ((api.androidx.print.PrintHelper$PrintUriAdapter) self).cancelLoad();
                    o0 = ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mLoadBitmap;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i1 = 1;
                    ((api.android.os.AsyncTask) o0).cancel(i1);
                case 2:
                    o0 = ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mCallback;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.print.PrintHelper$OnPrintFinishCallback) o0).onFinish();
                case 4:
                    o0 = ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mBitmap;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.android.graphics.Bitmap) o0).recycle();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mBitmap = o0;
                case 6:
                    return;
            }
        }
    }

    /** onLayout(Landroid/print/PrintAttributes;Landroid/print/PrintAttributes;Landroid/os/CancellationSignal;Landroid/print/PrintDocumentAdapter$LayoutResultCallback;Landroid/os/Bundle;)V */
    public static void onLayout(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int iA1 = 0, iA5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    bridge.Runtime.lock(self);
                case 1:
                    try {
                        ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mAttributes = arg2;
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    iA5 = ((api.android.os.CancellationSignal) arg3).isCanceled();
                    if (iA5 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.print.PrintDocumentAdapter$LayoutResultCallback) arg4).onLayoutCancelled();
                    return;
                case 4:
                    arg5 = ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mBitmap;
                    if (arg5 == null) { block = 6; continue; }
                case 5:
                    arg3 = api.android.print.PrintDocumentInfo$Builder.$allocate();
                    arg5 = ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mJobName;
                    ((api.android.print.PrintDocumentInfo$Builder) arg3).$init(arg5);
                    iA5 = 1;
                    arg3 = ((api.android.print.PrintDocumentInfo$Builder) arg3).setContentType(iA5);
                    arg3 = ((api.android.print.PrintDocumentInfo$Builder) arg3).setPageCount(iA5);
                    arg3 = ((api.android.print.PrintDocumentInfo$Builder) arg3).build();
                    iA1 = ((api.android.print.PrintAttributes) arg2).$equals(arg1);
                    iA1 = iA1 ^ iA5;
                    ((api.android.print.PrintDocumentAdapter$LayoutResultCallback) arg4).onLayoutFinished(arg3, iA1);
                    return;
                case 6:
                    arg5 = api.androidx.print.PrintHelper$PrintUriAdapter$1.$allocate();
                    o0 = arg5;
                    o1 = self;
                    o2 = arg3;
                    o3 = arg2;
                    o4 = arg1;
                    o5 = arg4;
                    ((api.androidx.print.PrintHelper$PrintUriAdapter$1) o0).$init(o1, o2, o3, o4, o5);
                    iA1 = 0;
                    arg1 = null;
                    arg1 = new api.android.net.Uri[iA1];
                    arg1 = ((api.android.os.AsyncTask) arg5).execute(arg1);
                    ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mLoadBitmap = arg1;
                    return;
                case 7:
                    arg1 = caughtError;
                case 8:
                    try {
                        bridge.Runtime.unlock(self);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    throw (Throwable) arg1;
            }
        }
    }

    /** onWrite([Landroid/print/PageRange;Landroid/os/ParcelFileDescriptor;Landroid/os/CancellationSignal;Landroid/print/PrintDocumentAdapter$WriteResultCallback;)V */
    public static void onWrite(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0;
        o0 = ((api.androidx.print.PrintHelper$PrintUriAdapter) self).this$0;
        o1 = ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mAttributes;
        i2 = ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mFittingMode;
        o3 = ((api.androidx.print.PrintHelper$PrintUriAdapter) self).mBitmap;
        o4 = arg2;
        o5 = arg3;
        o6 = arg4;
        ((api.androidx.print.PrintHelper) o0).writeBitmap(o1, i2, o3, o4, o5, o6);
        return;
    }
}
