package lowered.Z;

/** Z.b */
public final class b {
    /** LZ/b$a; */
    public static Object o;
    /** Lcom/adguard/android/model/private_browser/SearchEngine; */
    public Object e;
    /** Ljava/lang/Boolean; */
    public Object i;
    /** Ljava/lang/Boolean; */
    public Object j;
    /** Ljava/lang/Boolean; */
    public Object k;
    /** Ljava/lang/Boolean; */
    public Object l;
    /** Ljava/lang/Integer; */
    public Object m;
    /** Ljava/lang/Boolean; */
    public Object n;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.Z.b$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.Z.b$a) o0).$init(o1);
        api.Z.b.o = o0;
        return;
    }

    /** <init>(Lcom/adguard/android/model/private_browser/SearchEngine;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.Z.b) self).e = arg1;
        ((api.Z.b) self).i = arg2;
        ((api.Z.b) self).j = arg3;
        ((api.Z.b) self).k = arg4;
        ((api.Z.b) self).l = arg5;
        ((api.Z.b) self).m = arg6;
        ((api.Z.b) self).n = arg7;
        return;
    }

    /** a()Ljava/lang/Boolean; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z.b) self).i;
        return o0;
    }

    /** b()Ljava/lang/Boolean; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z.b) self).n;
        return o0;
    }

    /** c()Ljava/lang/Integer; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z.b) self).m;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z.b) self).l;
        return o0;
    }

    /** e()Ljava/lang/Boolean; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z.b) self).k;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != arg1) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.Z.b ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.Z.b.class);
                    o1 = ((api.Z.b) self).e;
                    o3 = ((api.Z.b) arg1).e;
                    if (o1 == o3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.Z.b) self).i;
                    o3 = ((api.Z.b) arg1).i;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.Z.b) self).j;
                    o3 = ((api.Z.b) arg1).j;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.Z.b) self).k;
                    o3 = ((api.Z.b) arg1).k;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.Z.b) self).l;
                    o3 = ((api.Z.b) arg1).l;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.Z.b) self).m;
                    o3 = ((api.Z.b) arg1).m;
                    i1 = api.kotlin.jvm.internal.p.a(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.Z.b) self).n;
                    arg1 = ((api.Z.b) arg1).n;
                    iA1 = api.kotlin.jvm.internal.p.a(o1, arg1);
                    if (iA1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()Lcom/adguard/android/model/private_browser/SearchEngine; */
    public static Object f(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z.b) self).e;
        return o0;
    }

    /** g()Ljava/lang/Boolean; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.Z.b) self).j;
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
                    o0 = ((api.Z.b) self).e;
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
                    o2 = ((api.Z.b) self).i;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Z.b) self).j;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Z.b) self).k;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Z.b) self).l;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Z.b) self).m;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    i2 = i1;
                    block = 18; continue;
                case 17:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.Z.b) self).n;
                    if (o2 != null) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 21:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lf3/b;)V */
    public static void serialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.Z.b) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.J.b.SearchEngine;
                    o1 = ((api.J.b) o1).getIdentifier();
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.f3.b) arg1).b(o1, o0);
                case 2:
                    o0 = api.J.b.BrowserDefaultDialogWasShown;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.Z.b) self).i;
                    ((api.f3.b) arg1).l(o0, o1);
                    o0 = api.J.b.SearchSuggestionsEnabled;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.Z.b) self).j;
                    ((api.f3.b) arg1).l(o0, o1);
                    o0 = api.J.b.EnabledSearchSuggestionsDialogWasShown;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.Z.b) self).k;
                    ((api.f3.b) arg1).l(o0, o1);
                    o0 = api.J.b.CreateShortcutDialogWasShown;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.Z.b) self).l;
                    ((api.f3.b) arg1).l(o0, o1);
                    o0 = api.J.b.CountOfOpeningPrivateBrowser;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.Z.b) self).m;
                    ((api.f3.b) arg1).g(o0, o1);
                    o0 = api.J.b.CanShowCreateShortcutXiaomiDialog;
                    o0 = ((api.J.b) o0).getIdentifier();
                    o1 = ((api.Z.b) self).n;
                    ((api.f3.b) arg1).l(o0, o1);
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        o0 = ((api.Z.b) self).e;
        o1 = ((api.Z.b) self).i;
        o2 = ((api.Z.b) self).j;
        o3 = ((api.Z.b) self).k;
        o4 = ((api.Z.b) self).l;
        o5 = ((api.Z.b) self).m;
        o6 = ((api.Z.b) self).n;
        o7 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o7).$init();
        o8 = "PrivateBrowserSettingsImpExData(searchEngine=";
        ((api.java.lang.StringBuilder) o7).append(o8);
        ((api.java.lang.StringBuilder) o7).append$2(o0);
        o0 = ", browserDefaultDialogWasShown=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o1);
        o0 = ", searchSuggestionsEnabled=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o2);
        o0 = ", enabledSearchSuggestionsDialogWasShown=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o3);
        o0 = ", createShortcutDialogWasShown=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o4);
        o0 = ", countOfOpeningPrivateBrowser=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o5);
        o0 = ", canShowCreateShortcutXiaomiDialog=";
        ((api.java.lang.StringBuilder) o7).append(o0);
        ((api.java.lang.StringBuilder) o7).append$2(o6);
        o0 = ")";
        ((api.java.lang.StringBuilder) o7).append(o0);
        o0 = ((api.java.lang.StringBuilder) o7).$toString();
        return o0;
    }
}
