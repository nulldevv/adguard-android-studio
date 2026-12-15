package lowered.androidx.constraintlayout.widget;

/** ConstraintAttribute.java (androidx.constraintlayout.widget.ConstraintAttribute) */
public final class ConstraintAttribute {
    public static final String TAG = "TransitionLayout";
    public boolean mBooleanValue;
    public int mColorValue;
    public float mFloatValue;
    public int mIntegerValue;
    public boolean mMethod;
    public String mName;
    public String mStringValue;
    /** Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType; */
    public Object mType;

    /** <init>(Landroidx/constraintlayout/widget/ConstraintAttribute;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mMethod = i0;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).mName;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mName = o0;
        arg1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).mType;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mType = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).setValue(arg2);
        return;
    }

    /** <init>(Ljava/lang/String;Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mMethod = i0;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mName = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mType = arg2;
        return;
    }

    /** <init>(Ljava/lang/String;Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType;Ljava/lang/Object;Z)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mName = arg1;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mType = arg2;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mMethod = arg4;
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).setValue(arg3);
        return;
    }

    /** clamp(I)I */
    public static int clamp(int arg1) throws Throwable {
        int i0 = 0;
        i0 = arg1 >> 31;
        i0 = ~i0;
        arg1 = arg1 & i0;
        arg1 = arg1 + -255;
        i0 = arg1 >> 31;
        arg1 = arg1 & i0;
        arg1 = arg1 + 255;
        return arg1;
    }

