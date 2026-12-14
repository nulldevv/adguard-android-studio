package androidx.emoji2.viewsintegration;

/** EmojiTextViewHelper.java */
public final class EmojiTextViewHelper {
    private final androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal mHelper;

    public EmojiTextViewHelper(android.widget.TextView textView) {
        this(textView, true);
    }

    public EmojiTextViewHelper(android.widget.TextView textView, boolean flag) {
        androidx.core.util.Preconditions.checkNotNull((Object) textView, (Object) "textView cannot be null");
        if (flag) {
            androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19 helperInternal19 = new androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19(textView);
            this.mHelper = helperInternal19;
            return;
        }
        androidx.emoji2.viewsintegration.EmojiTextViewHelper$SkippingHelper19 skippingHelper19 = new androidx.emoji2.viewsintegration.EmojiTextViewHelper$SkippingHelper19(textView);
        this.mHelper = skippingHelper19;
    }

    public android.text.InputFilter[] getFilters(android.text.InputFilter[] array) {
        androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal helperInternal = this.mHelper;
        return helperInternal.getFilters(array);
    }

    public boolean isEnabled() {
        androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal helperInternal = this.mHelper;
        return helperInternal.isEnabled();
    }

    public void setAllCaps(boolean flag) {
        androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal helperInternal = this.mHelper;
        helperInternal.setAllCaps(flag);
    }

    public void setEnabled(boolean flag) {
        androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal helperInternal = this.mHelper;
        helperInternal.setEnabled(flag);
    }

    public void updateTransformationMethod() {
        androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal helperInternal = this.mHelper;
        helperInternal.updateTransformationMethod();
    }

    public android.text.method.TransformationMethod wrapTransformationMethod(android.text.method.TransformationMethod transformationMethod) {
        androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal helperInternal = this.mHelper;
        return helperInternal.wrapTransformationMethod(transformationMethod);
    }
}
