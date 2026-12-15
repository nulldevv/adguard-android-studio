package androidx.browser.browseractions;

import a6.a;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$ViewHolderItem;
import java.util.concurrent.ExecutionException;

/** BrowserActionsFallbackMenuAdapter.java */
class BrowserActionsFallbackMenuAdapter$1 implements Runnable {
    final BrowserActionsFallbackMenuAdapter this$0;
    final a val$bitmapFuture;
    final String val$titleText;
    final BrowserActionsFallbackMenuAdapter$ViewHolderItem val$viewHolder;

    public BrowserActionsFallbackMenuAdapter$1(BrowserActionsFallbackMenuAdapter this$0, String val$titleText, BrowserActionsFallbackMenuAdapter$ViewHolderItem val$viewHolder, a val$bitmapFuture) {
        this.this$0 = this$0;
        this.val$titleText = val$titleText;
        this.val$viewHolder = val$viewHolder;
        this.val$bitmapFuture = val$bitmapFuture;
    }

    public void run() {
        if (TextUtils.equals(this.val$titleText, this.val$viewHolder.mText.getText())) {
            Bitmap bitmap;
            try {
                bitmap = (Bitmap)this.val$bitmapFuture.get();
            } catch (InterruptedException | ExecutionException executionException) {
                bitmap = null;
            }

            if (bitmap != null) {
                this.val$viewHolder.mIcon.setVisibility(0);
                this.val$viewHolder.mIcon.setImageBitmap(bitmap);
            } else {
                this.val$viewHolder.mIcon.setVisibility(4);
                this.val$viewHolder.mIcon.setImageBitmap(null);
            }
        }
    }
}
