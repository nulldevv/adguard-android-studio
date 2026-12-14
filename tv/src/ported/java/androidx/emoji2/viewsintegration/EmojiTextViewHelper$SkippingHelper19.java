package androidx.emoji2.viewsintegration;

/** EmojiTextViewHelper.java */
class EmojiTextViewHelper$SkippingHelper19 extends androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal {
    private final androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19 mHelperDelegate;

    public EmojiTextViewHelper$SkippingHelper19(android.widget.TextView textView) {
        super();
        androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19 helperInternal19 = new androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19(textView);
        this.mHelperDelegate = helperInternal19;
    }

    private boolean skipBecauseEmojiCompatNotInitialized() {
        boolean flag = androidx.emoji2.text.EmojiCompat.isConfigured();
        return (flag ^ true);
    }

    public android.text.InputFilter[] getFilters(android.text.InputFilter[] array) {
        boolean flag = this.skipBecauseEmojiCompatNotInitialized();
        if (!flag) {
            androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19 helperInternal19 = this.mHelperDelegate;
            return helperInternal19.getFilters(array);
        }
        return array;
    }

    public boolean isEnabled() {
        androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19 helperInternal19 = this.mHelperDelegate;
        return helperInternal19.isEnabled();
    }

    public void setAllCaps(boolean flag) {
        boolean flag2 = this.skipBecauseEmojiCompatNotInitialized();
        if (!flag2) {
            androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19 helperInternal19 = this.mHelperDelegate;
            helperInternal19.setAllCaps(flag);
            return;
        }
    }

    public void setEnabled(boolean flag) {
        boolean flag2 = this.skipBecauseEmojiCompatNotInitialized();
        if (!flag2) {
            androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19 helperInternal19 = this.mHelperDelegate;
            helperInternal19.setEnabled(flag);
            return;
        }
        androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19 helperInternal192 = this.mHelperDelegate;
        helperInternal192.setEnabledUnsafe(flag);
    }

    public void updateTransformationMethod() {
        boolean flag = this.skipBecauseEmojiCompatNotInitialized();
        if (!flag) {
            androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19 helperInternal19 = this.mHelperDelegate;
            helperInternal19.updateTransformationMethod();
            return;
        }
    }

    public android.text.method.TransformationMethod wrapTransformationMethod(android.text.method.TransformationMethod transformationMethod) {
        boolean flag = this.skipBecauseEmojiCompatNotInitialized();
        if (!flag) {
            androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19 helperInternal19 = this.mHelperDelegate;
            return helperInternal19.wrapTransformationMethod(transformationMethod);
        }
        return transformationMethod;
    }
}
