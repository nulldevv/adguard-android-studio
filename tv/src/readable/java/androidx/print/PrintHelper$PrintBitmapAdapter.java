package androidx.print;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import android.print.PageRange;
import android.print.PrintAttributes;
import android.print.PrintDocumentAdapter;
import android.print.PrintDocumentAdapter.LayoutResultCallback;
import android.print.PrintDocumentAdapter.WriteResultCallback;
import android.print.PrintDocumentInfo.Builder;
import androidx.print.PrintHelper$OnPrintFinishCallback;

/** PrintHelper.java */
class PrintHelper$PrintBitmapAdapter extends PrintDocumentAdapter {
    private PrintAttributes mAttributes;
    private final Bitmap mBitmap;
    private final PrintHelper$OnPrintFinishCallback mCallback;
    private final int mFittingMode;
    private final String mJobName;
    final PrintHelper this$0;

    public PrintHelper$PrintBitmapAdapter(PrintHelper this$0, String mJobName, int mFittingMode, Bitmap mBitmap, PrintHelper$OnPrintFinishCallback mCallback) {
        this.this$0 = this$0;
        this.mJobName = mJobName;
        this.mFittingMode = mFittingMode;
        this.mBitmap = mBitmap;
        this.mCallback = mCallback;
    }

    public void onFinish() {
        PrintHelper$OnPrintFinishCallback mCallback = this.mCallback;
        if (mCallback != null) {
            mCallback.onFinish();
        }
    }

    public void onLayout(PrintAttributes printAttributes, PrintAttributes mAttributes, CancellationSignal cancellationSignal, LayoutResultCallback layoutResultCallback, Bundle bundle) {
        this.mAttributes = mAttributes;
        layoutResultCallback.onLayoutFinished(new Builder(this.mJobName).setContentType(1).setPageCount(1).build(), mAttributes.equals(printAttributes) ^ true);
    }

    public void onWrite(PageRange[] values, ParcelFileDescriptor parcelFileDescriptor, CancellationSignal cancellationSignal, WriteResultCallback writeResultCallback) {
        this.this$0.writeBitmap(this.mAttributes, this.mFittingMode, this.mBitmap, parcelFileDescriptor, cancellationSignal, writeResultCallback);
    }
}
