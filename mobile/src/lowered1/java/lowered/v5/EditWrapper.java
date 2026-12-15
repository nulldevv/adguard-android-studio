package lowered.v5;

/** EditWrapper.kt (v5.d) */
public final class EditWrapper {
    /** Lv5/d$a; */
    public static Object J;
    public int minLength;
    public int minHeightStrategy;
    /** Lkotlin/jvm/functions/Function1; */
    public Object onEditTextConfigured;
    /** Lt7/a; */
    public Object getParentEnabled;
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText; */
    public Object editTextView;
    /** Ljava/lang/Boolean; */
    public Object editTextViewCustomEnabled;
    /** Landroid/text/TextWatcher; */
    public Object contentHeightTextWatcher;
    /** Landroid/graphics/drawable/Drawable; */
    public Object normalBackground;
    /** Landroid/graphics/drawable/Drawable; */
    public Object mistakeBackground;
    /** Landroid/content/res/TypedArray; */
    public Object attrs;
    /** Landroid/content/Context; */
    public Object context;
    /** Ljava/lang/CharSequence; */
    public Object hint;
    public String autofillHints;
    public int imeOptions;
    /** Ljava/lang/CharSequence; */
    public Object contentDescriptionValue;
    public int inputType;
    public boolean isSingleLine;
    /** Landroid/content/res/ColorStateList; */
    public Object editTextColor;
    public float editTextSize;
    public int editTextMarginStart;
    public int editTextMarginEnd;
    public int editTextVerticalGravity;
    public boolean editTextAllCaps;
    /** Landroid/content/res/ColorStateList; */
    public Object editTextHintColor;
    /** Landroid/graphics/drawable/Drawable; */
    public Object editTextDrawableStart;
    public int editTextCompoundDrawablePadding;
    public int editTextHorizontalPadding;
    public int maxLength;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.v5.EditWrapper$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.v5.EditWrapper$a) o0).$init(o1);
        api.v5.EditWrapper.J = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/CharSequence;IZLandroid/content/res/ColorStateList;FIIIZLandroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;IIIIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object attrs, Object context, Object hint, Object autofillHints, int imeOptions, Object contentDescriptionValue, int inputType, int isSingleLine, Object editTextColor, float editTextSize, int editTextMarginStart, int editTextMarginEnd, int editTextVerticalGravity, int editTextAllCaps, Object editTextHintColor, Object editTextDrawableStart, int editTextCompoundDrawablePadding, int editTextHorizontalPadding, int maxLength, int minLength, int minHeightStrategy, Object onEditTextConfigured, Object findTextViewById, Object getParentEnabled) throws Throwable {
        int bits10 = Float.floatToRawIntBits(editTextSize);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = attrs;
                    o2 = context;
                    o3 = onEditTextConfigured;
                    o4 = findTextViewById;
                    o5 = getParentEnabled;
                    o6 = "attrs";
                    api.kotlin.jvm.internal.Intrinsics.g(attrs, o6);
                    o6 = "context";
                    api.kotlin.jvm.internal.Intrinsics.g(context, o6);
                    o6 = "onEditTextConfigured";
                    api.kotlin.jvm.internal.Intrinsics.g(o3, o6);
                    o6 = "findTextViewById";
                    api.kotlin.jvm.internal.Intrinsics.g(o4, o6);
                    o6 = "getParentEnabled";
                    api.kotlin.jvm.internal.Intrinsics.g(o5, o6);
                    ((api.java.lang.Object) self).$init();
                    ((api.v5.EditWrapper) o0).attrs = o1;
                    ((api.v5.EditWrapper) o0).context = o2;
                    o6 = hint;
                    ((api.v5.EditWrapper) o0).hint = o6;
                    o6 = autofillHints;
                    ((api.v5.EditWrapper) o0).autofillHints = o6;
                    i6 = imeOptions;
                    ((api.v5.EditWrapper) o0).imeOptions = i6;
                    o6 = contentDescriptionValue;
                    ((api.v5.EditWrapper) o0).contentDescriptionValue = o6;
                    i6 = inputType;
                    ((api.v5.EditWrapper) o0).inputType = i6;
                    i6 = isSingleLine;
                    ((api.v5.EditWrapper) o0).isSingleLine = i6;
                    o6 = editTextColor;
                    ((api.v5.EditWrapper) o0).editTextColor = o6;
                    i6 = bits10;
                    ((api.v5.EditWrapper) o0).editTextSize = Float.intBitsToFloat(i6);
                    i6 = editTextMarginStart;
                    ((api.v5.EditWrapper) o0).editTextMarginStart = i6;
                    i6 = editTextMarginEnd;
                    ((api.v5.EditWrapper) o0).editTextMarginEnd = i6;
                    i6 = editTextVerticalGravity;
                    ((api.v5.EditWrapper) o0).editTextVerticalGravity = i6;
                    i6 = editTextAllCaps;
                    ((api.v5.EditWrapper) o0).editTextAllCaps = i6;
                    o6 = editTextHintColor;
                    ((api.v5.EditWrapper) o0).editTextHintColor = o6;
                    o6 = editTextDrawableStart;
                    ((api.v5.EditWrapper) o0).editTextDrawableStart = o6;
                    i6 = editTextCompoundDrawablePadding;
                    ((api.v5.EditWrapper) o0).editTextCompoundDrawablePadding = i6;
                    i6 = editTextHorizontalPadding;
                    ((api.v5.EditWrapper) o0).editTextHorizontalPadding = i6;
                    i6 = maxLength;
                    ((api.v5.EditWrapper) o0).maxLength = i6;
                    i6 = minLength;
                    ((api.v5.EditWrapper) o0).minLength = i6;
                    i6 = minHeightStrategy;
                    ((api.v5.EditWrapper) o0).minHeightStrategy = i6;
                    ((api.v5.EditWrapper) o0).onEditTextConfigured = o3;
                    ((api.v5.EditWrapper) o0).getParentEnabled = o5;
                    i3 = api.i3.j.M0;
                    o3 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.d(attrs, i3);
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    i3 = api.i3.e.c;
                    o3 = api.androidx.core.content.ContextCompat.getDrawable(context, i3);
                case 2:
                    ((api.v5.EditWrapper) o0).normalBackground = o3;
                    i3 = api.i3.j.L0;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.TypedArrayExtensions.d(attrs, i3);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    i1 = api.i3.e.d;
                    o1 = api.androidx.core.content.ContextCompat.getDrawable(context, i1);
                case 4:
                    ((api.v5.EditWrapper) o0).mistakeBackground = o1;
                    ((api.v5.EditWrapper) self).i(o4);
                    return;
            }
        }
    }

    /** a(Lkotlin/jvm/functions/Function2;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z */
    public static int a(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = api.v5.EditWrapper.v(arg1, arg2, arg3, arg4);
        return iA0;
    }

    /** v(Lkotlin/jvm/functions/Function2;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z */
    public static int v(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        arg2 = "$block";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, arg2);
        arg2 = api.java.lang.Integer.valueOf(arg3);
        arg1 = ((api.kotlin.jvm.functions.Function2) arg1).invoke(arg2, arg4);
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
        iA0 = ((api.java.lang.Boolean) arg1).booleanValue();
        return iA0;
    }

    /** b()Ljava/lang/Boolean; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = api.com.adguard.mobile.multikit.common.ui.extension.EditTextExtensions.a(o0);
                    o0 = api.java.lang.Boolean.valueOf(i0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** c()Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText; */
    public static Object getEditTextView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.v5.EditWrapper) self).editTextView;
        return o0;
    }

    /** d()Landroid/text/method/TransformationMethod; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.TextView) o0).getTransformationMethod();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** e()Ljava/lang/String; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.EditTextExtensions.b(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.lang.Object) o0).$toString();
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    return o0;
            }
        }
    }

    /** f()Ljava/lang/CharSequence; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.EditTextExtensions.b(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** g(ILkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object g(Object self, int maxLength, Object payloadIfTooLong) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "payloadIfTooLong";
                    api.kotlin.jvm.internal.Intrinsics.g(payloadIfTooLong, o0);
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.EditTextExtensions.b(o0);
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    o0 = ((api.java.lang.Object) o0).$toString();
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i2 = ((api.java.lang.String) o0).length();
                    if (i2 < maxLength) { block = 5; continue; }
                case 4:
                    oA1 = api.java.lang.Integer.valueOf(maxLength);
                    ((api.kotlin.jvm.functions.Function1) payloadIfTooLong).invoke(oA1);
                    block = 6; continue;
                case 5:
                    o1 = o0;
                case 6:
                    return o1;
            }
        }
    }

    /** getText()Landroid/text/Editable; */
    public static Object getText(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatEditText) o0).getText();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return o0;
            }
        }
    }

    /** h(Lkotlin/jvm/functions/Function1;)Ljava/lang/String; */
    public static Object h(Object self, Object payloadIfTooLong) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "payloadIfTooLong";
        api.kotlin.jvm.internal.Intrinsics.g(payloadIfTooLong, o0);
        i0 = ((api.v5.EditWrapper) self).maxLength;
        payloadIfTooLong = ((api.v5.EditWrapper) self).g(i0, payloadIfTooLong);
        return payloadIfTooLong;
    }

    /** i(Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object findViewById) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.i3.f.i;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    findViewById = ((api.kotlin.jvm.functions.Function1) findViewById).invoke(o0);
                    findViewById = bridge.Runtime.cast(findViewById, api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText.class);
                    i0 = 0;
                    o0 = null;
                    if (findViewById == null) { block = 12; continue; }
                case 1:
                    o1 = ((api.v5.EditWrapper) self).normalBackground;
                    ((api.android.view.View) findViewById).setBackground(o1);
                    o1 = ((api.v5.EditWrapper) self).hint;
                    ((api.android.widget.TextView) findViewById).setHint(o1);
                    i1 = ((api.v5.EditWrapper) self).isSingleLine;
                    ((api.android.widget.TextView) findViewById).setSingleLine(i1);
                    o1 = ((api.v5.EditWrapper) self).contentDescriptionValue;
                    ((api.android.view.View) findViewById).setContentDescription(o1);
                    i1 = ((api.v5.EditWrapper) self).imeOptions;
                    ((api.android.widget.TextView) findViewById).setImeOptions(i1);
                    o1 = ((api.android.view.View) findViewById).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
                    i2 = ((api.v5.EditWrapper) self).editTextCompoundDrawablePadding;
                    i3 = 0;
                    o3 = null;
                    i1 = api.y3.DimensionExtensions.c(o1, i2, i3);
                    ((api.android.widget.TextView) findViewById).setCompoundDrawablePadding(i1);
                    o1 = ((api.android.widget.TextView) findViewById).getTypeface();
                    i2 = ((api.v5.EditWrapper) self).inputType;
                    ((api.android.widget.TextView) findViewById).setInputType(i2);
                    ((api.android.widget.TextView) findViewById).setTypeface(o1);
                    o1 = ((api.v5.EditWrapper) self).editTextHintColor;
                    ((api.android.widget.TextView) findViewById).setHintTextColor(o1);
                    i1 = ((api.v5.EditWrapper) self).editTextVerticalGravity;
                    i2 = 0x800033;
                    i3 = 1;
                    if (i1 == 0) { block = 7; continue; }
                case 2:
                    if (i1 == i3) { block = 6; continue; }
                case 3:
                    i4 = 2;
                    if (i1 == i4) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i2 = 0x800053;
                    block = 7; continue;
                case 6:
                    i2 = 0x800013;
                case 7:
                    ((api.android.widget.TextView) findViewById).setGravity(i2);
                    i1 = ((api.v5.EditWrapper) self).minHeightStrategy;
                    if (i1 != i3) { block = 9; continue; }
                case 8:
                    ((api.v5.EditWrapper) self).z(findViewById);
                case 9:
                    o1 = ((api.v5.EditWrapper) self).autofillHints;
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    ((api.android.view.View) findViewById).setAutofillHints(o1);
                    o1 = api.k3.AndroidVersion.a;
                    i1 = ((api.k3.AndroidVersion) o1).getCurrentCode();
                    i2 = 26;
                    if (i1 != i2) { block = 11; continue; }
                case 10:
                    o1 = api.v5.EditWrapper$b.$allocate();
                    ((api.v5.EditWrapper$b) o1).$init(self);
                    api.W4.ListenerExtensions.b(findViewById, o1);
                case 11:
                    o1 = ((api.v5.EditWrapper) self).editTextDrawableStart;
                    ((api.android.widget.TextView) findViewById).setCompoundDrawablesWithIntrinsicBounds(o1, o0, o0, o0);
                    i3 = Float.floatToRawIntBits(((api.v5.EditWrapper) self).editTextSize);
                    o2 = ((api.v5.EditWrapper) self).editTextColor;
                    i4 = ((api.v5.EditWrapper) self).editTextAllCaps;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = findViewById;
                    api.W4.FontStyleExtensions.b(o0, i1, o2, Float.intBitsToFloat(i3), i4, i5, o6);
                    i1 = ((api.v5.EditWrapper) self).editTextMarginStart;
                    i3 = ((api.v5.EditWrapper) self).editTextMarginEnd;
                    i7 = ((api.v5.EditWrapper) self).editTextHorizontalPadding;
                    i9 = 170;
                    i10 = 0;
                    o10 = null;
                    i2 = 0;
                    o2 = null;
                    i4 = 0;
                    o4 = null;
                    i6 = 0;
                    o6 = null;
                    i8 = 0;
                    o8 = null;
                    i5 = i7;
                    api.W4.ApplyConfigExtensions.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    o0 = ((api.v5.EditWrapper) self).onEditTextConfigured;
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(findViewById);
                    block = 13; continue;
                case 12:
                    findViewById = o0;
                case 13:
                    ((api.v5.EditWrapper) self).editTextView = findViewById;
                    return;
            }
        }
    }

    /** j()V */
    public static void j(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = ((api.v5.EditWrapper) self).normalBackground;
                    ((api.android.view.View) o0).setBackground(o1);
                case 3:
                    return;
            }
        }
    }

    /** k(Landroid/text/TextWatcher;)V */
    public static void k(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) o0).addTextChangedListener(listener);
                case 2:
                    return;
            }
        }
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = ((api.v5.EditWrapper) self).mistakeBackground;
                    ((api.android.view.View) o0).setBackground(o1);
                case 3:
                    return;
            }
        }
    }

    /** m(Landroid/text/TextWatcher;)V */
    public static void m(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.Intrinsics.g(listener, o0);
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) o0).removeTextChangedListener(listener);
                case 2:
                    return;
            }
        }
    }

    /** n()V */
    public static void n(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.EditText) o0).selectAll();
                case 2:
                    return;
            }
        }
    }

    /** o(Ljava/lang/Boolean;)V */
    public static void o(Object self, Object enabled) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v5.EditWrapper) self).editTextViewCustomEnabled = enabled;
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (enabled == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) enabled).booleanValue();
                    block = 5; continue;
                case 4:
                    enabled = ((api.v5.EditWrapper) self).getParentEnabled;
                    enabled = ((api.t7.Functions$a) enabled).invoke();
                    enabled = bridge.Runtime.cast(enabled, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.view.View) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** p(Z)V */
    public static void p(Object self, int enabled) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.EditWrapper) self).editTextViewCustomEnabled;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) o0).setEnabled(enabled);
                case 4:
                    return;
            }
        }
    }

    /** q(I)V */
    public static void q(Object self, int hint) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setHint(hint);
                case 2:
                    return;
            }
        }
    }

    /** r(Ljava/lang/CharSequence;)V */
    public static void r(Object self, Object hint) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "hint";
                    api.kotlin.jvm.internal.Intrinsics.g(hint, o0);
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setHint(hint);
                case 3:
                    return;
            }
        }
    }

    /** s(I)V */
    public static void s(Object self, int type) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.TextView) o0).getTypeface();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.v5.EditWrapper) self).editTextView;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    ((api.android.widget.TextView) o1).setInputType(type);
                case 6:
                    oA1 = ((api.v5.EditWrapper) self).editTextView;
                    if (oA1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    ((api.android.widget.TextView) oA1).setTypeface(o0);
                case 9:
                    return;
            }
        }
    }

    /** t(Lkotlin/jvm/functions/Function2;)Landroid/widget/TextView$OnEditorActionListener; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "block";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.v5.c.$allocate();
                    ((api.v5.c) o0).$init(arg1);
                    arg1 = ((api.v5.EditWrapper) self).editTextView;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) arg1).setOnEditorActionListener(o0);
                case 2:
                    return o0;
            }
        }
    }

    /** u(Landroid/widget/TextView$OnEditorActionListener;)V */
    public static void u(Object self, Object listener) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setOnEditorActionListener(listener);
                case 2:
                    return;
            }
        }
    }

    /** w(Z)V */
    public static void w(Object self, int singleLine) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setSingleLine(singleLine);
                case 3:
                    return;
            }
        }
    }

    /** x(Ljava/lang/CharSequence;)V */
    public static void x(Object self, Object text) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.Intrinsics.g(text, o0);
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setText(text);
                case 2:
                    return;
            }
        }
    }

    /** y(Landroid/text/method/TransformationMethod;)V */
    public static void y(Object self, Object method) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.Intrinsics.g(method, o0);
                    o0 = ((api.v5.EditWrapper) self).editTextView;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setTransformationMethod(method);
                case 3:
                    return;
            }
        }
    }

    /** z(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V */
    public static void z(Object self, Object editText) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.widget.TextView) editText).getHint();
        o1 = api.v5.EditWrapper$e.$allocate();
        ((api.v5.EditWrapper$e) o1).$init(editText, o0);
        o0 = api.v5.EditWrapper$c.$allocate();
        ((api.v5.EditWrapper$c) o0).$init(o1, editText);
        api.W4.ListenerExtensions.b(editText, o0);
        o0 = api.v5.EditWrapper$d.$allocate();
        ((api.v5.EditWrapper$d) o0).$init(o1);
        ((api.v5.EditWrapper) self).contentHeightTextWatcher = o0;
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) editText).addTextChangedListener(o0);
        return;
    }
}
