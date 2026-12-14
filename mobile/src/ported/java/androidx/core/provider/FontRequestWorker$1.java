package androidx.core.provider;

/** FontRequestWorker.java */
class FontRequestWorker$1 implements java.util.concurrent.Callable {
    final android.content.Context val$context;
    final String val$id;
    final androidx.core.provider.FontRequest val$request;
    final int val$style;

    public FontRequestWorker$1(String text, android.content.Context context, androidx.core.provider.FontRequest fontRequest, int value) {
        this.val$id = text;
        this.val$context = context;
        this.val$request = fontRequest;
        this.val$style = value;
    }

    public androidx.core.provider.FontRequestWorker$TypefaceResult callTyped() {
        String text = this.val$id;
        android.content.Context context = this.val$context;
        androidx.core.provider.FontRequest fontRequest = this.val$request;
        int value = this.val$style;
        return androidx.core.provider.FontRequestWorker.getFontSync(text, context, fontRequest, value);
    }

    public Object call() {
        androidx.core.provider.FontRequestWorker$TypefaceResult typefaceResult = this.callTyped();
        return typefaceResult;
    }
}
