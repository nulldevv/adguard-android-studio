package lowered.androidx.print;

/** androidx.print.PrintHelper$PrintBitmapAdapter */
public final class PrintHelper$PrintBitmapAdapter {
    /** Landroid/print/PrintAttributes; */
    public Object mAttributes;
    /** Landroid/graphics/Bitmap; */
    public Object mBitmap;
    /** Landroidx/print/PrintHelper$OnPrintFinishCallback; */
    public Object mCallback;
    public int mFittingMode;
    public String mJobName;
    /** Landroidx/print/PrintHelper; */
    public Object this$0;

    /** <init>(Landroidx/print/PrintHelper;Ljava/lang/String;ILandroid/graphics/Bitmap;Landroidx/print/PrintHelper$OnPrintFinishCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        ((api.androidx.print.PrintHelper$PrintBitmapAdapter) self).this$0 = arg1;
        ((api.android.print.PrintDocumentAdapter) self).$init();
        ((api.androidx.print.PrintHelper$PrintBitmapAdapter) self).mJobName = arg2;
        ((api.androidx.print.PrintHelper$PrintBitmapAdapter) self).mFittingMode = arg3;
        ((api.androidx.print.PrintHelper$PrintBitmapAdapter) self).mBitmap = arg4;
        ((api.androidx.print.PrintHelper$PrintBitmapAdapter) self).mCallback = arg5;
        return;
    }

    /** onFinish()V */
    public static void onFinish(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.print.PrintHelper$PrintBitmapAdapter) self).mCallback;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.androidx.print.PrintHelper$OnPrintFinishCallback) o0).onFinish();
                case 2:
                    return;
            }
        }
    }

    /** onLayout(Landroid/print/PrintAttributes;Landroid/print/PrintAttributes;Landroid/os/CancellationSignal;Landroid/print/PrintDocumentAdapter$LayoutResultCallback;Landroid/os/Bundle;)V */
    public static void onLayout(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0, iA5 = 0;
        ((api.androidx.print.PrintHelper$PrintBitmapAdapter) self).mAttributes = arg2;
        arg3 = api.android.print.PrintDocumentInfo$Builder.$allocate();
        arg5 = ((api.androidx.print.PrintHelper$PrintBitmapAdapter) self).mJobName;
        ((api.android.print.PrintDocumentInfo$Builder) arg3).$init(arg5);
        iA5 = 1;
        arg3 = ((api.android.print.PrintDocumentInfo$Builder) arg3).setContentType(iA5);
        arg3 = ((api.android.print.PrintDocumentInfo$Builder) arg3).setPageCount(iA5);
        arg3 = ((api.android.print.PrintDocumentInfo$Builder) arg3).build();
        iA1 = ((api.android.print.PrintAttributes) arg2).$equals(arg1);
        iA1 = iA1 ^ iA5;
        ((api.android.print.PrintDocumentAdapter$LayoutResultCallback) arg4).onLayoutFinished(arg3, iA1);
        return;
    }

    /** onWrite([Landroid/print/PageRange;Landroid/os/ParcelFileDescriptor;Landroid/os/CancellationSignal;Landroid/print/PrintDocumentAdapter$WriteResultCallback;)V */
    public static void onWrite(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0;
        o0 = ((api.androidx.print.PrintHelper$PrintBitmapAdapter) self).this$0;
        o1 = ((api.androidx.print.PrintHelper$PrintBitmapAdapter) self).mAttributes;
        i2 = ((api.androidx.print.PrintHelper$PrintBitmapAdapter) self).mFittingMode;
        o3 = ((api.androidx.print.PrintHelper$PrintBitmapAdapter) self).mBitmap;
        o4 = arg2;
        o5 = arg3;
        o6 = arg4;
        ((api.androidx.print.PrintHelper) o0).writeBitmap(o1, i2, o3, o4, o5, o6);
        return;
    }
}
