package androidx.appcompat.widget;

/** AppCompatTextClassifierHelper.java */
final class AppCompatTextClassifierHelper {
    private android.view.textclassifier.TextClassifier mTextClassifier;
    private android.widget.TextView mTextView;

    public AppCompatTextClassifierHelper(android.widget.TextView textView) {
        Object object = androidx.core.util.Preconditions.checkNotNull((Object) textView);
        android.widget.TextView textView2 = (android.widget.TextView) object;
        this.mTextView = textView2;
    }

    public android.view.textclassifier.TextClassifier getTextClassifier() {
        android.view.textclassifier.TextClassifier textClassifier = this.mTextClassifier;
        if (textClassifier != null) {
            return textClassifier;
        }
        android.widget.TextView textView = this.mTextView;
        return androidx.appcompat.widget.AppCompatTextClassifierHelper$Api26Impl.getTextClassifier(textView);
    }

    public void setTextClassifier(android.view.textclassifier.TextClassifier textClassifier) {
        this.mTextClassifier = textClassifier;
    }
}
