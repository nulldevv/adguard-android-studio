package androidx.core.text.method;

/** LinkMovementMethodCompat.java */
public class LinkMovementMethodCompat extends android.text.method.LinkMovementMethod {
    private static androidx.core.text.method.LinkMovementMethodCompat sInstance;

    private LinkMovementMethodCompat() {
        super();
    }

    public static androidx.core.text.method.LinkMovementMethodCompat getInstance() {
        androidx.core.text.method.LinkMovementMethodCompat linkMovementMethodCompat = androidx.core.text.method.LinkMovementMethodCompat.sInstance;
        if (linkMovementMethodCompat != null) {
            return androidx.core.text.method.LinkMovementMethodCompat.sInstance;
        }
        androidx.core.text.method.LinkMovementMethodCompat linkMovementMethodCompat2 = new androidx.core.text.method.LinkMovementMethodCompat();
        androidx.core.text.method.LinkMovementMethodCompat.sInstance = linkMovementMethodCompat2;
        return androidx.core.text.method.LinkMovementMethodCompat.sInstance;
    }

    public boolean onTouchEvent(android.widget.TextView textView, android.text.Spannable spannable, android.view.MotionEvent motionEvent) {
        boolean flag = androidx.core.os.BuildCompat.isAtLeastV();
        if (flag) {
            return super.onTouchEvent(textView, spannable, motionEvent);
        }
        int value = motionEvent.getAction();
        if (value == 1) {
            float value2 = motionEvent.getX();
            int value3 = (int) value2;
            float value4 = motionEvent.getY();
            int value5 = (int) value4;
            int value6 = textView.getTotalPaddingLeft();
            int value7 = (value3 - value6);
            int value8 = textView.getTotalPaddingTop();
            int value9 = (value5 - value8);
            int value10 = ((android.view.View) textView).getScrollX();
            int value11 = (value7 + value10);
            int value12 = ((android.view.View) textView).getScrollY();
            int value13 = (value9 + value12);
            android.text.Layout layout = textView.getLayout();
            if (value13 < 0) {
                android.text.Selection.removeSelection(spannable);
                return android.text.method.Touch.onTouchEvent(textView, spannable, motionEvent);
            }
            int value14 = layout.getHeight();
            if (value13 <= value14) {
                int value15 = layout.getLineForVertical(value13);
                float value16 = (float) value11;
                float value17 = layout.getLineLeft(value15);
                int value18 = (value16 == value17 ? 0 : value16 < value17 ? -1 : 1);
                if (value18 < 0) {
                    android.text.Selection.removeSelection(spannable);
                    return android.text.method.Touch.onTouchEvent(textView, spannable, motionEvent);
                }
                float value19 = layout.getLineRight(value15);
                int value20 = (value16 == value19 ? 0 : value16 > value19 ? 1 : -1);
                if (value20 <= 0) {
                    return super.onTouchEvent(textView, spannable, motionEvent);
                }
                android.text.Selection.removeSelection(spannable);
                return android.text.method.Touch.onTouchEvent(textView, spannable, motionEvent);
            }
            android.text.Selection.removeSelection(spannable);
            return android.text.method.Touch.onTouchEvent(textView, spannable, motionEvent);
        }
        if (value != 0) {
            return super.onTouchEvent(textView, spannable, motionEvent);
        }
        float value21 = motionEvent.getX();
        int value22 = (int) value21;
        float value23 = motionEvent.getY();
        int value24 = (int) value23;
        int value25 = textView.getTotalPaddingLeft();
        int value26 = (value22 - value25);
        int value27 = textView.getTotalPaddingTop();
        int value28 = (value24 - value27);
        int value29 = ((android.view.View) textView).getScrollX();
        int value30 = (value26 + value29);
        int value31 = ((android.view.View) textView).getScrollY();
        int value32 = (value28 + value31);
        android.text.Layout layout2 = textView.getLayout();
        if (value32 < 0) {
            android.text.Selection.removeSelection(spannable);
            return android.text.method.Touch.onTouchEvent(textView, spannable, motionEvent);
        }
        int value33 = layout2.getHeight();
        if (value32 <= value33) {
            int value34 = layout2.getLineForVertical(value32);
            float value35 = (float) value30;
            float value36 = layout2.getLineLeft(value34);
            int value37 = (value35 == value36 ? 0 : value35 < value36 ? -1 : 1);
            if (value37 < 0) {
                android.text.Selection.removeSelection(spannable);
                return android.text.method.Touch.onTouchEvent(textView, spannable, motionEvent);
            }
            float value38 = layout2.getLineRight(value34);
            int value39 = (value35 == value38 ? 0 : value35 > value38 ? 1 : -1);
            if (value39 <= 0) {
                return super.onTouchEvent(textView, spannable, motionEvent);
            }
            android.text.Selection.removeSelection(spannable);
            return android.text.method.Touch.onTouchEvent(textView, spannable, motionEvent);
        }
        android.text.Selection.removeSelection(spannable);
        return android.text.method.Touch.onTouchEvent(textView, spannable, motionEvent);
    }
}
