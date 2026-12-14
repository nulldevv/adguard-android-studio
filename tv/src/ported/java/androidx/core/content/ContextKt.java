package androidx.core.content;

/** Context.kt */
public final class ContextKt {
    private ContextKt() {}

    public static final Object getSystemService(android.content.Context context) {
        kotlin.jvm.internal.p.l(4, "T");
        Class type = Object.class;
        return androidx.core.content.ContextCompat.getSystemService(context, type);
    }

    public static final void withStyledAttributes(android.content.Context context, int value, int[] array, kotlin.jvm.functions.Function1 function1) {
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(value, array);
        function1.invoke((Object) typedArray);
        typedArray.recycle();
    }

    public static final void withStyledAttributes(android.content.Context context, android.util.AttributeSet attributeSet, int[] array, int value, int value2, kotlin.jvm.functions.Function1 function1) {
        android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array, value, value2);
        function1.invoke((Object) typedArray);
        typedArray.recycle();
    }

    public static void withStyledAttributes$default(android.content.Context context, android.util.AttributeSet attributeSet, int[] array, int value, int value2, kotlin.jvm.functions.Function1 function1, int value3, Object object) {
        int value4 = (value3 & 1);
        if (value4 == 0) {
            int value5 = (value3 & 4);
            if (value5 == 0) {
                int value6 = (value3 & 8);
                if (value6 == 0) {
                    android.content.res.TypedArray typedArray = context.obtainStyledAttributes(attributeSet, array, value, value2);
                    function1.invoke((Object) typedArray);
                    typedArray.recycle();
                    return;
                }
                android.content.res.TypedArray typedArray2 = context.obtainStyledAttributes(attributeSet, array, value, 0);
                function1.invoke((Object) typedArray2);
                typedArray2.recycle();
                return;
            }
            int value7 = (value3 & 8);
            if (value7 == 0) {
                android.content.res.TypedArray typedArray3 = context.obtainStyledAttributes(attributeSet, array, 0, value2);
                function1.invoke((Object) typedArray3);
                typedArray3.recycle();
                return;
            }
            android.content.res.TypedArray typedArray4 = context.obtainStyledAttributes(attributeSet, array, 0, 0);
            function1.invoke((Object) typedArray4);
            typedArray4.recycle();
            return;
        }
        int value8 = (value3 & 4);
        if (value8 == 0) {
            int value9 = (value3 & 8);
            if (value9 == 0) {
                android.content.res.TypedArray typedArray5 = context.obtainStyledAttributes((android.util.AttributeSet) null, array, value, value2);
                function1.invoke((Object) typedArray5);
                typedArray5.recycle();
                return;
            }
            android.content.res.TypedArray typedArray6 = context.obtainStyledAttributes((android.util.AttributeSet) null, array, value, 0);
            function1.invoke((Object) typedArray6);
            typedArray6.recycle();
            return;
        }
        int value10 = (value3 & 8);
        if (value10 == 0) {
            android.content.res.TypedArray typedArray7 = context.obtainStyledAttributes((android.util.AttributeSet) null, array, 0, value2);
            function1.invoke((Object) typedArray7);
            typedArray7.recycle();
            return;
        }
        android.content.res.TypedArray typedArray8 = context.obtainStyledAttributes((android.util.AttributeSet) null, array, 0, 0);
        function1.invoke((Object) typedArray8);
        typedArray8.recycle();
    }
}
