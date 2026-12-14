package androidx.print;

/** PrintHelper.java */
class PrintHelper$PrintUriAdapter$1$1 implements android.os.CancellationSignal.OnCancelListener {
    final androidx.print.PrintHelper$PrintUriAdapter$1 this$2;

    public PrintHelper$PrintUriAdapter$1$1(androidx.print.PrintHelper$PrintUriAdapter$1 item) {
        this.this$2 = item;
    }

    public void onCancel() {
        androidx.print.PrintHelper$PrintUriAdapter$1 item = this.this$2;
        androidx.print.PrintHelper$PrintUriAdapter printUriAdapter = item.this$1;
        printUriAdapter.cancelLoad();
        androidx.print.PrintHelper$PrintUriAdapter$1 item2 = this.this$2;
        ((android.os.AsyncTask) item2).cancel(false);
    }
}
