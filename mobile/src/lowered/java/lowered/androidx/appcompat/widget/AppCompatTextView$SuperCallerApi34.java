package lowered.androidx.appcompat.widget;

/** androidx.appcompat.widget.AppCompatTextView$SuperCallerApi34 */
public final class AppCompatTextView$SuperCallerApi34 {
    /** Landroidx/appcompat/widget/AppCompatTextView; */
    public Object this$0;

    /** <init>(Landroidx/appcompat/widget/AppCompatTextView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.appcompat.widget.AppCompatTextView$SuperCallerApi34) self).this$0 = arg1;
        ((api.androidx.appcompat.widget.AppCompatTextView$SuperCallerApi28) self).$init(arg1);
        return;
    }

    /** setLineHeight(IF)V */
    public static void setLineHeight(Object self, int arg1, float arg2) throws Throwable {
        int bits2 = Float.floatToRawIntBits(arg2);
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatTextView$SuperCallerApi34) self).this$0;
        api.androidx.appcompat.widget.AppCompatTextView.access$1201(o0, arg1, Float.intBitsToFloat(bits2));
        return;
    }
}
