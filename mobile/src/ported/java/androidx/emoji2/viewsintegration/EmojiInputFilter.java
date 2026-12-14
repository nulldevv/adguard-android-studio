package androidx.emoji2.viewsintegration;

/** EmojiInputFilter.java */
final class EmojiInputFilter implements android.text.InputFilter {
    private androidx.emoji2.text.EmojiCompat$InitCallback mInitCallback;
    private final android.widget.TextView mTextView;

    public EmojiInputFilter(android.widget.TextView textView) {
        this.mTextView = textView;
    }

    private androidx.emoji2.text.EmojiCompat$InitCallback getInitCallback() {
        androidx.emoji2.text.EmojiCompat$InitCallback initCallback = this.mInitCallback;
        if (initCallback != null) {
            return this.mInitCallback;
        }
        android.widget.TextView textView = this.mTextView;
        androidx.emoji2.viewsintegration.EmojiInputFilter$InitCallbackImpl initCallbackImpl = new androidx.emoji2.viewsintegration.EmojiInputFilter$InitCallbackImpl(textView, this);
        this.mInitCallback = initCallbackImpl;
        return this.mInitCallback;
    }

    public static void updateSelection(android.text.Spannable spannable, int value, int value2) {
        if (value < 0) {
            if (value < 0) {
                if (value2 < 0) {
                    return;
                }
                android.text.Selection.setSelection(spannable, value2);
                return;
            }
            android.text.Selection.setSelection(spannable, value);
            return;
        }
        if (value2 < 0) {
            if (value < 0) {
                if (value2 < 0) {
                    return;
                }
                android.text.Selection.setSelection(spannable, value2);
                return;
            }
            android.text.Selection.setSelection(spannable, value);
            return;
        }
        android.text.Selection.setSelection(spannable, value, value2);
    }

    public CharSequence filter(CharSequence charSequence, int value, int value2, android.text.Spanned spanned, int value3, int value4) {
        android.widget.TextView textView = this.mTextView;
        boolean flag = ((android.view.View) textView).isInEditMode();
        if (!flag) {
            androidx.emoji2.text.EmojiCompat emojiCompat = androidx.emoji2.text.EmojiCompat.get();
            int value5 = emojiCompat.getLoadState();
            if (value5 == 0) {
                androidx.emoji2.text.EmojiCompat emojiCompat2 = androidx.emoji2.text.EmojiCompat.get();
                androidx.emoji2.text.EmojiCompat$InitCallback initCallback = this.getInitCallback();
                emojiCompat2.registerInitCallback(initCallback);
                return charSequence;
            }
            if (value5 == 1) {
                if (value4 != 0) {
                    if (charSequence == null) {
                        return charSequence;
                    }
                    if (value != 0) {
                        CharSequence charSequence2 = charSequence.subSequence(value, value2);
                        androidx.emoji2.text.EmojiCompat emojiCompat3 = androidx.emoji2.text.EmojiCompat.get();
                        int value6 = charSequence2.length();
                        return emojiCompat3.process(charSequence2, 0, value6);
                    }
                    int value7 = charSequence.length();
                    if (value2 != value7) {
                        CharSequence charSequence3 = charSequence.subSequence(value, value2);
                        androidx.emoji2.text.EmojiCompat emojiCompat4 = androidx.emoji2.text.EmojiCompat.get();
                        int value8 = charSequence3.length();
                        return emojiCompat4.process(charSequence3, 0, value8);
                    }
                    androidx.emoji2.text.EmojiCompat emojiCompat5 = androidx.emoji2.text.EmojiCompat.get();
                    int value9 = charSequence.length();
                    return emojiCompat5.process(charSequence, 0, value9);
                }
                if (value3 != 0) {
                    if (charSequence == null) {
                        return charSequence;
                    }
                    if (value != 0) {
                        CharSequence charSequence4 = charSequence.subSequence(value, value2);
                        androidx.emoji2.text.EmojiCompat emojiCompat6 = androidx.emoji2.text.EmojiCompat.get();
                        int value10 = charSequence4.length();
                        return emojiCompat6.process(charSequence4, 0, value10);
                    }
                    int value11 = charSequence.length();
                    if (value2 != value11) {
                        CharSequence charSequence5 = charSequence.subSequence(value, value2);
                        androidx.emoji2.text.EmojiCompat emojiCompat7 = androidx.emoji2.text.EmojiCompat.get();
                        int value12 = charSequence5.length();
                        return emojiCompat7.process(charSequence5, 0, value12);
                    }
                    androidx.emoji2.text.EmojiCompat emojiCompat8 = androidx.emoji2.text.EmojiCompat.get();
                    int value13 = charSequence.length();
                    return emojiCompat8.process(charSequence, 0, value13);
                }
                int value14 = ((CharSequence) spanned).length();
                if (value14 != 0) {
                    if (charSequence == null) {
                        return charSequence;
                    }
                    if (value != 0) {
                        CharSequence charSequence6 = charSequence.subSequence(value, value2);
                        androidx.emoji2.text.EmojiCompat emojiCompat9 = androidx.emoji2.text.EmojiCompat.get();
                        int value15 = charSequence6.length();
                        return emojiCompat9.process(charSequence6, 0, value15);
                    }
                    int value16 = charSequence.length();
                    if (value2 != value16) {
                        CharSequence charSequence7 = charSequence.subSequence(value, value2);
                        androidx.emoji2.text.EmojiCompat emojiCompat10 = androidx.emoji2.text.EmojiCompat.get();
                        int value17 = charSequence7.length();
                        return emojiCompat10.process(charSequence7, 0, value17);
                    }
                    androidx.emoji2.text.EmojiCompat emojiCompat11 = androidx.emoji2.text.EmojiCompat.get();
                    int value18 = charSequence.length();
                    return emojiCompat11.process(charSequence, 0, value18);
                }
                android.widget.TextView textView2 = this.mTextView;
                CharSequence charSequence8 = textView2.getText();
                if (charSequence != charSequence8) {
                    if (charSequence == null) {
                        return charSequence;
                    }
                    if (value != 0) {
                        CharSequence charSequence9 = charSequence.subSequence(value, value2);
                        androidx.emoji2.text.EmojiCompat emojiCompat12 = androidx.emoji2.text.EmojiCompat.get();
                        int value19 = charSequence9.length();
                        return emojiCompat12.process(charSequence9, 0, value19);
                    }
                    int value20 = charSequence.length();
                    if (value2 != value20) {
                        CharSequence charSequence10 = charSequence.subSequence(value, value2);
                        androidx.emoji2.text.EmojiCompat emojiCompat13 = androidx.emoji2.text.EmojiCompat.get();
                        int value21 = charSequence10.length();
                        return emojiCompat13.process(charSequence10, 0, value21);
                    }
                    androidx.emoji2.text.EmojiCompat emojiCompat14 = androidx.emoji2.text.EmojiCompat.get();
                    int value22 = charSequence.length();
                    return emojiCompat14.process(charSequence, 0, value22);
                }
                return charSequence;
            }
            if (value5 == 3) {
                androidx.emoji2.text.EmojiCompat emojiCompat15 = androidx.emoji2.text.EmojiCompat.get();
                androidx.emoji2.text.EmojiCompat$InitCallback initCallback2 = this.getInitCallback();
                emojiCompat15.registerInitCallback(initCallback2);
                return charSequence;
            }
            return charSequence;
        }
        return charSequence;
    }
}
