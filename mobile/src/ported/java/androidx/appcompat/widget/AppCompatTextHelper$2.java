package androidx.appcompat.widget;

/** AppCompatTextHelper.java */
class AppCompatTextHelper$2 implements Runnable {
    final androidx.appcompat.widget.AppCompatTextHelper this$0;
    final int val$style;
    final android.widget.TextView val$textView;
    final android.graphics.Typeface val$typeface;

    public AppCompatTextHelper$2(androidx.appcompat.widget.AppCompatTextHelper appCompatTextHelper, android.widget.TextView textView, android.graphics.Typeface typeface, int value) {
        this.this$0 = appCompatTextHelper;
        this.val$textView = textView;
        this.val$typeface = typeface;
        this.val$style = value;
    }

    public void run() {
        android.widget.TextView textView = this.val$textView;
        android.graphics.Typeface typeface = this.val$typeface;
        int value = this.val$style;
        textView.setTypeface(typeface, value);
    }
}
