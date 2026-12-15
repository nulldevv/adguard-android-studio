package lowered.l9;

/** Attribute.java (l9.a) */
public final class Attribute {
    /** [Ljava/lang/String; */
    public static String[] k;
    public String e;
    public String i;
    /** Ll9/b; */
    public Object j;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null, o18 = null, o19 = null, o20 = null, o21 = null, o22 = null, o23 = null, o24 = null, o25 = null, o26 = null, o27 = null, o28 = null, o29 = null;
        o28 = "truespeed";
        o29 = "typemustmatch";
        o0 = "allowfullscreen";
        o1 = "async";
        o2 = "autofocus";
        o3 = "checked";
        o4 = "compact";
        o5 = "declare";
        o6 = "default";
        o7 = "defer";
        o8 = "disabled";
        o9 = "formnovalidate";
        o10 = "hidden";
        o11 = "inert";
        o12 = "ismap";
        o13 = "itemscope";
        o14 = "multiple";
        o15 = "muted";
        o16 = "nohref";
        o17 = "noresize";
        o18 = "noshade";
        o19 = "novalidate";
        o20 = "nowrap";
        o21 = "open";
        o22 = "readonly";
        o23 = "required";
        o24 = "reversed";
        o25 = "seamless";
        o26 = "selected";
        o27 = "sortable";
        o0 = new api.java.lang.String[] {(api.java.lang.String) o0, (api.java.lang.String) o1, (api.java.lang.String) o2, (api.java.lang.String) o3, (api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10, (api.java.lang.String) o11, (api.java.lang.String) o12, (api.java.lang.String) o13, (api.java.lang.String) o14, (api.java.lang.String) o15, (api.java.lang.String) o16, (api.java.lang.String) o17, (api.java.lang.String) o18, (api.java.lang.String) o19, (api.java.lang.String) o20, (api.java.lang.String) o21, (api.java.lang.String) o22, (api.java.lang.String) o23, (api.java.lang.String) o24, (api.java.lang.String) o25, (api.java.lang.String) o26, (api.java.lang.String) o27, (api.java.lang.String) o28, (api.java.lang.String) o29};
        api.l9.Attribute.k = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ll9/b;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        api.j9.Validate.j(arg1);
        arg1 = ((api.java.lang.String) arg1).trim();
        api.j9.Validate.h(arg1);
        ((api.l9.Attribute) self).e = arg1;
        ((api.l9.Attribute) self).i = arg2;
        ((api.l9.Attribute) self).j = arg3;
        return;
    }

