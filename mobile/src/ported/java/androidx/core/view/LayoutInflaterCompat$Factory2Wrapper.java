package androidx.core.view;

/** LayoutInflaterCompat.java */
class LayoutInflaterCompat$Factory2Wrapper implements android.view.LayoutInflater.Factory2 {
    final androidx.core.view.LayoutInflaterFactory mDelegateFactory;

    public LayoutInflaterCompat$Factory2Wrapper(androidx.core.view.LayoutInflaterFactory layoutInflaterFactory) {
        this.mDelegateFactory = layoutInflaterFactory;
    }

    public android.view.View onCreateView(android.view.View view, String text, android.content.Context context, android.util.AttributeSet attributeSet) {
        androidx.core.view.LayoutInflaterFactory layoutInflaterFactory = this.mDelegateFactory;
        return layoutInflaterFactory.onCreateView(view, text, context, attributeSet);
    }

    public android.view.View onCreateView(String text, android.content.Context context, android.util.AttributeSet attributeSet) {
        androidx.core.view.LayoutInflaterFactory layoutInflaterFactory = this.mDelegateFactory;
        return layoutInflaterFactory.onCreateView((android.view.View) null, text, context, attributeSet);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.getClass();
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append("{");
        androidx.core.view.LayoutInflaterFactory layoutInflaterFactory = this.mDelegateFactory;
        stringBuilder.append((Object) layoutInflaterFactory);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}
