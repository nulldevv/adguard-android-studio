package androidx.appcompat.widget;

import android.graphics.Typeface;
import androidx.appcompat.widget.AppCompatTextHelper$Api28Impl;
import androidx.core.content.res.ResourcesCompat$FontCallback;
import java.lang.ref.WeakReference;

/** AppCompatTextHelper.java */
class AppCompatTextHelper$1 extends ResourcesCompat$FontCallback {
    final AppCompatTextHelper this$0;
    final int val$fontWeight;
    final int val$style;
    final WeakReference val$textViewWeak;

    public AppCompatTextHelper$1(AppCompatTextHelper this$0, int val$fontWeight, int val$style, WeakReference val$textViewWeak) {
        this.this$0 = this$0;
        this.val$fontWeight = val$fontWeight;
        this.val$style = val$style;
        this.val$textViewWeak = val$textViewWeak;
    }

    public void onFontRetrievalFailed(int number) {
    }

    public void onFontRetrieved(Typeface typeface) {
        int number = this.val$fontWeight;
        Typeface typeface2 = typeface;
        if (number != -1) {
            boolean flag = (this.val$style & 2) != 0;

            typeface2 = AppCompatTextHelper$Api28Impl.create(typeface, number, flag);
        }

        this.this$0.onAsyncTypefaceReceived(this.val$textViewWeak, typeface2);
    }
}