    /** f(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Appendable;Ll9/f$a;)V */
    public static void f(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0, i4 = 0, i5 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Appendable) arg3).append(arg1);
                    iA0 = api.l9.Attribute.i(arg1, arg2, arg4);
                    if (iA0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = "=\"";
                    ((api.java.lang.Appendable) arg3).append(arg1);
                    o1 = api.l9.Attributes.j(arg2);
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i3 = 1;
                    o0 = arg3;
                    o2 = arg4;
                    api.l9.Entities.e(o0, o1, o2, i3, i4, i5);
                    iA0 = 34;
                    ((api.java.lang.Appendable) arg3).append(iA0);
                case 2:
                    return;
            }
        }
    }

    /** g(Ljava/lang/String;)Z */
    public static int g(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.l9.Attribute.k;
                    iA0 = api.java.util.Arrays.binarySearch(o0, arg1);
                    if (iA0 < 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** i(Ljava/lang/String;Ljava/lang/String;Ll9/f$a;)Z */
    public static int i(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.l9.Document$a) arg3).k();
                    o0 = api.l9.Document$a$a.html;
                    if (arg3 != o0) { block = 6; continue; }
                case 1:
                    if (arg2 == null) { block = 5; continue; }
                case 2:
                    arg3 = "";
                    iA2 = ((api.java.lang.String) arg3).$equals(arg2);
                    if (iA2 != 0) { block = 4; continue; }
                case 3:
                    iA1 = ((api.java.lang.String) arg2).equalsIgnoreCase(arg1);
                    if (iA1 == 0) { block = 6; continue; }
                case 4:
                    iA0 = api.l9.Attribute.g(arg1);
                    if (iA0 == 0) { block = 6; continue; }
                case 5:
                    iA0 = 1;
                    block = 7; continue;
                case 6:
                    iA0 = 0;
                    arg1 = null;
                case 7:
                    return iA0;
            }
        }
    }

    /** a()Ll9/a; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.java.lang.Object) self).$parent$$clone();
                        o0 = bridge.Runtime.cast(o0, api.l9.Attribute.class);
                    } catch (caught.api.java.lang.CloneNotSupportedException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.RuntimeException.$allocate();
                    ((api.java.lang.RuntimeException) o1).$init$2(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** b()Ljava/lang/String; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Attribute) self).e;
        return o0;
    }

    /** c()Ljava/lang/String; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Attribute) self).i;
        o0 = api.l9.Attributes.j(o0);
        return o0;
    }

    /** clone()Ljava/lang/Object; */
    public static Object $clone(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Attribute) self).a();
        return o0;
    }

    /** d()Ljava/lang/String; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.k9.StringUtil.b();
                case 1:
                    try {
                        o1 = api.l9.Document.$allocate();
                        o2 = "";
                        ((api.l9.Document) o1).$init(o2);
                        o1 = ((api.l9.Document) o1).R0();
                        ((api.l9.Attribute) self).e(o0, o1);
                    } catch (caught.api.java.io.IOException error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    o0 = api.k9.StringUtil.n(o0);
                    return o0;
                case 3:
                    o0 = caughtError;
                    o1 = api.i9.SerializationException.$allocate();
                    ((api.i9.SerializationException) o1).$init(o0);
                    throw (Throwable) o1;
            }
        }
    }

    /** e(Ljava/lang/Appendable;Ll9/f$a;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.l9.Attribute) self).e;
        o1 = ((api.l9.Attribute) self).i;
        api.l9.Attribute.f(o0, o1, arg1, arg2);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = 0;
                    o1 = null;
                    if (arg1 == null) { block = 16; continue; }
                case 3:
                    o2 = ((api.java.lang.Object) self).$getClass();
                    o3 = ((api.java.lang.Object) arg1).$getClass();
                    if (o2 == o3) { block = 5; continue; }
                case 4:
                    block = 16; continue;
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.l9.Attribute.class);
                    o2 = ((api.l9.Attribute) self).e;
                    if (o2 == null) { block = 8; continue; }
                case 6:
                    o3 = ((api.l9.Attribute) arg1).e;
                    i2 = ((api.java.lang.String) o2).$equals(o3);
                    if (i2 != 0) { block = 10; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    o2 = ((api.l9.Attribute) arg1).e;
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    o2 = ((api.l9.Attribute) self).i;
                    arg1 = ((api.l9.Attribute) arg1).i;
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    i0 = ((api.java.lang.String) o2).$equals(arg1);
                    block = 15; continue;
                case 12:
                    if (arg1 != null) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    i0 = i1;
                case 15:
                    return i0;
                case 16:
                    return i1;
            }
        }
    }

    /** getKey()Ljava/lang/Object; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Attribute) self).b();
        return o0;
    }

    /** getValue()Ljava/lang/Object; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Attribute) self).c();
        return o0;
    }

    /** h(Ljava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Attribute) self).i;
                    o1 = ((api.l9.Attribute) self).j;
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.l9.Attribute) self).e;
                    o0 = ((api.l9.Attributes) o1).o(o0);
                    o1 = ((api.l9.Attribute) self).j;
                    o2 = ((api.l9.Attribute) self).e;
                    i1 = ((api.l9.Attributes) o1).w(o2);
                    i2 = -1;
                    if (i1 == i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.l9.Attribute) self).j;
                    o2 = ((api.l9.Attributes) o2).j;
                    ((Object[]) o2)[i1] = arg1;
                case 3:
                    ((api.l9.Attribute) self).i = arg1;
                    arg1 = api.l9.Attributes.j(o0);
                    return arg1;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.l9.Attribute) self).e;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.l9.Attribute) self).i;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.String) o2).$hashCode();
                case 5:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** setValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object setValue(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
        arg1 = ((api.l9.Attribute) self).h(arg1);
        return arg1;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.l9.Attribute) self).d();
        return o0;
    }
}
