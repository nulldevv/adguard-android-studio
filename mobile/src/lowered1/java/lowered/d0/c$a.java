package lowered.d0;

/** d0.c$a */
public final class c$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.d0.c$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.d0.c$a) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)Ld0/c; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i1 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.L.c.SearchEngine;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o0 = ((api.c4.a) arg1).p(o0);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 6; continue; }
                case 1:
                    o2 = api.com.adguard.android.model.private_browser.SearchEngine.values();
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = 0;
                    o4 = null;
                case 2:
                    if (i4 >= i3) { block = 6; continue; }
                case 3:
                    o5 = ((Object[]) o2)[i4];
                    o6 = ((api.java.lang.Enum) o5).name();
                    i6 = api.kotlin.jvm.internal.p.b(o6, o0);
                    if (i6 == 0) { block = 5; continue; }
                case 4:
                    o1 = o5;
                    block = 6; continue;
                case 5:
                    i4 = i4 + 1;
                    block = 2; continue;
                case 6:
                    o3 = o1;
                    o0 = api.L.c.BrowserDefaultDialogWasShown;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o4 = ((api.c4.a) arg1).g(o0);
                    o0 = api.L.c.SearchSuggestionsEnabled;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o5 = ((api.c4.a) arg1).g(o0);
                    o0 = api.L.c.EnabledSearchSuggestionsDialogWasShown;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o6 = ((api.c4.a) arg1).g(o0);
                    o0 = api.L.c.CreateShortcutDialogWasShown;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o7 = ((api.c4.a) arg1).g(o0);
                    o0 = api.L.c.CountOfOpeningPrivateBrowser;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o8 = ((api.c4.a) arg1).b(o0);
                    o0 = api.L.c.CanShowCreateShortcutXiaomiDialog;
                    o0 = ((api.L.c) o0).getIdentifier();
                    o9 = ((api.c4.a) arg1).g(o0);
                    arg1 = api.d0.c.$allocate();
                    o2 = arg1;
                    ((api.d0.c) o2).$init(o3, o4, o5, o6, o7, o8, o9);
                    return arg1;
            }
        }
    }

    /** c()Ld0/c; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        o8 = api.d0.c.$allocate();
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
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
        o0 = o8;
        ((api.d0.c) o0).$init(o1, o2, o3, o4, o5, o6, o7);
        return o8;
    }
}
