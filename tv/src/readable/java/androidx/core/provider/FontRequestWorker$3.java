package androidx.core.provider;

import android.content.Context;
import androidx.core.provider.FontRequestWorker$TypefaceResult;
import java.util.concurrent.Callable;

/** FontRequestWorker.java */
class FontRequestWorker$3 implements Callable {
    final Context val$context;
    final String val$id;
    final FontRequest val$request;
    final int val$style;

    public FontRequestWorker$3(String val$id, Context val$context, FontRequest val$request, int val$style) {
        this.val$id = val$id;
        this.val$context = val$context;
        this.val$request = val$request;
        this.val$style = val$style;
    }

    public FontRequestWorker$TypefaceResult call() {
        try {
            return FontRequestWorker.getFontSync(this.val$id, this.val$context, this.val$request, this.val$style);
        } finally {
            return new FontRequestWorker$TypefaceResult(-3);
        }
    }

}