    /** extractAttributes(Ljava/util/HashMap;Landroid/view/View;)Ljava/util/HashMap; */
    public static Object extractAttributes(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i3 = 0, i5 = 0, i6 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = ((api.java.lang.Object) arg2).$getClass();
                    o2 = ((api.java.util.HashMap) arg1).keySet();
                    o2 = ((api.java.util.Set) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 13; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    o4 = ((api.java.util.HashMap) arg1).get(o3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                case 3:
                    try {
                        o5 = "BackgroundColor";
                        i5 = ((api.java.lang.String) o3).$equals(o5);
                        if (i5 == 0) { block = 8; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    try {
                        o5 = ((api.android.view.View) arg2).getBackground();
                        o5 = bridge.Runtime.cast(o5, api.android.graphics.drawable.ColorDrawable.class);
                        i5 = ((api.android.graphics.drawable.ColorDrawable) o5).getColor();
                        o5 = api.java.lang.Integer.valueOf(i5);
                        o6 = api.androidx.constraintlayout.widget.ConstraintAttribute.$allocate();
                        ((api.androidx.constraintlayout.widget.ConstraintAttribute) o6).$init(o4, o5);
                        ((api.java.util.HashMap) o0).put(o3, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 5:
                    try {
                        o3 = caughtError;
                        block = 10; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 6:
                    try {
                        o3 = caughtError;
                        block = 11; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 7:
                    try {
                        o3 = caughtError;
                        block = 12; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 8:
                    try {
                        o5 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o5).$init();
                        o6 = "getMap";
                        ((api.java.lang.StringBuilder) o5).append(o6);
                        ((api.java.lang.StringBuilder) o5).append(o3);
                        o5 = ((api.java.lang.StringBuilder) o5).$toString();
                        i6 = 0;
                        o6 = null;
                        o5 = ((api.java.lang.Class) o1).getMethod(o5, o6);
                        o5 = ((api.java.lang.reflect.Method) o5).invoke(arg2, o6);
                        o6 = api.androidx.constraintlayout.widget.ConstraintAttribute.$allocate();
                        ((api.androidx.constraintlayout.widget.ConstraintAttribute) o6).$init(o4, o5);
                        ((api.java.util.HashMap) o0).put(o3, o6);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 9:
                    block = 1; continue;
                case 10:
                    ((api.java.lang.Throwable) o3).printStackTrace();
                    block = 1; continue;
                case 11:
                    ((api.java.lang.Throwable) o3).printStackTrace();
                    block = 1; continue;
                case 12:
                    ((api.java.lang.Throwable) o3).printStackTrace();
                    block = 1; continue;
                case 13:
                    return o0;
            }
        }
    }

    /** parse(Landroid/content/Context;Lorg/xmlpull/v1/XmlPullParser;Ljava/util/HashMap;)V */
    public static void parse(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, o10 = null, o11 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.android.util.Xml.asAttributeSet(arg2);
                    o0 = api.androidx.constraintlayout.widget.R$styleable.CustomAttribute;
                    arg2 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0);
                    i0 = ((api.android.content.res.TypedArray) arg2).getIndexCount();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    o3 = o1;
                    o4 = o3;
                    i5 = i2;
                    i6 = i5;
                case 1:
                    if (i5 >= i0) { block = 30; continue; }
                case 2:
                    i7 = ((api.android.content.res.TypedArray) arg2).getIndex(i5);
                    i8 = api.androidx.constraintlayout.widget.R$styleable.CustomAttribute_attributeName;
                    i9 = 1;
                    if (i7 != i8) { block = 6; continue; }
                case 3:
                    o1 = ((api.android.content.res.TypedArray) arg2).getString(i7);
                    if (o1 == null) { block = 29; continue; }
                case 4:
                    i7 = ((api.java.lang.String) o1).length();
                    if (i7 <= 0) { block = 29; continue; }
                case 5:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    i8 = ((api.java.lang.String) o1).charAt(i2);
                    i8 = api.java.lang.Character.toUpperCase(i8);
                    ((api.java.lang.StringBuilder) o7).append$3(i8);
                    o1 = ((api.java.lang.String) o1).substring(i9);
                    ((api.java.lang.StringBuilder) o7).append(o1);
                    o1 = ((api.java.lang.StringBuilder) o7).$toString();
                    block = 29; continue;
                case 6:
                    i8 = api.androidx.constraintlayout.widget.R$styleable.CustomAttribute_methodName;
                    if (i7 != i8) { block = 8; continue; }
                case 7:
                    o1 = ((api.android.content.res.TypedArray) arg2).getString(i7);
                    i6 = i9;
                    block = 29; continue;
                case 8:
                    i8 = api.androidx.constraintlayout.widget.R$styleable.CustomAttribute_customBoolean;
                    if (i7 != i8) { block = 10; continue; }
                case 9:
                    i3 = ((api.android.content.res.TypedArray) arg2).getBoolean(i7, i2);
                    o3 = api.java.lang.Boolean.valueOf(i3);
                    o4 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.BOOLEAN_TYPE;
                    block = 29; continue;
                case 10:
                    i8 = api.androidx.constraintlayout.widget.R$styleable.CustomAttribute_customColorValue;
                    if (i7 != i8) { block = 13; continue; }
                case 11:
                    o3 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.COLOR_TYPE;
                    i4 = ((api.android.content.res.TypedArray) arg2).getColor(i7, i2);
                    o4 = api.java.lang.Integer.valueOf(i4);
                case 12:
                    o11 = o4;
                    o4 = o3;
                    o3 = o11;
                    block = 29; continue;
                case 13:
                    i8 = api.androidx.constraintlayout.widget.R$styleable.CustomAttribute_customColorDrawableValue;
                    if (i7 != i8) { block = 15; continue; }
                case 14:
                    o3 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.COLOR_DRAWABLE_TYPE;
                    i4 = ((api.android.content.res.TypedArray) arg2).getColor(i7, i2);
                    o4 = api.java.lang.Integer.valueOf(i4);
                    block = 12; continue;
                case 15:
                    i8 = api.androidx.constraintlayout.widget.R$styleable.CustomAttribute_customPixelDimension;
                    i10 = 0;
                    o10 = null;
                    if (i7 != i8) { block = 17; continue; }
                case 16:
                    o3 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.DIMENSION_TYPE;
                    i4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(i7, Float.intBitsToFloat(i10)));
                    o7 = ((api.android.content.Context) arg1).getResources();
                    o7 = ((api.android.content.res.Resources) o7).getDisplayMetrics();
                    i4 = Float.floatToRawIntBits(api.android.util.TypedValue.applyDimension(i9, Float.intBitsToFloat(i4), o7));
                    o4 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i4));
                    block = 12; continue;
                case 17:
                    i8 = api.androidx.constraintlayout.widget.R$styleable.CustomAttribute_customDimension;
                    if (i7 != i8) { block = 19; continue; }
                case 18:
                    o3 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.DIMENSION_TYPE;
                    i4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getDimension(i7, Float.intBitsToFloat(i10)));
                    o4 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i4));
                    block = 12; continue;
                case 19:
                    i8 = api.androidx.constraintlayout.widget.R$styleable.CustomAttribute_customFloatValue;
                    if (i7 != i8) { block = 21; continue; }
                case 20:
                    o3 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.FLOAT_TYPE;
                    i4 = 0x7fc00000;
                    i4 = Float.floatToRawIntBits(((api.android.content.res.TypedArray) arg2).getFloat(i7, Float.intBitsToFloat(i4)));
                    o4 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i4));
                    block = 12; continue;
                case 21:
                    i8 = api.androidx.constraintlayout.widget.R$styleable.CustomAttribute_customIntegerValue;
                    i9 = -1;
                    if (i7 != i8) { block = 23; continue; }
                case 22:
                    o3 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.INT_TYPE;
                    i4 = ((api.android.content.res.TypedArray) arg2).getInteger(i7, i9);
                    o4 = api.java.lang.Integer.valueOf(i4);
                    block = 12; continue;
                case 23:
                    i8 = api.androidx.constraintlayout.widget.R$styleable.CustomAttribute_customStringValue;
                    if (i7 != i8) { block = 25; continue; }
                case 24:
                    o3 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.STRING_TYPE;
                    o4 = ((api.android.content.res.TypedArray) arg2).getString(i7);
                    block = 12; continue;
                case 25:
                    i8 = api.androidx.constraintlayout.widget.R$styleable.CustomAttribute_customReference;
                    if (i7 != i8) { block = 29; continue; }
                case 26:
                    o3 = api.androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.REFERENCE_TYPE;
                    i4 = ((api.android.content.res.TypedArray) arg2).getResourceId(i7, i9);
                    if (i4 != i9) { block = 28; continue; }
                case 27:
                    i4 = ((api.android.content.res.TypedArray) arg2).getInt(i7, i9);
                case 28:
                    o4 = api.java.lang.Integer.valueOf(i4);
                    block = 12; continue;
                case 29:
                    i5 = i5 + 1;
                    block = 1; continue;
                case 30:
                    if (o1 == null) { block = 33; continue; }
                case 31:
                    if (o3 == null) { block = 33; continue; }
                case 32:
                    arg1 = api.androidx.constraintlayout.widget.ConstraintAttribute.$allocate();
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).$init(o1, o4, o3, i6);
                    ((api.java.util.HashMap) arg3).put(o1, arg1);
                case 33:
                    ((api.android.content.res.TypedArray) arg2).recycle();
                    return;
            }
        }
    }

    /** setAttributes(Landroid/view/View;Ljava/util/HashMap;)V */
    public static void setAttributes(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\" not found on ";
                    o1 = " Custom Attribute \"";
                    o2 = "TransitionLayout";
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    o4 = ((api.java.util.HashMap) arg2).keySet();
                    o4 = ((api.java.util.Set) o4).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) o4).hasNext();
                    if (i5 == 0) { block = 22; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) o4).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o6 = ((api.java.util.HashMap) arg2).get(o5);
                    o6 = bridge.Runtime.cast(o6, api.androidx.constraintlayout.widget.ConstraintAttribute.class);
                    i7 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o6).mMethod;
                    if (i7 != 0) { block = 4; continue; }
                case 3:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "set";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o7 = ((api.java.lang.StringBuilder) o7).$toString();
                    block = 5; continue;
                case 4:
                    o7 = o5;
                case 5:
                    try {
                        o8 = api.androidx.constraintlayout.widget.ConstraintAttribute$1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;
                        o9 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o6).mType;
                        i9 = ((api.java.lang.Enum) o9).ordinal();
                        i8 = ((int[]) o8)[i9];
                        switch (i8) {
                            case 1: block = 17; continue;
                            case 2: block = 16; continue;
                            case 3: block = 15; continue;
                            case 4: block = 14; continue;
                            case 5: block = 13; continue;
                            case 6: block = 12; continue;
                            case 7: block = 11; continue;
                            case 8: block = 7; continue;
                        }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o8 = api.java.lang.Float.TYPE;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) o6).mFloatValue);
                        o6 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i6));
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        o6 = caughtError;
                        block = 19; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        o6 = caughtError;
                        block = 20; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o6 = caughtError;
                        block = 21; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        o8 = api.java.lang.Float.TYPE;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        i6 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) o6).mFloatValue);
                        o6 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i6));
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o8 = api.java.lang.Integer.TYPE;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        i6 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o6).mIntegerValue;
                        o6 = api.java.lang.Integer.valueOf(i6);
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        o8 = api.android.graphics.drawable.Drawable.class;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        o9 = api.android.graphics.drawable.ColorDrawable.$allocate();
                        ((api.android.graphics.drawable.ColorDrawable) o9).$init();
                        i6 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o6).mColorValue;
                        ((api.android.graphics.drawable.ColorDrawable) o9).setColor(i6);
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o9};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        o8 = api.java.lang.Integer.TYPE;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        i6 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o6).mColorValue;
                        o6 = api.java.lang.Integer.valueOf(i6);
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        o8 = api.java.lang.CharSequence.class;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        o6 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o6).mStringValue;
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        o8 = api.java.lang.Boolean.TYPE;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        i6 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o6).mBooleanValue;
                        o6 = api.java.lang.Boolean.valueOf(i6);
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                        block = 1; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        o8 = api.java.lang.Integer.TYPE;
                        o8 = new api.java.lang.Class[] {(api.java.lang.Class) o8};
                        o8 = ((api.java.lang.Class) o3).getMethod(o7, o8);
                        i6 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o6).mIntegerValue;
                        o6 = api.java.lang.Integer.valueOf(i6);
                        o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                        ((api.java.lang.reflect.Method) o8).invoke(arg1, o6);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 10; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 9; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    block = 1; continue;
                case 19:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o1);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o5 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o5);
                    ((api.java.lang.Throwable) o6).printStackTrace();
                    block = 1; continue;
                case 20:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o1);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o5 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o5);
                    ((api.java.lang.Throwable) o6).printStackTrace();
                    block = 1; continue;
                case 21:
                    o6 = ((api.java.lang.Throwable) o6).getMessage();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o6);
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    ((api.java.lang.StringBuilder) o6).append(o1);
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    ((api.java.lang.StringBuilder) o6).append(o0);
                    o5 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o6).append(o5);
                    o5 = ((api.java.lang.StringBuilder) o6).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o5);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    o6 = " must have a method ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o7);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o5);
                    block = 1; continue;
                case 22:
                    return;
            }
        }
    }

    /** applyCustom(Landroid/view/View;)V */
    public static void applyCustom(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "\" not found on ";
                    o1 = " Custom Attribute \"";
                    o2 = "TransitionLayout";
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    o4 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mName;
                    i5 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mMethod;
                    if (i5 != 0) { block = 2; continue; }
                case 1:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "set";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    block = 3; continue;
                case 2:
                    o5 = o4;
                case 3:
                    try {
                        o6 = api.androidx.constraintlayout.widget.ConstraintAttribute$1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;
                        o7 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mType;
                        i7 = ((api.java.lang.Enum) o7).ordinal();
                        i6 = ((int[]) o6)[i7];
                        switch (i6) {
                            case 1: block = 14; continue;
                            case 2: block = 13; continue;
                            case 3: block = 12; continue;
                            case 4: block = 11; continue;
                            case 5: block = 10; continue;
                            case 6: block = 14; continue;
                            case 7: block = 9; continue;
                            case 8: block = 5; continue;
                        }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 4:
                    try {
                        block = 19; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    try {
                        o6 = api.java.lang.Float.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o6 = ((api.java.lang.Class) o3).getMethod(o5, o6);
                        i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mFloatValue);
                        o7 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i7));
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o6).invoke(arg1, o7);
                        block = 19; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    try {
                        arg1 = caughtError;
                        block = 16; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 7:
                    try {
                        arg1 = caughtError;
                        block = 17; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 8:
                    try {
                        arg1 = caughtError;
                        block = 18; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 9:
                    try {
                        o6 = api.java.lang.Float.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o6 = ((api.java.lang.Class) o3).getMethod(o5, o6);
                        i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mFloatValue);
                        o7 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i7));
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o6).invoke(arg1, o7);
                        block = 19; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 10:
                    try {
                        o6 = api.android.graphics.drawable.Drawable.class;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o6 = ((api.java.lang.Class) o3).getMethod(o5, o6);
                        o7 = api.android.graphics.drawable.ColorDrawable.$allocate();
                        ((api.android.graphics.drawable.ColorDrawable) o7).$init();
                        i8 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mColorValue;
                        ((api.android.graphics.drawable.ColorDrawable) o7).setColor(i8);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o6).invoke(arg1, o7);
                        block = 19; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 11:
                    try {
                        o6 = api.java.lang.Integer.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o6 = ((api.java.lang.Class) o3).getMethod(o5, o6);
                        i7 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mColorValue;
                        o7 = api.java.lang.Integer.valueOf(i7);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o6).invoke(arg1, o7);
                        block = 19; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 12:
                    try {
                        o6 = api.java.lang.CharSequence.class;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o6 = ((api.java.lang.Class) o3).getMethod(o5, o6);
                        o7 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mStringValue;
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o6).invoke(arg1, o7);
                        block = 19; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 13:
                    try {
                        o6 = api.java.lang.Boolean.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o6 = ((api.java.lang.Class) o3).getMethod(o5, o6);
                        i7 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mBooleanValue;
                        o7 = api.java.lang.Boolean.valueOf(i7);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o6).invoke(arg1, o7);
                        block = 19; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 14:
                    try {
                        o6 = api.java.lang.Integer.TYPE;
                        o6 = new api.java.lang.Class[] {(api.java.lang.Class) o6};
                        o6 = ((api.java.lang.Class) o3).getMethod(o5, o6);
                        i7 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mIntegerValue;
                        o7 = api.java.lang.Integer.valueOf(i7);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o6).invoke(arg1, o7);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 8; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 15:
                    block = 19; continue;
                case 16:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o0);
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    block = 19; continue;
                case 17:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    ((api.java.lang.StringBuilder) o5).append(o1);
                    ((api.java.lang.StringBuilder) o5).append(o4);
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) o5).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o5).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, o0);
                    ((api.java.lang.Throwable) arg1).printStackTrace();
                    block = 19; continue;
                case 18:
                    arg1 = ((api.java.lang.Throwable) arg1).getMessage();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, arg1);
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    ((api.java.lang.StringBuilder) arg1).append(o1);
                    ((api.java.lang.StringBuilder) arg1).append(o4);
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, arg1);
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    o0 = ((api.java.lang.Class) o3).getName();
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    o0 = " must have a method ";
                    ((api.java.lang.StringBuilder) arg1).append(o0);
                    ((api.java.lang.StringBuilder) arg1).append(o5);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o2, arg1);
                case 19:
                    return;
            }
        }
    }

    /** diff(Landroidx/constraintlayout/widget/ConstraintAttribute;)Z */
    public static int diff(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 22; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mType;
                    o2 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).mType;
                    if (o1 == o2) { block = 3; continue; }
                case 2:
                    block = 22; continue;
                case 3:
                    o2 = api.androidx.constraintlayout.widget.ConstraintAttribute$1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i2 = 1;
                    switch (i1) {
                        case 1: block = 20; continue;
                        case 2: block = 17; continue;
                        case 3: block = 14; continue;
                        case 4: block = 11; continue;
                        case 5: block = 11; continue;
                        case 6: block = 20; continue;
                        case 7: block = 8; continue;
                        case 8: block = 5; continue;
                    }
                case 4:
                    return i0;
                case 5:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mFloatValue);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).mFloatValue);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    i0 = i2;
                case 7:
                    return i0;
                case 8:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mFloatValue);
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).mFloatValue);
                    iA1 = bridge.Runtime.cmpl(Float.intBitsToFloat(i1), Float.intBitsToFloat(iA1));
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    i0 = i2;
                case 10:
                    return i0;
                case 11:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mColorValue;
                    iA1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).mColorValue;
                    if (i1 != iA1) { block = 13; continue; }
                case 12:
                    i0 = i2;
                case 13:
                    return i0;
                case 14:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mIntegerValue;
                    iA1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).mIntegerValue;
                    if (i1 != iA1) { block = 16; continue; }
                case 15:
                    i0 = i2;
                case 16:
                    return i0;
                case 17:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mBooleanValue;
                    iA1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).mBooleanValue;
                    if (i1 != iA1) { block = 19; continue; }
                case 18:
                    i0 = i2;
                case 19:
                    return i0;
                case 20:
                    i1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mIntegerValue;
                    iA1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) arg1).mIntegerValue;
                    if (i1 != iA1) { block = 22; continue; }
                case 21:
                    i0 = i2;
                case 22:
                    return i0;
            }
        }
    }

    /** getType()Landroidx/constraintlayout/widget/ConstraintAttribute$AttributeType; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mType;
        return o0;
    }

    /** getValueToInterpolate()F */
    public static float getValueToInterpolate(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.ConstraintAttribute$1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    i0 = 0x7fc00000;
                    return Float.intBitsToFloat(i0);
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mFloatValue);
                    return Float.intBitsToFloat(i0);
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mFloatValue);
                    return Float.intBitsToFloat(i0);
                case 4:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mIntegerValue;
                    i0 = Float.floatToRawIntBits((float) i0);
                    return Float.intBitsToFloat(i0);
                case 5:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "Color does not have a single color to interpolate";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
                case 6:
                    o0 = api.java.lang.RuntimeException.$allocate();
                    o1 = "Cannot interpolate String";
                    ((api.java.lang.RuntimeException) o0).$init(o1);
                    throw (Throwable) o0;
                case 7:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mBooleanValue;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i0 = 0x3f800000;
                    block = 10; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    return Float.intBitsToFloat(i0);
            }
        }
    }

    /** getValuesToInterpolate([F)V */
    public static void getValuesToInterpolate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.ConstraintAttribute$1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case 2: block = 7; continue;
                        case 3: block = 6; continue;
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 4; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    block = 11; continue;
                case 2:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mFloatValue);
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    block = 11; continue;
                case 3:
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mFloatValue);
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    block = 11; continue;
                case 4:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mIntegerValue;
                    i0 = Float.floatToRawIntBits((float) i0);
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    block = 11; continue;
                case 5:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mColorValue;
                    i2 = i0 >> 24;
                    i2 = i2 & 255;
                    i3 = i0 >> 16;
                    i3 = i3 & 255;
                    i4 = i0 >> 8;
                    i4 = i4 & 255;
                    i0 = i0 & 255;
                    i3 = Float.floatToRawIntBits((float) i3);
                    i5 = 0x437f0000;
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) / Float.intBitsToFloat(i5));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i3));
                    l8 = 4612136378390124954L;
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l8)));
                    i3 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    i4 = Float.floatToRawIntBits((float) i4);
                    i4 = Float.floatToRawIntBits(Float.intBitsToFloat(i4) / Float.intBitsToFloat(i5));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l8)));
                    i4 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    i0 = Float.floatToRawIntBits((float) i0);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i5));
                    l6 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i0));
                    l6 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l6), Double.longBitsToDouble(l8)));
                    i0 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l6));
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i3);
                    i1 = 1;
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i4);
                    i1 = 2;
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    i0 = Float.floatToRawIntBits((float) i2);
                    i0 = Float.floatToRawIntBits(Float.intBitsToFloat(i0) / Float.intBitsToFloat(i5));
                    i1 = 3;
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                    block = 11; continue;
                case 6:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Color does not have a single color to interpolate";
                    ((api.java.lang.RuntimeException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 7:
                    i0 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mBooleanValue;
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    i0 = 0x3f800000;
                    block = 10; continue;
                case 9:
                    i0 = 0;
                    o0 = null;
                case 10:
                    ((float[]) arg1)[i1] = Float.intBitsToFloat(i0);
                case 11:
                    return;
            }
        }
    }

    /** isContinuous()Z */
    public static int isContinuous(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.ConstraintAttribute$1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    i2 = 2;
                    if (i0 == i2) { block = 4; continue; }
                case 2:
                    i2 = 3;
                    if (i0 == i2) { block = 4; continue; }
                case 3:
                    return i1;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** numberOfInterpolatedValues()I */
    public static int numberOfInterpolatedValues(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.ConstraintAttribute$1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 4;
                    if (i0 == i1) { block = 3; continue; }
                case 1:
                    i2 = 5;
                    if (i0 == i2) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    return i0;
                case 3:
                    return i1;
            }
        }
    }

    /** setColorValue(I)V */
    public static void setColorValue(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mColorValue = arg1;
        return;
    }

    /** setFloatValue(F)V */
    public static void setFloatValue(Object self, float arg1) throws Throwable {
        int bits1 = Float.floatToRawIntBits(arg1);
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mFloatValue = Float.intBitsToFloat(bits1);
        return;
    }

    /** setIntValue(I)V */
    public static void setIntValue(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mIntegerValue = arg1;
        return;
    }

    /** setInterpolatedValue(Landroid/view/View;[F)V */
    public static void setInterpolatedValue(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o13 = null;
        int i7 = 0, i8 = 0, i9 = 0, i10 = 0, i13 = 0, i14 = 0;
        long l7 = 0L, l8 = 0L, l9 = 0L, l11 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o2 = arg1;
                    o3 = "\"";
                    o4 = " on View \"";
                    o5 = "TransitionLayout";
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "set";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o7 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o1).mName;
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                case 1:
                    try {
                        o7 = api.androidx.constraintlayout.widget.ConstraintAttribute$1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;
                        o8 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o1).mType;
                        i8 = ((api.java.lang.Enum) o8).ordinal();
                        i7 = ((int[]) o7)[i8];
                        i10 = 1;
                        l11 = 4601859982876761367L;
                        i13 = 0;
                        o13 = null;
                        i14 = 0x437f0000;
                        switch (i7) {
                            case 2: block = 12; continue;
                            case 3: block = 11; continue;
                            case 4: block = 10; continue;
                            case 5: block = 9; continue;
                            case 6: block = 8; continue;
                            case 7: block = 7; continue;
                            case 8: block = 3; continue;
                        }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        block = 20; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o7 = api.java.lang.Float.TYPE;
                        o7 = new api.java.lang.Class[] {(api.java.lang.Class) o7};
                        o0 = ((api.java.lang.Class) o0).getMethod(o6, o7);
                        i7 = Float.floatToRawIntBits(((float[]) arg2)[i13]);
                        o7 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i7));
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o0).invoke(o2, o7);
                        block = 20; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o0 = caughtError;
                        block = 17; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        o0 = caughtError;
                        block = 18; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        o0 = caughtError;
                        block = 19; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    try {
                        o7 = api.java.lang.Float.TYPE;
                        o7 = new api.java.lang.Class[] {(api.java.lang.Class) o7};
                        o0 = ((api.java.lang.Class) o0).getMethod(o6, o7);
                        i7 = Float.floatToRawIntBits(((float[]) arg2)[i13]);
                        o7 = api.java.lang.Float.valueOf(Float.intBitsToFloat(i7));
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o0).invoke(o2, o7);
                        block = 20; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 8:
                    try {
                        o7 = api.java.lang.Integer.TYPE;
                        o7 = new api.java.lang.Class[] {(api.java.lang.Class) o7};
                        o0 = ((api.java.lang.Class) o0).getMethod(o6, o7);
                        i7 = Float.floatToRawIntBits(((float[]) arg2)[i13]);
                        i7 = (int) Float.intBitsToFloat(i7);
                        o7 = api.java.lang.Integer.valueOf(i7);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o0).invoke(o2, o7);
                        block = 20; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 9:
                    try {
                        o7 = api.android.graphics.drawable.Drawable.class;
                        o7 = new api.java.lang.Class[] {(api.java.lang.Class) o7};
                        o0 = ((api.java.lang.Class) o0).getMethod(o6, o7);
                        i7 = Float.floatToRawIntBits(((float[]) arg2)[i13]);
                        l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                        l7 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l8), Double.longBitsToDouble(l11)));
                        i7 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l7));
                        i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i14));
                        i7 = (int) Float.intBitsToFloat(i7);
                        i7 = api.androidx.constraintlayout.widget.ConstraintAttribute.clamp(i7);
                        i8 = Float.floatToRawIntBits(((float[]) arg2)[i10]);
                        l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                        l8 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l8), Double.longBitsToDouble(l11)));
                        i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                        i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i14));
                        i8 = (int) Float.intBitsToFloat(i8);
                        i8 = api.androidx.constraintlayout.widget.ConstraintAttribute.clamp(i8);
                        i9 = 2;
                        i9 = Float.floatToRawIntBits(((float[]) arg2)[i9]);
                        l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                        l9 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l9), Double.longBitsToDouble(l11)));
                        i9 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                        i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i14));
                        i9 = (int) Float.intBitsToFloat(i9);
                        i9 = api.androidx.constraintlayout.widget.ConstraintAttribute.clamp(i9);
                        i10 = 3;
                        i10 = Float.floatToRawIntBits(((float[]) arg2)[i10]);
                        i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i14));
                        i10 = (int) Float.intBitsToFloat(i10);
                        i10 = api.androidx.constraintlayout.widget.ConstraintAttribute.clamp(i10);
                        i10 = i10 << 24;
                        i7 = i7 << 16;
                        i7 = i7 | i10;
                        i8 = i8 << 8;
                        i7 = i7 | i8;
                        i7 = i7 | i9;
                        o8 = api.android.graphics.drawable.ColorDrawable.$allocate();
                        ((api.android.graphics.drawable.ColorDrawable) o8).$init();
                        ((api.android.graphics.drawable.ColorDrawable) o8).setColor(i7);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o8};
                        ((api.java.lang.reflect.Method) o0).invoke(o2, o7);
                        block = 20; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 10:
                    try {
                        o7 = api.java.lang.Integer.TYPE;
                        o7 = new api.java.lang.Class[] {(api.java.lang.Class) o7};
                        o0 = ((api.java.lang.Class) o0).getMethod(o6, o7);
                        i7 = Float.floatToRawIntBits(((float[]) arg2)[i13]);
                        l7 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i7));
                        l7 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l7), Double.longBitsToDouble(l11)));
                        i7 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l7));
                        i7 = Float.floatToRawIntBits(Float.intBitsToFloat(i7) * Float.intBitsToFloat(i14));
                        i7 = (int) Float.intBitsToFloat(i7);
                        i7 = api.androidx.constraintlayout.widget.ConstraintAttribute.clamp(i7);
                        i8 = Float.floatToRawIntBits(((float[]) arg2)[i10]);
                        l8 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i8));
                        l8 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l8), Double.longBitsToDouble(l11)));
                        i8 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l8));
                        i8 = Float.floatToRawIntBits(Float.intBitsToFloat(i8) * Float.intBitsToFloat(i14));
                        i8 = (int) Float.intBitsToFloat(i8);
                        i8 = api.androidx.constraintlayout.widget.ConstraintAttribute.clamp(i8);
                        i9 = 2;
                        i9 = Float.floatToRawIntBits(((float[]) arg2)[i9]);
                        l9 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i9));
                        l9 = Double.doubleToRawLongBits(api.java.lang.Math.pow(Double.longBitsToDouble(l9), Double.longBitsToDouble(l11)));
                        i9 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l9));
                        i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) * Float.intBitsToFloat(i14));
                        i9 = (int) Float.intBitsToFloat(i9);
                        i9 = api.androidx.constraintlayout.widget.ConstraintAttribute.clamp(i9);
                        i10 = 3;
                        i10 = Float.floatToRawIntBits(((float[]) arg2)[i10]);
                        i10 = Float.floatToRawIntBits(Float.intBitsToFloat(i10) * Float.intBitsToFloat(i14));
                        i10 = (int) Float.intBitsToFloat(i10);
                        i10 = api.androidx.constraintlayout.widget.ConstraintAttribute.clamp(i10);
                        i10 = i10 << 24;
                        i7 = i7 << 16;
                        i7 = i7 | i10;
                        i8 = i8 << 8;
                        i7 = i7 | i8;
                        i7 = i7 | i9;
                        o7 = api.java.lang.Integer.valueOf(i7);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o0).invoke(o2, o7);
                        block = 20; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 11:
                    try {
                        o0 = api.java.lang.RuntimeException.$allocate();
                        o7 = api.java.lang.StringBuilder.$allocate();
                        ((api.java.lang.StringBuilder) o7).$init();
                        o8 = "unable to interpolate strings ";
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        o8 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) o1).mName;
                        ((api.java.lang.StringBuilder) o7).append(o8);
                        o7 = ((api.java.lang.StringBuilder) o7).$toString();
                        ((api.java.lang.RuntimeException) o0).$init(o7);
                        throw (Throwable) o0;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 12:
                    try {
                        o7 = api.java.lang.Boolean.TYPE;
                        o7 = new api.java.lang.Class[] {(api.java.lang.Class) o7};
                        o0 = ((api.java.lang.Class) o0).getMethod(o6, o7);
                        i7 = Float.floatToRawIntBits(((float[]) arg2)[i13]);
                        i8 = 0x3f000000;
                        i7 = bridge.Runtime.cmpl(Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                        if (i7 <= 0) { block = 14; continue; }
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 13:
                    try {
                        block = 15; continue;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 14:
                    try {
                        i10 = i13;
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 15:
                    try {
                        o7 = api.java.lang.Boolean.valueOf(i10);
                        o7 = new api.java.lang.Object[] {(api.java.lang.Object) o7};
                        ((api.java.lang.reflect.Method) o0).invoke(o2, o7);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 6; continue;
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 5; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 16:
                    block = 20; continue;
                case 17:
                    ((api.java.lang.Throwable) o0).printStackTrace();
                    block = 20; continue;
                case 18:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "cannot access method ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    o2 = api.androidx.constraintlayout.motion.widget.Debug.getName(arg1);
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o5, o2);
                    ((api.java.lang.Throwable) o0).printStackTrace();
                    block = 20; continue;
                case 19:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "no method ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append(o4);
                    o2 = api.androidx.constraintlayout.motion.widget.Debug.getName(arg1);
                    ((api.java.lang.StringBuilder) o7).append(o2);
                    ((api.java.lang.StringBuilder) o7).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o7).$toString();
                    api.io.sentry.android.core.SentryLogcatAdapter.d(o5, o2);
                    ((api.java.lang.Throwable) o0).printStackTrace();
                case 20:
                    return;
            }
        }
    }

    /** setStringValue(Ljava/lang/String;)V */
    public static void setStringValue(Object self, Object arg1) throws Throwable {
        ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mStringValue = arg1;
        return;
    }

    /** setValue(Ljava/lang/Object;)V */
    public static void setValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.ConstraintAttribute$1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 1: block = 7; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 4; continue;
                        case 6: block = 7; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    block = 8; continue;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mFloatValue = Float.intBitsToFloat(iA1);
                    block = 8; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = Float.floatToRawIntBits(((api.java.lang.Float) arg1).floatValue());
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mFloatValue = Float.intBitsToFloat(iA1);
                    block = 8; continue;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mColorValue = iA1;
                    block = 8; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mStringValue = arg1;
                    block = 8; continue;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mBooleanValue = iA1;
                    block = 8; continue;
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mIntegerValue = iA1;
                case 8:
                    return;
            }
        }
    }

    /** setValue([F)V */
    public static void setValue$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.widget.ConstraintAttribute$1.$SwitchMap$androidx$constraintlayout$widget$ConstraintAttribute$AttributeType;
                    o1 = ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 0;
                    o1 = null;
                    switch (i0) {
                        case 1: block = 9; continue;
                        case 2: block = 6; continue;
                        case 3: block = 5; continue;
                        case 4: block = 4; continue;
                        case 5: block = 4; continue;
                        case 6: block = 9; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                    }
                case 1:
                    block = 10; continue;
                case 2:
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mFloatValue = Float.intBitsToFloat(iA1);
                    block = 10; continue;
                case 3:
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mFloatValue = Float.intBitsToFloat(iA1);
                    block = 10; continue;
                case 4:
                    i0 = api.android.graphics.Color.HSVToColor(arg1);
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mColorValue = i0;
                    i1 = 0xffffff;
                    i0 = i0 & i1;
                    i1 = 3;
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    i1 = 0x437f0000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(i1));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    iA1 = api.androidx.constraintlayout.widget.ConstraintAttribute.clamp(iA1);
                    iA1 = iA1 << 24;
                    iA1 = iA1 | i0;
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mColorValue = iA1;
                    block = 10; continue;
                case 5:
                    arg1 = api.java.lang.RuntimeException.$allocate();
                    o0 = "Color does not have a single color to interpolate";
                    ((api.java.lang.RuntimeException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 6:
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    l2 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(iA1));
                    l4 = 4602678819172646912L;
                    iA1 = bridge.Runtime.cmpl(Double.longBitsToDouble(l2), Double.longBitsToDouble(l4));
                    if (iA1 <= 0) { block = 8; continue; }
                case 7:
                    i1 = 1;
                case 8:
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mBooleanValue = i1;
                    block = 10; continue;
                case 9:
                    iA1 = Float.floatToRawIntBits(((float[]) arg1)[i1]);
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.androidx.constraintlayout.widget.ConstraintAttribute) self).mIntegerValue = iA1;
                case 10:
                    return;
            }
        }
    }
}
