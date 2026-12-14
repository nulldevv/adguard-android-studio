package androidx.emoji2.text;

/** SpannableBuilder.java */
class SpannableBuilder$WatcherWrapper implements android.text.TextWatcher, android.text.SpanWatcher {
    private final java.util.concurrent.atomic.AtomicInteger mBlockCalls;
    final Object mObject;

    public SpannableBuilder$WatcherWrapper(Object object) {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = new java.util.concurrent.atomic.AtomicInteger(0);
        this.mBlockCalls = atomicInteger;
        this.mObject = object;
    }

    private boolean isEmojiSpan(Object object) {
        return object instanceof androidx.emoji2.text.EmojiSpan;
    }

    public void afterTextChanged(android.text.Editable editable) {
        Object object = this.mObject;
        android.text.TextWatcher textWatcher = (android.text.TextWatcher) object;
        textWatcher.afterTextChanged(editable);
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {
        Object object = this.mObject;
        android.text.TextWatcher textWatcher = (android.text.TextWatcher) object;
        textWatcher.beforeTextChanged(charSequence, value, value2, value3);
    }

    public final void blockCalls() {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.mBlockCalls;
        atomicInteger.incrementAndGet();
    }

    public void onSpanAdded(android.text.Spannable spannable, Object object, int value, int value2) {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.mBlockCalls;
        int value3 = atomicInteger.get();
        if (value3 <= 0) {
            Object object2 = this.mObject;
            android.text.SpanWatcher spanWatcher = (android.text.SpanWatcher) object2;
            spanWatcher.onSpanAdded(spannable, object, value, value2);
            return;
        }
        boolean flag = this.isEmojiSpan(object);
        if (!flag) {
            Object object3 = this.mObject;
            android.text.SpanWatcher spanWatcher2 = (android.text.SpanWatcher) object3;
            spanWatcher2.onSpanAdded(spannable, object, value, value2);
            return;
        }
    }

    public void onSpanChanged(android.text.Spannable spannable, Object object, int value, int value2, int value3, int value4) {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.mBlockCalls;
        int value5 = atomicInteger.get();
        if (value5 <= 0) {
            Object object2 = this.mObject;
            android.text.SpanWatcher spanWatcher = (android.text.SpanWatcher) object2;
            spanWatcher.onSpanChanged(spannable, object, value, value2, value3, value4);
            return;
        }
        boolean flag = this.isEmojiSpan(object);
        if (!flag) {
            Object object3 = this.mObject;
            android.text.SpanWatcher spanWatcher2 = (android.text.SpanWatcher) object3;
            spanWatcher2.onSpanChanged(spannable, object, value, value2, value3, value4);
            return;
        }
    }

    public void onSpanRemoved(android.text.Spannable spannable, Object object, int value, int value2) {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.mBlockCalls;
        int value3 = atomicInteger.get();
        if (value3 <= 0) {
            Object object2 = this.mObject;
            android.text.SpanWatcher spanWatcher = (android.text.SpanWatcher) object2;
            spanWatcher.onSpanRemoved(spannable, object, value, value2);
            return;
        }
        boolean flag = this.isEmojiSpan(object);
        if (!flag) {
            Object object3 = this.mObject;
            android.text.SpanWatcher spanWatcher2 = (android.text.SpanWatcher) object3;
            spanWatcher2.onSpanRemoved(spannable, object, value, value2);
            return;
        }
    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {
        Object object = this.mObject;
        android.text.TextWatcher textWatcher = (android.text.TextWatcher) object;
        textWatcher.onTextChanged(charSequence, value, value2, value3);
    }

    public final void unblockCalls() {
        java.util.concurrent.atomic.AtomicInteger atomicInteger = this.mBlockCalls;
        atomicInteger.decrementAndGet();
    }
}
