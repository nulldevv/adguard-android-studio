package lowered.androidx.browser.browseractions;

/** androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1 */
public final class BrowserActionsFallbackMenuAdapter$1 {
    /** Landroidx/browser/browseractions/BrowserActionsFallbackMenuAdapter; */
    public Object this$0;
    /** La6/a; */
    public Object val$bitmapFuture;
    public String val$titleText;
    /** Landroidx/browser/browseractions/BrowserActionsFallbackMenuAdapter$ViewHolderItem; */
    public Object val$viewHolder;

    /** <init>(Landroidx/browser/browseractions/BrowserActionsFallbackMenuAdapter;Ljava/lang/String;Landroidx/browser/browseractions/BrowserActionsFallbackMenuAdapter$ViewHolderItem;La6/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1) self).this$0 = arg1;
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1) self).val$titleText = arg2;
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1) self).val$viewHolder = arg3;
        ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1) self).val$bitmapFuture = arg4;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1) self).val$titleText;
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1) self).val$viewHolder;
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$ViewHolderItem) o1).mText;
                    o1 = ((api.android.widget.TextView) o1).getText();
                    i0 = api.android.text.TextUtils.$equals(o0, o1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    try {
                        o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1) self).val$bitmapFuture;
                        o1 = ((api.java.util.concurrent.Future) o1).get();
                        o1 = bridge.Runtime.cast(o1, api.android.graphics.Bitmap.class);
                    } catch (caught.api.java.util.concurrent.ExecutionException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.InterruptedException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    o1 = o0;
                case 6:
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    o0 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1) self).val$viewHolder;
                    o0 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$ViewHolderItem) o0).mIcon;
                    i2 = 0;
                    o2 = null;
                    ((api.android.widget.ImageView) o0).setVisibility(i2);
                    o0 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1) self).val$viewHolder;
                    o0 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$ViewHolderItem) o0).mIcon;
                    ((api.android.widget.ImageView) o0).setImageBitmap(o1);
                    block = 9; continue;
                case 8:
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1) self).val$viewHolder;
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$ViewHolderItem) o1).mIcon;
                    i2 = 4;
                    ((api.android.widget.ImageView) o1).setVisibility(i2);
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$1) self).val$viewHolder;
                    o1 = ((api.androidx.browser.browseractions.BrowserActionsFallbackMenuAdapter$ViewHolderItem) o1).mIcon;
                    ((api.android.widget.ImageView) o1).setImageBitmap(o0);
                case 9:
                    return;
            }
        }
    }
}
