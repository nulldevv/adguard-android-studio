package androidx.emoji2.text;

/** EmojiProcessor.java */
class EmojiProcessor$EmojiProcessAddSpanCallback implements androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback {
    private final androidx.emoji2.text.EmojiCompat$SpanFactory mSpanFactory;
    public androidx.emoji2.text.UnprecomputeTextOnModificationSpannable spannable;

    public EmojiProcessor$EmojiProcessAddSpanCallback(androidx.emoji2.text.UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable, androidx.emoji2.text.EmojiCompat$SpanFactory spanFactory) {
        this.spannable = unprecomputeTextOnModificationSpannable;
        this.mSpanFactory = spanFactory;
    }

    public androidx.emoji2.text.UnprecomputeTextOnModificationSpannable getResultTyped() {
        return this.spannable;
    }

    public Object getResult() {
        androidx.emoji2.text.UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable = this.getResultTyped();
        return unprecomputeTextOnModificationSpannable;
    }

    public boolean handleEmoji(CharSequence charSequence, int value, int value2, androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        boolean flag = typefaceEmojiRasterizer.isPreferredSystemRender();
        if (!flag) {
            androidx.emoji2.text.UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable = this.spannable;
            if (unprecomputeTextOnModificationSpannable != null) {
                androidx.emoji2.text.EmojiCompat$SpanFactory spanFactory = this.mSpanFactory;
                androidx.emoji2.text.EmojiSpan emojiSpan = spanFactory.createSpan(typefaceEmojiRasterizer);
                androidx.emoji2.text.UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable2 = this.spannable;
                unprecomputeTextOnModificationSpannable2.setSpan((Object) emojiSpan, value, value2, 33);
                return true;
            }
            boolean flag2 = charSequence instanceof android.text.Spannable;
            if (!flag2) {
                android.text.SpannableString spannableString = new android.text.SpannableString(charSequence);
                androidx.emoji2.text.UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable3 = new androidx.emoji2.text.UnprecomputeTextOnModificationSpannable((android.text.Spannable) spannableString);
                this.spannable = unprecomputeTextOnModificationSpannable3;
                androidx.emoji2.text.EmojiCompat$SpanFactory spanFactory2 = this.mSpanFactory;
                androidx.emoji2.text.EmojiSpan emojiSpan2 = spanFactory2.createSpan(typefaceEmojiRasterizer);
                androidx.emoji2.text.UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable4 = this.spannable;
                unprecomputeTextOnModificationSpannable4.setSpan((Object) emojiSpan2, value, value2, 33);
                return true;
            }
            android.text.Spannable spannable2 = (android.text.Spannable) charSequence;
            androidx.emoji2.text.UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable5 = new androidx.emoji2.text.UnprecomputeTextOnModificationSpannable(spannable2);
            this.spannable = unprecomputeTextOnModificationSpannable5;
            androidx.emoji2.text.EmojiCompat$SpanFactory spanFactory3 = this.mSpanFactory;
            androidx.emoji2.text.EmojiSpan emojiSpan3 = spanFactory3.createSpan(typefaceEmojiRasterizer);
            androidx.emoji2.text.UnprecomputeTextOnModificationSpannable unprecomputeTextOnModificationSpannable6 = this.spannable;
            unprecomputeTextOnModificationSpannable6.setSpan((Object) emojiSpan3, value, value2, 33);
            return true;
        }
        return true;
    }
}
