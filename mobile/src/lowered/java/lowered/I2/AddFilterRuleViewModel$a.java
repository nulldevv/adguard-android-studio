package lowered.I2;

/** AddFilterRuleViewModel.kt (I2.f$a) */
public final class AddFilterRuleViewModel$a {
    /** LT2/k; */
    public Object ruleType;
    /** LC5/a; */
    public Object ruleTextHolder;
    /** LT2/j; */
    public Object selectedTemplate;
    /** Ljava/util/Set; */
    public Object allowedModifiers;
    /** Ljava/util/List; */
    public Object templates;
    /** Ljava/util/List; */
    public Object modifiers;
    /** LI2/f$b; */
    public Object errorType;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        i8 = 127;
        i9 = 0;
        o9 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        o0 = self;
        ((api.I2.AddFilterRuleViewModel$a) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8, o9);
        return;
    }

    /** <init>(LT2/k;LC5/a;LT2/j;Ljava/util/Set;Ljava/util/List;Ljava/util/List;LI2/f$b;)V */
    public static void initialize$2(Object self, Object ruleType, Object ruleTextHolder, Object selectedTemplate, Object allowedModifiers, Object templates, Object modifiers, Object errorType) throws Throwable {
        Object o0 = null;
        o0 = "ruleTextHolder";
        api.kotlin.jvm.internal.Intrinsics.g(ruleTextHolder, o0);
        o0 = "allowedModifiers";
        api.kotlin.jvm.internal.Intrinsics.g(allowedModifiers, o0);
        o0 = "templates";
        api.kotlin.jvm.internal.Intrinsics.g(templates, o0);
        o0 = "modifiers";
        api.kotlin.jvm.internal.Intrinsics.g(modifiers, o0);
        ((api.java.lang.Object) self).$init();
        ((api.I2.AddFilterRuleViewModel$a) self).ruleType = ruleType;
        ((api.I2.AddFilterRuleViewModel$a) self).ruleTextHolder = ruleTextHolder;
        ((api.I2.AddFilterRuleViewModel$a) self).selectedTemplate = selectedTemplate;
        ((api.I2.AddFilterRuleViewModel$a) self).allowedModifiers = allowedModifiers;
        ((api.I2.AddFilterRuleViewModel$a) self).templates = templates;
        ((api.I2.AddFilterRuleViewModel$a) self).modifiers = modifiers;
        ((api.I2.AddFilterRuleViewModel$a) self).errorType = errorType;
        return;
    }

    /** <init>(LT2/k;LC5/a;LT2/j;Ljava/util/Set;Ljava/util/List;Ljava/util/List;LI2/f$b;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, oA8 = null;
        int i0 = 0, iA1 = 0, iA9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA9 = arg8 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA9 == 0) { block = 2; continue; }
                case 1:
                    arg9 = o0;
                    block = 3; continue;
                case 2:
                    arg9 = arg1;
                case 3:
                    iA1 = arg8 & 2;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg2 = api.C5.Holder.$allocate();
                    arg1 = "";
                    ((api.C5.Holder) arg2).$init(arg1);
                case 5:
                    o1 = arg2;
                    iA1 = arg8 & 4;
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    o2 = o0;
                    block = 8; continue;
                case 7:
                    o2 = arg3;
                case 8:
                    iA1 = arg8 & 8;
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    arg4 = api.f7.V.d();
                case 10:
                    o3 = arg4;
                    iA1 = arg8 & 16;
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    arg5 = api.f7.q.m();
                case 12:
                    o4 = arg5;
                    iA1 = arg8 & 32;
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg6 = api.f7.q.m();
                case 14:
                    o5 = arg6;
                    iA1 = arg8 & 64;
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    oA8 = o0;
                    block = 17; continue;
                case 16:
                    oA8 = arg7;
                case 17:
                    arg1 = self;
                    arg2 = arg9;
                    arg3 = o1;
                    arg4 = o2;
                    arg5 = o3;
                    arg6 = o4;
                    arg7 = o5;
                    ((api.I2.AddFilterRuleViewModel$a) arg1).$init(arg2, arg3, arg4, arg5, arg6, arg7, oA8);
                    return;
            }
        }
    }

    /** b(LI2/f$a;LT2/k;LC5/a;LT2/j;Ljava/util/Set;Ljava/util/List;Ljava/util/List;LI2/f$b;ILjava/lang/Object;)LI2/f$a; */
    public static Object b(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA8 = null;
        int iA2 = 0, iA9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA9 = arg9 & 1;
                    if (iA9 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.I2.AddFilterRuleViewModel$a) arg1).ruleType;
                case 2:
                    iA9 = arg9 & 2;
                    if (iA9 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.I2.AddFilterRuleViewModel$a) arg1).ruleTextHolder;
                case 4:
                    arg10 = arg3;
                    iA2 = arg9 & 4;
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.I2.AddFilterRuleViewModel$a) arg1).selectedTemplate;
                case 6:
                    o0 = arg4;
                    iA2 = arg9 & 8;
                    if (iA2 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.I2.AddFilterRuleViewModel$a) arg1).allowedModifiers;
                case 8:
                    o1 = arg5;
                    iA2 = arg9 & 16;
                    if (iA2 == 0) { block = 10; continue; }
                case 9:
                    arg6 = ((api.I2.AddFilterRuleViewModel$a) arg1).templates;
                case 10:
                    o2 = arg6;
                    iA2 = arg9 & 32;
                    if (iA2 == 0) { block = 12; continue; }
                case 11:
                    arg7 = ((api.I2.AddFilterRuleViewModel$a) arg1).modifiers;
                case 12:
                    o3 = arg7;
                    iA2 = arg9 & 64;
                    if (iA2 == 0) { block = 14; continue; }
                case 13:
                    arg8 = ((api.I2.AddFilterRuleViewModel$a) arg1).errorType;
                case 14:
                    o4 = arg8;
                    arg3 = arg1;
                    arg4 = arg2;
                    arg5 = arg10;
                    arg6 = o0;
                    arg7 = o1;
                    arg8 = o2;
                    oA8 = o3;
                    arg10 = o4;
                    arg1 = ((api.I2.AddFilterRuleViewModel$a) arg3).a(arg4, arg5, arg6, arg7, arg8, oA8, arg10);
                    return arg1;
            }
        }
    }

    /** a(LT2/k;LC5/a;LT2/j;Ljava/util/Set;Ljava/util/List;Ljava/util/List;LI2/f$b;)LI2/f$a; */
    public static Object a(Object self, Object ruleType, Object ruleTextHolder, Object selectedTemplate, Object allowedModifiers, Object templates, Object modifiers, Object errorType) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = "ruleTextHolder";
        o3 = ruleTextHolder;
        api.kotlin.jvm.internal.Intrinsics.g(ruleTextHolder, o0);
        o0 = "allowedModifiers";
        o5 = allowedModifiers;
        api.kotlin.jvm.internal.Intrinsics.g(allowedModifiers, o0);
        o0 = "templates";
        o6 = templates;
        api.kotlin.jvm.internal.Intrinsics.g(templates, o0);
        o0 = "modifiers";
        o7 = modifiers;
        api.kotlin.jvm.internal.Intrinsics.g(modifiers, o0);
        o0 = api.I2.AddFilterRuleViewModel$a.$allocate();
        o1 = o0;
        o2 = ruleType;
        o4 = selectedTemplate;
        o8 = errorType;
        ((api.I2.AddFilterRuleViewModel$a) o1).$init(o2, o3, o4, o5, o6, o7, o8);
        return o0;
    }

    /** c()Ljava/util/Set; */
    public static Object getAllowedModifiers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AddFilterRuleViewModel$a) self).allowedModifiers;
        return o0;
    }

    /** d()LI2/f$b; */
    public static Object getErrorType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AddFilterRuleViewModel$a) self).errorType;
        return o0;
    }

    /** e()Ljava/util/List; */
    public static Object getModifiers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AddFilterRuleViewModel$a) self).modifiers;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.I2.AddFilterRuleViewModel$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.I2.AddFilterRuleViewModel$a.class);
                    o1 = ((api.I2.AddFilterRuleViewModel$a) self).ruleType;
                    o3 = ((api.I2.AddFilterRuleViewModel$a) other).ruleType;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I2.AddFilterRuleViewModel$a) self).ruleTextHolder;
                    o3 = ((api.I2.AddFilterRuleViewModel$a) other).ruleTextHolder;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.I2.AddFilterRuleViewModel$a) self).selectedTemplate;
                    o3 = ((api.I2.AddFilterRuleViewModel$a) other).selectedTemplate;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.I2.AddFilterRuleViewModel$a) self).allowedModifiers;
                    o3 = ((api.I2.AddFilterRuleViewModel$a) other).allowedModifiers;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.I2.AddFilterRuleViewModel$a) self).templates;
                    o3 = ((api.I2.AddFilterRuleViewModel$a) other).templates;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.I2.AddFilterRuleViewModel$a) self).modifiers;
                    o3 = ((api.I2.AddFilterRuleViewModel$a) other).modifiers;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.I2.AddFilterRuleViewModel$a) self).errorType;
                    other = ((api.I2.AddFilterRuleViewModel$a) other).errorType;
                    if (o1 == other) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()LC5/a; */
    public static Object getRuleTextHolder(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AddFilterRuleViewModel$a) self).ruleTextHolder;
        return o0;
    }

    /** g()LT2/k; */
    public static Object getRuleType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AddFilterRuleViewModel$a) self).ruleType;
        return o0;
    }

    /** h()LT2/j; */
    public static Object getSelectedTemplate(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AddFilterRuleViewModel$a) self).selectedTemplate;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.AddFilterRuleViewModel$a) self).ruleType;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.I2.AddFilterRuleViewModel$a) self).ruleTextHolder;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.I2.AddFilterRuleViewModel$a) self).selectedTemplate;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.I2.AddFilterRuleViewModel$a) self).allowedModifiers;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.I2.AddFilterRuleViewModel$a) self).templates;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.I2.AddFilterRuleViewModel$a) self).modifiers;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.I2.AddFilterRuleViewModel$a) self).errorType;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()Ljava/util/List; */
    public static Object getTemplates(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.AddFilterRuleViewModel$a) self).templates;
        return o0;
    }

    /** j(Ljava/util/Set;)V */
    public static void setAllowedModifiers(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.I2.AddFilterRuleViewModel$a) self).allowedModifiers = arg1;
        return;
    }

    /** k(LI2/f$b;)V */
    public static void setErrorType(Object self, Object arg1) throws Throwable {
        ((api.I2.AddFilterRuleViewModel$a) self).errorType = arg1;
        return;
    }

    /** l(Ljava/util/List;)V */
    public static void setModifiers(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.I2.AddFilterRuleViewModel$a) self).modifiers = arg1;
        return;
    }

    /** m(LC5/a;)V */
    public static void setRuleTextHolder(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.I2.AddFilterRuleViewModel$a) self).ruleTextHolder = arg1;
        return;
    }

    /** n(LT2/k;)V */
    public static void setRuleType(Object self, Object arg1) throws Throwable {
        ((api.I2.AddFilterRuleViewModel$a) self).ruleType = arg1;
        return;
    }

    /** o(LT2/j;)V */
    public static void setSelectedTemplate(Object self, Object arg1) throws Throwable {
        ((api.I2.AddFilterRuleViewModel$a) self).selectedTemplate = arg1;
        return;
    }

    /** p(Ljava/util/List;)V */
    public static void setTemplates(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.I2.AddFilterRuleViewModel$a) self).templates = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = ((api.I2.AddFilterRuleViewModel$a) self).ruleType;
        o1 = ((api.I2.AddFilterRuleViewModel$a) self).ruleTextHolder;
        o2 = ((api.I2.AddFilterRuleViewModel$a) self).selectedTemplate;
        o3 = ((api.I2.AddFilterRuleViewModel$a) self).allowedModifiers;
        o4 = ((api.I2.AddFilterRuleViewModel$a) self).templates;
        o5 = ((api.I2.AddFilterRuleViewModel$a) self).modifiers;
        o6 = ((api.I2.AddFilterRuleViewModel$a) self).errorType;
        o7 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o7).$init();
        o8 = "Configuration(ruleType=";
        ((api.java.lang.StringBuilder) o7).append(o8);
        ((api.java.lang.StringBuilder) o7).append$2(o0);
        o0 = ", ruleTextHolder=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o1);
        o0 = ", selectedTemplate=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o2);
        o0 = ", allowedModifiers=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o3);
        o0 = ", templates=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o4);
        o0 = ", modifiers=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o5);
        o0 = ", errorType=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o6);
        o0 = ")";
        ((api.java.lang.StringBuilder) o7).append(o0);
        o0 = ((api.java.lang.StringBuilder) o7).$toString();
        return o0;
    }
}
