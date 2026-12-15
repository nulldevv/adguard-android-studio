package lowered.com.google.android.material.floatingactionbutton;

/** BaseMotionStrategy.java (com.google.android.material.floatingactionbutton.BaseMotionStrategy$1) */
public final class BaseMotionStrategy$1 {
    /** Lcom/google/android/material/floatingactionbutton/BaseMotionStrategy; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/floatingactionbutton/BaseMotionStrategy;Ljava/lang/Class;Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy$1) self).this$0 = arg1;
        ((api.android.util.Property) self).$init(arg2, arg3);
        return;
    }

    /** get(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;)Ljava/lang/Float; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).originalTextCsl;
        o1 = ((api.android.view.View) arg1).getDrawableState();
        o2 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy$1) self).this$0;
        o2 = api.com.google.android.material.floatingactionbutton.BaseMotionStrategy.access$000(o2);
        o2 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o2).originalTextCsl;
        i2 = ((api.android.content.res.ColorStateList) o2).getDefaultColor();
        i0 = ((api.android.content.res.ColorStateList) o0).getColorForState(o1, i2);
        i0 = api.android.graphics.Color.alpha(i0);
        iA1 = ((api.android.widget.TextView) arg1).getCurrentTextColor();
        iA1 = api.android.graphics.Color.alpha(iA1);
        iA1 = Float.floatToRawIntBits((float) iA1);
        i1 = 0x437f0000;
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i1));
        i0 = Float.floatToRawIntBits((float) i0);
        iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) / Float.intBitsToFloat(i0));
        i0 = 0;
        o0 = null;
        i1 = 0x3f800000;
        iA1 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(i0), Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1)));
        arg1 = api.java.lang.Float.valueOf(Float.intBitsToFloat(iA1));
        return arg1;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.class);
        arg1 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy$1) self).get(arg1);
        return arg1;
    }

    /** set(Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Ljava/lang/Float;)V */
    public static void set(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).originalTextCsl;
                    o1 = ((api.android.view.View) arg1).getDrawableState();
                    o2 = ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy$1) self).this$0;
                    o2 = api.com.google.android.material.floatingactionbutton.BaseMotionStrategy.access$000(o2);
                    o2 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) o2).originalTextCsl;
                    i2 = ((api.android.content.res.ColorStateList) o2).getDefaultColor();
                    i0 = ((api.android.content.res.ColorStateList) o0).getColorForState(o1, i2);
                    i1 = api.android.graphics.Color.alpha(i0);
                    i1 = Float.floatToRawIntBits((float) i1);
                    i2 = 0x437f0000;
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) / Float.intBitsToFloat(i2));
                    i3 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
                    i4 = 0;
                    o4 = null;
                    i1 = Float.floatToRawIntBits(api.com.google.android.material.animation.AnimationUtils.lerp(Float.intBitsToFloat(i4), Float.intBitsToFloat(i1), Float.intBitsToFloat(i3)));
                    i1 = Float.floatToRawIntBits(Float.intBitsToFloat(i1) * Float.intBitsToFloat(i2));
                    i1 = (int) Float.intBitsToFloat(i1);
                    i2 = api.android.graphics.Color.red(i0);
                    i3 = api.android.graphics.Color.green(i0);
                    i0 = api.android.graphics.Color.blue(i0);
                    i0 = api.android.graphics.Color.argb(i1, i2, i3, i0);
                    o0 = api.android.content.res.ColorStateList.valueOf(i0);
                    iA2 = Float.floatToRawIntBits(((api.java.lang.Float) arg2).floatValue());
                    i1 = 0x3f800000;
                    iA2 = bridge.Runtime.cmpl(Float.intBitsToFloat(iA2), Float.intBitsToFloat(i1));
                    if (iA2 != 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).originalTextCsl;
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).silentlyUpdateTextColor(arg2);
                    block = 3; continue;
                case 2:
                    ((api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton) arg1).silentlyUpdateTextColor(o0);
                case 3:
                    return;
            }
        }
    }

    /** set(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void set$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton.class);
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.Float.class);
        ((api.com.google.android.material.floatingactionbutton.BaseMotionStrategy$1) self).set(arg1, arg2);
        return;
    }
}
