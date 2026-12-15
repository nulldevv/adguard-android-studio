package lowered.g2;

/** RelatedToPrivateBrowserDialogsExtensions.kt (g2.b$d) */
public final class RelatedToPrivateBrowserDialogsExtensions$d {
    public String e;
    public String i;
    public String j;
    /** Landroid/webkit/JsResult; */
    public Object k;
    /** Lt7/a; */
    public Object l;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;Lt7/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        int iA1 = 0;
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d) self).e = arg1;
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d) self).i = arg2;
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d) self).j = arg3;
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d) self).k = arg4;
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d) self).l = arg5;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lkotlin/jvm/internal/D;Landroid/webkit/JsResult;Ly4/b;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.g2.RelatedToPrivateBrowserDialogsExtensions$d.c(arg1, arg2, arg3);
        return;
    }

    /** c(Lkotlin/jvm/internal/D;Landroid/webkit/JsResult;Ly4/b;)V */
    public static void c(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$resultUsed";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
                    iA0 = ((api.kotlin.jvm.internal.Ref$D) arg1).e;
                    if (iA0 != 0) { block = 3; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    ((api.android.webkit.JsResult) arg2).cancel();
                case 3:
                    return;
            }
        }
    }

    /** b(LC4/b;)V */
    public static void b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$defaultDialog";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d) self).e;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o1 = ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d) self).i;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    o1 = api.kotlin.jvm.internal.Ref$D.$allocate();
                    ((api.kotlin.jvm.internal.Ref$D) o1).$init();
                    o2 = ((api.C4.AbstractDialogPackager) arg1).v();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i3 = api.e.l.Ms;
                    block = 7; continue;
                case 6:
                    i3 = api.e.l.Ls;
                case 7:
                    ((api.i5.TextLambdaHolder) o2).h(i3);
                    o2 = ((api.C4.AbstractDialogPackager) arg1).o();
                    o3 = api.g2.RelatedToPrivateBrowserDialogsExtensions$d$a.$allocate();
                    o4 = ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d) self).j;
                    ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d$a) o3).$init(o4);
                    ((api.C4.MessageViewPackager$f) o2).i(o3);
                    o2 = api.g2.RelatedToPrivateBrowserDialogsExtensions$d$b.$allocate();
                    o3 = ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d) self).k;
                    o4 = ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d) self).l;
                    ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d$b) o2).$init(i0, o3, o1, o4);
                    ((api.C4.DefaultDialogPackager$b) arg1).A(o2);
                    o0 = ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d) self).k;
                    o2 = api.g2.h.$allocate();
                    ((api.g2.h) o2).$init(o1, o0);
                    ((api.C4.AbstractDialogPackager) arg1).w(o2);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.C4.DefaultDialogPackager$b.class);
        ((api.g2.RelatedToPrivateBrowserDialogsExtensions$d) self).b(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
