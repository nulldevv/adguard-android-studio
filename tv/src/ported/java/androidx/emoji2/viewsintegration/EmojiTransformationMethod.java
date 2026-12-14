package androidx.emoji2.viewsintegration;

/** EmojiTransformationMethod.java */
class EmojiTransformationMethod implements android.text.method.TransformationMethod {
    private final android.text.method.TransformationMethod mTransformationMethod;

    public EmojiTransformationMethod(android.text.method.TransformationMethod transformationMethod) {
        this.mTransformationMethod = transformationMethod;
    }

    public android.text.method.TransformationMethod getOriginalTransformationMethod() {
        return this.mTransformationMethod;
    }

    public CharSequence getTransformation(CharSequence charSequence, android.view.View view) {
        boolean flag = view.isInEditMode();
        if (!flag) {
            android.text.method.TransformationMethod transformationMethod = this.mTransformationMethod;
            if (transformationMethod == null) {
                if (charSequence == null) {
                    return charSequence;
                }
                androidx.emoji2.text.EmojiCompat emojiCompat = androidx.emoji2.text.EmojiCompat.get();
                int value = emojiCompat.getLoadState();
                if (value == 1) {
                    androidx.emoji2.text.EmojiCompat emojiCompat2 = androidx.emoji2.text.EmojiCompat.get();
                    return emojiCompat2.process(charSequence);
                }
                return charSequence;
            }
            CharSequence charSequence2 = transformationMethod.getTransformation(charSequence, view);
            if (charSequence2 == null) {
                return charSequence2;
            }
            androidx.emoji2.text.EmojiCompat emojiCompat3 = androidx.emoji2.text.EmojiCompat.get();
            int value2 = emojiCompat3.getLoadState();
            if (value2 == 1) {
                androidx.emoji2.text.EmojiCompat emojiCompat4 = androidx.emoji2.text.EmojiCompat.get();
                return emojiCompat4.process(charSequence2);
            }
            return charSequence2;
        }
        return charSequence;
    }

    public void onFocusChanged(android.view.View view, CharSequence charSequence, boolean flag, int value, android.graphics.Rect rect) {
        android.text.method.TransformationMethod transformationMethod = this.mTransformationMethod;
        if (transformationMethod == null) {
            return;
        }
        transformationMethod.onFocusChanged(view, charSequence, flag, value, rect);
    }
}
