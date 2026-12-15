package lowered.androidx.print;

/** PrintHelper.java (androidx.print.PrintHelper$1) */
public final class PrintHelper$1 {
    /** Landroidx/print/PrintHelper; */
    public Object this$0;
    /** Landroid/print/PrintAttributes; */
    public Object val$attributes;
    /** Landroid/graphics/Bitmap; */
    public Object val$bitmap;
    /** Landroid/os/CancellationSignal; */
    public Object val$cancellationSignal;
    /** Landroid/os/ParcelFileDescriptor; */
    public Object val$fileDescriptor;
    public int val$fittingMode;
    /** Landroid/print/PrintAttributes; */
    public Object val$pdfAttributes;
    /** Landroid/print/PrintDocumentAdapter$WriteResultCallback; */
    public Object val$writeResultCallback;

    /** <init>(Landroidx/print/PrintHelper;Landroid/os/CancellationSignal;Landroid/print/PrintAttributes;Landroid/graphics/Bitmap;Landroid/print/PrintAttributes;ILandroid/os/ParcelFileDescriptor;Landroid/print/PrintDocumentAdapter$WriteResultCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7, Object arg8) throws Throwable {
        ((api.androidx.print.PrintHelper$1) self).this$0 = arg1;
        ((api.androidx.print.PrintHelper$1) self).val$cancellationSignal = arg2;
        ((api.androidx.print.PrintHelper$1) self).val$pdfAttributes = arg3;
        ((api.androidx.print.PrintHelper$1) self).val$bitmap = arg4;
        ((api.androidx.print.PrintHelper$1) self).val$attributes = arg5;
        ((api.androidx.print.PrintHelper$1) self).val$fittingMode = arg6;
        ((api.androidx.print.PrintHelper$1) self).val$fileDescriptor = arg7;
        ((api.androidx.print.PrintHelper$1) self).val$writeResultCallback = arg8;
        ((api.android.os.AsyncTask) self).$init();
        return;
    }

    /** doInBackground([Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object doInBackground(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Void[].class);
        arg1 = ((api.androidx.print.PrintHelper$1) self).doInBackground(arg1);
        return arg1;
    }

    /** doInBackground([Ljava/lang/Void;)Ljava/lang/Throwable; */
    public static Object doInBackground$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.androidx.print.PrintHelper$1) self).val$cancellationSignal;
                        iA1 = ((api.android.os.CancellationSignal) arg1).isCanceled();
                        i0 = 0;
                        o0 = null;
                        if (iA1 == 0) { block = 2; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 1:
                    try {
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 2:
                    try {
                        arg1 = api.android.print.pdf.PrintedPdfDocument.$allocate();
                        o1 = ((api.androidx.print.PrintHelper$1) self).this$0;
                        o1 = ((api.androidx.print.PrintHelper) o1).mContext;
                        o2 = ((api.androidx.print.PrintHelper$1) self).val$pdfAttributes;
                        ((api.android.print.pdf.PrintedPdfDocument) arg1).$init(o1, o2);
                        o1 = ((api.androidx.print.PrintHelper$1) self).val$bitmap;
                        o2 = ((api.androidx.print.PrintHelper$1) self).val$pdfAttributes;
                        i2 = ((api.android.print.PrintAttributes) o2).getColorMode();
                        o1 = api.androidx.print.PrintHelper.convertBitmapForColorMode(o1, i2);
                        o2 = ((api.androidx.print.PrintHelper$1) self).val$cancellationSignal;
                        i2 = ((api.android.os.CancellationSignal) o2).isCanceled();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 3:
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    return o0;
                case 5:
                    i2 = 1;
                case 6:
                    try {
                        o3 = ((api.android.print.pdf.PrintedPdfDocument) arg1).startPage(i2);
                        i4 = api.androidx.print.PrintHelper.IS_MIN_MARGINS_HANDLING_CORRECT;
                        if (i4 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o2 = api.android.graphics.RectF.$allocate();
                        o5 = ((api.android.graphics.pdf.PdfDocument$Page) o3).getInfo();
                        o5 = ((api.android.graphics.pdf.PdfDocument$PageInfo) o5).getContentRect();
                        ((api.android.graphics.RectF) o2).$init$2(o5);
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o0 = caughtError;
                        block = 30; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o5 = api.android.print.pdf.PrintedPdfDocument.$allocate();
                        o6 = ((api.androidx.print.PrintHelper$1) self).this$0;
                        o6 = ((api.androidx.print.PrintHelper) o6).mContext;
                        o7 = ((api.androidx.print.PrintHelper$1) self).val$attributes;
                        ((api.android.print.pdf.PrintedPdfDocument) o5).$init(o6, o7);
                        o2 = ((api.android.print.pdf.PrintedPdfDocument) o5).startPage(i2);
                        o6 = api.android.graphics.RectF.$allocate();
                        o7 = ((api.android.graphics.pdf.PdfDocument$Page) o2).getInfo();
                        o7 = ((api.android.graphics.pdf.PdfDocument$PageInfo) o7).getContentRect();
                        ((api.android.graphics.RectF) o6).$init$2(o7);
                        ((api.android.graphics.pdf.PdfDocument) o5).finishPage(o2);
                        ((api.android.graphics.pdf.PdfDocument) o5).close();
                        o2 = o6;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        i5 = ((api.android.graphics.Bitmap) o1).getWidth();
                        i6 = ((api.android.graphics.Bitmap) o1).getHeight();
                        i7 = ((api.androidx.print.PrintHelper$1) self).val$fittingMode;
                        o5 = api.androidx.print.PrintHelper.getMatrix(i5, i6, o2, i7);
                        if (i4 == 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        block = 13; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        i4 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).left);
                        i6 = Float.floatToRawIntBits(((api.android.graphics.RectF) o2).top);
                        ((api.android.graphics.Matrix) o5).postTranslate(Float.intBitsToFloat(i4), Float.intBitsToFloat(i6));
                        o4 = ((api.android.graphics.pdf.PdfDocument$Page) o3).getCanvas();
                        ((api.android.graphics.Canvas) o4).clipRect(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        o2 = ((api.android.graphics.pdf.PdfDocument$Page) o3).getCanvas();
                        ((api.android.graphics.Canvas) o2).drawBitmap(o1, o5, o0);
                        ((api.android.graphics.pdf.PdfDocument) arg1).finishPage(o3);
                        o2 = ((api.androidx.print.PrintHelper$1) self).val$cancellationSignal;
                        i2 = ((api.android.os.CancellationSignal) o2).isCanceled();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    if (i2 == 0) { block = 23; continue; }
                case 15:
                    try {
                        ((api.android.graphics.pdf.PdfDocument) arg1).close();
                        arg1 = ((api.androidx.print.PrintHelper$1) self).val$fileDescriptor;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 16:
                    if (arg1 == null) { block = 20; continue; }
                case 17:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 20; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 18:
                    block = 20; continue;
                case 19:
                    arg1 = caughtError;
                    block = 36; continue;
                case 20:
                    try {
                        arg1 = ((api.androidx.print.PrintHelper$1) self).val$bitmap;
                        if (o1 == arg1) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 21:
                    try {
                        ((api.android.graphics.Bitmap) o1).recycle();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 22:
                    return o0;
                case 23:
                    try {
                        o2 = api.java.io.FileOutputStream.$allocate();
                        o3 = ((api.androidx.print.PrintHelper$1) self).val$fileDescriptor;
                        o3 = ((api.android.os.ParcelFileDescriptor) o3).getFileDescriptor();
                        ((api.java.io.FileOutputStream) o2).$init$2(o3);
                        o2 = api.io.sentry.instrumentation.file.SentryFileOutputStream$b.c(o2, o3);
                        ((api.android.graphics.pdf.PdfDocument) arg1).writeTo(o2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    try {
                        ((api.android.graphics.pdf.PdfDocument) arg1).close();
                        arg1 = ((api.androidx.print.PrintHelper$1) self).val$fileDescriptor;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 25:
                    if (arg1 == null) { block = 27; continue; }
                case 26:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 27; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 27:
                    try {
                        arg1 = ((api.androidx.print.PrintHelper$1) self).val$bitmap;
                        if (o1 == arg1) { block = 29; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 28:
                    try {
                        ((api.android.graphics.Bitmap) o1).recycle();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 29:
                    try {
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 30:
                    try {
                        ((api.android.graphics.pdf.PdfDocument) arg1).close();
                        arg1 = ((api.androidx.print.PrintHelper$1) self).val$fileDescriptor;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 31:
                    if (arg1 == null) { block = 33; continue; }
                case 32:
                    try {
                        ((api.android.os.ParcelFileDescriptor) arg1).close();
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 33; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 33:
                    try {
                        arg1 = ((api.androidx.print.PrintHelper$1) self).val$bitmap;
                        if (o1 == arg1) { block = 35; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 34:
                    try {
                        ((api.android.graphics.Bitmap) o1).recycle();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 35:
                    try {
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 19; continue;
                    }
                case 36:
                    return arg1;
            }
        }
    }

    /** onPostExecute(Ljava/lang/Object;)V */
    public static void onPostExecute(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Throwable.class);
        ((api.androidx.print.PrintHelper$1) self).onPostExecute(arg1);
        return;
    }

    /** onPostExecute(Ljava/lang/Throwable;)V */
    public static void onPostExecute$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.print.PrintHelper$1) self).val$cancellationSignal;
                    i0 = ((api.android.os.CancellationSignal) o0).isCanceled();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.print.PrintHelper$1) self).val$writeResultCallback;
                    ((api.android.print.PrintDocumentAdapter$WriteResultCallback) arg1).onWriteCancelled();
                    block = 5; continue;
                case 2:
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.androidx.print.PrintHelper$1) self).val$writeResultCallback;
                    o0 = api.android.print.PageRange.ALL_PAGES;
                    o0 = new api.android.print.PageRange[] {(api.android.print.PageRange) o0};
                    ((api.android.print.PrintDocumentAdapter$WriteResultCallback) arg1).onWriteFinished(o0);
                    block = 5; continue;
                case 4:
                    o0 = "PrintHelper";
                    o1 = "Error writing printed content";
                    api.io.sentry.android.core.SentryLogcatAdapter.e(o0, o1, arg1);
                    arg1 = ((api.androidx.print.PrintHelper$1) self).val$writeResultCallback;
                    i0 = 0;
                    o0 = null;
                    ((api.android.print.PrintDocumentAdapter$WriteResultCallback) arg1).onWriteFailed(o0);
                case 5:
                    return;
            }
        }
    }
}
