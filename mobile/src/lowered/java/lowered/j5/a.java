package lowered.j5;

/** j5.a */
public final class a {
    /** Lj5/a; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.j5.a.$allocate();
        ((api.j5.a) o0).$init();
        api.j5.a.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.android.text.method.LinkMovementMethod) self).$init();
        return;
    }

    /** a(Landroid/widget/TextView;Ljava/lang/String;I)Z */
    public static int a(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.android.widget.TextView) arg1).getPaint();
                    o0 = "getPaint(...)";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = api.android.graphics.Rect.$allocate();
                    ((api.android.graphics.Rect) o0).$init();
                    i1 = ((api.java.lang.String) arg2).length();
                    i2 = 0;
                    o2 = null;
                    ((api.android.graphics.Paint) arg1).getTextBounds(arg2, i2, i1, o0);
                    iA1 = ((api.android.graphics.Rect) o0).left;
                    if (arg3 < iA1) { block = 2; continue; }
                case 1:
                    iA1 = ((api.android.graphics.Rect) o0).right;
                    if (arg3 <= iA1) { block = 3; continue; }
                case 2:
                    i2 = 1;
                case 3:
                    return i2;
            }
        }
    }

    /** onTouchEvent(Landroid/widget/TextView;Landroid/text/Spannable;Landroid/view/MotionEvent;)Z */
    public static int onTouchEvent(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 14; continue; }
                case 1:
                    if (arg3 == null) { block = 14; continue; }
                case 2:
                    i0 = (arg2 instanceof api.android.text.SpannableString ? 1 : 0);
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 14; continue;
                case 4:
                    i0 = ((api.android.view.MotionEvent) arg3).getAction();
                    i1 = 1;
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    if (i0 == i1) { block = 8; continue; }
                case 6:
                    i2 = 2;
                    if (i0 == i2) { block = 8; continue; }
                case 7:
                    block = 13; continue;
                case 8:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.android.text.SpannableString.class);
                    i2 = ((api.android.text.SpannableString) o0).length();
                    o3 = api.android.text.style.URLSpan.class;
                    i4 = 0;
                    o4 = null;
                    o2 = ((api.android.text.SpannableString) o0).getSpans(i4, i2, o3);
                    o3 = "getSpans(...)";
                    api.kotlin.jvm.internal.p.f(o2, o3);
                    o2 = bridge.Runtime.cast(o2, api.android.text.style.URLSpan[].class);
                    i3 = java.lang.reflect.Array.getLength(o2);
                case 9:
                    if (i4 >= i3) { block = 13; continue; }
                case 10:
                    o5 = ((Object[]) o2)[i4];
                    i6 = ((api.android.text.SpannableString) o0).getSpanStart(o5);
                    i5 = ((api.android.text.SpannableString) o0).getSpanEnd(o5);
                    o7 = ((api.android.widget.TextView) arg1).getText();
                    o5 = ((api.java.lang.CharSequence) o7).subSequence(i6, i5);
                    o5 = ((api.java.lang.Object) o5).$toString();
                    i6 = Float.floatToRawIntBits(((api.android.view.MotionEvent) arg3).getX());
                    i6 = (int) Float.intBitsToFloat(i6);
                    i5 = ((api.j5.a) self).a(arg1, o5, i6);
                    if (i5 == 0) { block = 12; continue; }
                case 11:
                    return i1;
                case 12:
                    i4 = i4 + 1;
                    block = 9; continue;
                case 13:
                    iA1 = ((api.android.text.method.LinkMovementMethod) self).$parent$onTouchEvent(arg1, arg2, arg3);
                    return iA1;
                case 14:
                    iA1 = ((api.android.text.method.LinkMovementMethod) self).$parent$onTouchEvent(arg1, arg2, arg3);
                    return iA1;
            }
        }
    }
}
