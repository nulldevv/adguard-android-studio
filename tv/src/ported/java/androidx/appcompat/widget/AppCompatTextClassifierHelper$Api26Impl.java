package androidx.appcompat.widget;

/** AppCompatTextClassifierHelper.java */
final class AppCompatTextClassifierHelper$Api26Impl {
    private AppCompatTextClassifierHelper$Api26Impl() {}

    public static android.view.textclassifier.TextClassifier getTextClassifier(android.widget.TextView textView) {
        android.content.Context context = ((android.view.View) textView).getContext();
        Class type = android.view.textclassifier.TextClassificationManager.class;
        Object object = context.getSystemService(type);
        android.view.textclassifier.TextClassificationManager textClassificationManager = (android.view.textclassifier.TextClassificationManager) object;
        if (textClassificationManager == null) {
            return android.view.textclassifier.TextClassifier.NO_OP;
        }
        return textClassificationManager.getTextClassifier();
    }
}
