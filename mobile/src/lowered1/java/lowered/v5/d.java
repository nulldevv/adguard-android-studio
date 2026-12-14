package lowered.v5;

/** v5.d */
public final class d {
    /** Lv5/d$a; */
    public static Object J;
    public int A;
    public int B;
    /** Lkotlin/jvm/functions/Function1; */
    public Object C;
    /** Lt7/a; */
    public Object D;
    /** Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText; */
    public Object E;
    /** Ljava/lang/Boolean; */
    public Object F;
    /** Landroid/text/TextWatcher; */
    public Object G;
    /** Landroid/graphics/drawable/Drawable; */
    public Object H;
    /** Landroid/graphics/drawable/Drawable; */
    public Object I;
    /** Landroid/content/res/TypedArray; */
    public Object e;
    /** Landroid/content/Context; */
    public Object i;
    /** Ljava/lang/CharSequence; */
    public Object j;
    public String k;
    public int l;
    /** Ljava/lang/CharSequence; */
    public Object m;
    public int n;
    public boolean o;
    /** Landroid/content/res/ColorStateList; */
    public Object p;
    public float q;
    public int r;
    public int s;
    public int t;
    public boolean u;
    /** Landroid/content/res/ColorStateList; */
    public Object v;
    /** Landroid/graphics/drawable/Drawable; */
    public Object w;
    public int x;
    public int y;
    public int z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.v5.d$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.v5.d$a) o0).$init(o1);
        api.v5.d.J = o0;
        return;
    }

    /** <init>(Landroid/content/res/TypedArray;Landroid/content/Context;Ljava/lang/CharSequence;Ljava/lang/String;ILjava/lang/CharSequence;IZLandroid/content/res/ColorStateList;FIIIZLandroid/content/res/ColorStateList;Landroid/graphics/drawable/Drawable;IIIIILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, int arg7, int arg8, Object arg9, float arg10, int arg11, int arg12, int arg13, int arg14, Object arg15, Object arg16, int arg17, int arg18, int arg19, int arg20, int arg21, Object arg22, Object arg23, Object arg24) throws Throwable {
        int bits10 = Float.floatToRawIntBits(arg10);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg22;
                    o4 = arg23;
                    o5 = arg24;
                    o6 = "attrs";
                    api.kotlin.jvm.internal.p.g(arg1, o6);
                    o6 = "context";
                    api.kotlin.jvm.internal.p.g(arg2, o6);
                    o6 = "onEditTextConfigured";
                    api.kotlin.jvm.internal.p.g(o3, o6);
                    o6 = "findTextViewById";
                    api.kotlin.jvm.internal.p.g(o4, o6);
                    o6 = "getParentEnabled";
                    api.kotlin.jvm.internal.p.g(o5, o6);
                    ((api.java.lang.Object) self).$init();
                    ((api.v5.d) o0).e = o1;
                    ((api.v5.d) o0).i = o2;
                    o6 = arg3;
                    ((api.v5.d) o0).j = o6;
                    o6 = arg4;
                    ((api.v5.d) o0).k = o6;
                    i6 = arg5;
                    ((api.v5.d) o0).l = i6;
                    o6 = arg6;
                    ((api.v5.d) o0).m = o6;
                    i6 = arg7;
                    ((api.v5.d) o0).n = i6;
                    i6 = arg8;
                    ((api.v5.d) o0).o = i6;
                    o6 = arg9;
                    ((api.v5.d) o0).p = o6;
                    i6 = bits10;
                    ((api.v5.d) o0).q = Float.intBitsToFloat(i6);
                    i6 = arg11;
                    ((api.v5.d) o0).r = i6;
                    i6 = arg12;
                    ((api.v5.d) o0).s = i6;
                    i6 = arg13;
                    ((api.v5.d) o0).t = i6;
                    i6 = arg14;
                    ((api.v5.d) o0).u = i6;
                    o6 = arg15;
                    ((api.v5.d) o0).v = o6;
                    o6 = arg16;
                    ((api.v5.d) o0).w = o6;
                    i6 = arg17;
                    ((api.v5.d) o0).x = i6;
                    i6 = arg18;
                    ((api.v5.d) o0).y = i6;
                    i6 = arg19;
                    ((api.v5.d) o0).z = i6;
                    i6 = arg20;
                    ((api.v5.d) o0).A = i6;
                    i6 = arg21;
                    ((api.v5.d) o0).B = i6;
                    ((api.v5.d) o0).C = o3;
                    ((api.v5.d) o0).D = o5;
                    i3 = api.i3.j.M0;
                    o3 = api.com.adguard.mobile.multikit.common.ui.extension.o.d(arg1, i3);
                    if (o3 != null) { block = 2; continue; }
                case 1:
                    i3 = api.i3.e.c;
                    o3 = api.androidx.core.content.ContextCompat.getDrawable(arg2, i3);
                case 2:
                    ((api.v5.d) o0).H = o3;
                    i3 = api.i3.j.L0;
                    o1 = api.com.adguard.mobile.multikit.common.ui.extension.o.d(arg1, i3);
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    i1 = api.i3.e.d;
                    o1 = api.androidx.core.content.ContextCompat.getDrawable(arg2, i1);
                case 4:
                    ((api.v5.d) o0).I = o1;
                    ((api.v5.d) self).i(o4);
                    return;
            }
        }
    }

    /** a(Lkotlin/jvm/functions/Function2;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z */
    public static int a(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        iA0 = api.v5.d.v(arg1, arg2, arg3, arg4);
        return iA0;
    }

    /** v(Lkotlin/jvm/functions/Function2;Landroid/widget/TextView;ILandroid/view/KeyEvent;)Z */
    public static int v(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA0 = 0;
        arg2 = "$block";
        api.kotlin.jvm.internal.p.g(arg1, arg2);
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
                    o0 = ((api.v5.d) self).E;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = api.com.adguard.mobile.multikit.common.ui.extension.h.a(o0);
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
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.v5.d) self).E;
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
                    o0 = ((api.v5.d) self).E;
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
                    o0 = ((api.v5.d) self).E;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.h.b(o0);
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
                    o0 = ((api.v5.d) self).E;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.h.b(o0);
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
    public static Object g(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "payloadIfTooLong";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = ((api.v5.d) self).E;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o0 = api.com.adguard.mobile.multikit.common.ui.extension.h.b(o0);
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    o0 = ((api.java.lang.Object) o0).$toString();
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i2 = ((api.java.lang.String) o0).length();
                    if (i2 < arg1) { block = 5; continue; }
                case 4:
                    oA1 = api.java.lang.Integer.valueOf(arg1);
                    ((api.kotlin.jvm.functions.Function1) arg2).invoke(oA1);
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
                    o0 = ((api.v5.d) self).E;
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
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "payloadIfTooLong";
        api.kotlin.jvm.internal.p.g(arg1, o0);
        i0 = ((api.v5.d) self).z;
        arg1 = ((api.v5.d) self).g(i0, arg1);
        return arg1;
    }

    /** i(Lkotlin/jvm/functions/Function1;)V */
    public static void i(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null, o8 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.i3.f.i;
                    o0 = api.java.lang.Integer.valueOf(i0);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg1).invoke(o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText.class);
                    i0 = 0;
                    o0 = null;
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    o1 = ((api.v5.d) self).H;
                    ((api.android.view.View) arg1).setBackground(o1);
                    o1 = ((api.v5.d) self).j;
                    ((api.android.widget.TextView) arg1).setHint(o1);
                    i1 = ((api.v5.d) self).o;
                    ((api.android.widget.TextView) arg1).setSingleLine(i1);
                    o1 = ((api.v5.d) self).m;
                    ((api.android.view.View) arg1).setContentDescription(o1);
                    i1 = ((api.v5.d) self).l;
                    ((api.android.widget.TextView) arg1).setImeOptions(i1);
                    o1 = ((api.android.view.View) arg1).getContext();
                    o2 = "getContext(...)";
                    api.kotlin.jvm.internal.p.f(o1, o2);
                    i2 = ((api.v5.d) self).x;
                    i3 = 0;
                    o3 = null;
                    i1 = api.y3.f.c(o1, i2, i3);
                    ((api.android.widget.TextView) arg1).setCompoundDrawablePadding(i1);
                    o1 = ((api.android.widget.TextView) arg1).getTypeface();
                    i2 = ((api.v5.d) self).n;
                    ((api.android.widget.TextView) arg1).setInputType(i2);
                    ((api.android.widget.TextView) arg1).setTypeface(o1);
                    o1 = ((api.v5.d) self).v;
                    ((api.android.widget.TextView) arg1).setHintTextColor(o1);
                    i1 = ((api.v5.d) self).t;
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
                    ((api.android.widget.TextView) arg1).setGravity(i2);
                    i1 = ((api.v5.d) self).B;
                    if (i1 != i3) { block = 9; continue; }
                case 8:
                    ((api.v5.d) self).z(arg1);
                case 9:
                    o1 = ((api.v5.d) self).k;
                    o1 = new api.java.lang.String[] {(api.java.lang.String) o1};
                    ((api.android.view.View) arg1).setAutofillHints(o1);
                    o1 = api.k3.a.a;
                    i1 = ((api.k3.a) o1).a();
                    i2 = 26;
                    if (i1 != i2) { block = 11; continue; }
                case 10:
                    o1 = api.v5.d$b.$allocate();
                    ((api.v5.d$b) o1).$init(self);
                    api.W4.f.b(arg1, o1);
                case 11:
                    o1 = ((api.v5.d) self).w;
                    ((api.android.widget.TextView) arg1).setCompoundDrawablesWithIntrinsicBounds(o1, o0, o0, o0);
                    i3 = Float.floatToRawIntBits(((api.v5.d) self).q);
                    o2 = ((api.v5.d) self).p;
                    i4 = ((api.v5.d) self).u;
                    i5 = 1;
                    i6 = 0;
                    o6 = null;
                    i1 = 0;
                    o1 = null;
                    o0 = arg1;
                    api.W4.d.b(o0, i1, o2, Float.intBitsToFloat(i3), i4, i5, o6);
                    i1 = ((api.v5.d) self).r;
                    i3 = ((api.v5.d) self).s;
                    i7 = ((api.v5.d) self).y;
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
                    api.W4.a.e(o0, i1, i2, i3, i4, i5, i6, i7, i8, i9, o10);
                    o0 = ((api.v5.d) self).C;
                    ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    block = 13; continue;
                case 12:
                    arg1 = o0;
                case 13:
                    ((api.v5.d) self).E = arg1;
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
                    o0 = ((api.v5.d) self).E;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = ((api.v5.d) self).H;
                    ((api.android.view.View) o0).setBackground(o1);
                case 3:
                    return;
            }
        }
    }

    /** k(Landroid/text/TextWatcher;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.v5.d) self).E;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) o0).addTextChangedListener(arg1);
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
                    o0 = ((api.v5.d) self).E;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    o1 = ((api.v5.d) self).I;
                    ((api.android.view.View) o0).setBackground(o1);
                case 3:
                    return;
            }
        }
    }

    /** m(Landroid/text/TextWatcher;)V */
    public static void m(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "listener";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.v5.d) self).E;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) o0).removeTextChangedListener(arg1);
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
                    o0 = ((api.v5.d) self).E;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.EditText) o0).selectAll();
                case 2:
                    return;
            }
        }
    }

    /** o(Ljava/lang/Boolean;)V */
    public static void o(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.v5.d) self).F = arg1;
                    o0 = ((api.v5.d) self).E;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 6; continue;
                case 2:
                    if (arg1 == null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    block = 5; continue;
                case 4:
                    arg1 = ((api.v5.d) self).D;
                    arg1 = ((api.t7.a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    block = 3; continue;
                case 5:
                    ((api.android.view.View) o0).setEnabled(iA1);
                case 6:
                    return;
            }
        }
    }

    /** p(Z)V */
    public static void p(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.d) self).F;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.v5.d) self).E;
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    ((api.android.view.View) o0).setEnabled(arg1);
                case 4:
                    return;
            }
        }
    }

    /** q(I)V */
    public static void q(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.d) self).E;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setHint(arg1);
                case 2:
                    return;
            }
        }
    }

    /** r(Ljava/lang/CharSequence;)V */
    public static void r(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "hint";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.v5.d) self).E;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setHint(arg1);
                case 3:
                    return;
            }
        }
    }

    /** s(I)V */
    public static void s(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.d) self).E;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.android.widget.TextView) o0).getTypeface();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    o1 = ((api.v5.d) self).E;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    ((api.android.widget.TextView) o1).setInputType(arg1);
                case 6:
                    oA1 = ((api.v5.d) self).E;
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
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.v5.c.$allocate();
                    ((api.v5.c) o0).$init(arg1);
                    arg1 = ((api.v5.d) self).E;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) arg1).setOnEditorActionListener(o0);
                case 2:
                    return o0;
            }
        }
    }

    /** u(Landroid/widget/TextView$OnEditorActionListener;)V */
    public static void u(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.d) self).E;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setOnEditorActionListener(arg1);
                case 2:
                    return;
            }
        }
    }

    /** w(Z)V */
    public static void w(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.v5.d) self).E;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setSingleLine(arg1);
                case 3:
                    return;
            }
        }
    }

    /** x(Ljava/lang/CharSequence;)V */
    public static void x(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "text";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.v5.d) self).E;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.TextView) o0).setText(arg1);
                case 2:
                    return;
            }
        }
    }

    /** y(Landroid/text/method/TransformationMethod;)V */
    public static void y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "method";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.v5.d) self).E;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    ((api.android.widget.TextView) o0).setTransformationMethod(arg1);
                case 3:
                    return;
            }
        }
    }

    /** z(Lcom/adguard/mobile/multikit/common/ui/view/ConstructEditText;)V */
    public static void z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.android.widget.TextView) arg1).getHint();
        o1 = api.v5.d$e.$allocate();
        ((api.v5.d$e) o1).$init(arg1, o0);
        o0 = api.v5.d$c.$allocate();
        ((api.v5.d$c) o0).$init(o1, arg1);
        api.W4.f.b(arg1, o0);
        o0 = api.v5.d$d.$allocate();
        ((api.v5.d$d) o0).$init(o1);
        ((api.v5.d) self).G = o0;
        ((api.com.adguard.mobile.multikit.common.ui.view.ConstructEditText) arg1).addTextChangedListener(o0);
        return;
    }
}
