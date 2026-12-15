package lowered.I2;

/** ExtensionEditorViewModel.kt (I2.v$n$a) */
public final class ExtensionEditorViewModel$n$a {
    public String e;
    /** LI2/v; */
    public Object i;

    /** <init>(Ljava/lang/String;LI2/v;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.ExtensionEditorViewModel$n$a) self).e = arg1;
        ((api.I2.ExtensionEditorViewModel$n$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI2/v$b;)LI2/v$b; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.I2.ExtensionEditorViewModel$n$a) self).e;
                    ((api.I2.ExtensionEditorViewModel$b) arg1).h(o0);
                    i0 = 0;
                    o0 = null;
                    ((api.I2.ExtensionEditorViewModel$b) arg1).g(o0);
                    o1 = ((api.I2.ExtensionEditorViewModel$b) arg1).a();
                    o2 = api.I2.ExtensionEditorViewModel$d$a.a;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o3 = o0;
                    block = 9; continue;
                case 2:
                    i2 = (o1 instanceof api.I2.ExtensionEditorViewModel$d$b ? 1 : 0);
                    if (i2 == 0) { block = 27; continue; }
                case 3:
                    o2 = ((api.I2.ExtensionEditorViewModel$n$a) self).i;
                    o2 = api.I2.ExtensionEditorViewModel.o(o2);
                    o2 = ((api.C.d) o2).U8();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 4:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.C.Extension.class);
                    o4 = ((api.C.Extension) o4).d();
                    o4 = ((api.C.ExtensionMeta) o4).getName();
                    o5 = o1;
                    o5 = bridge.Runtime.cast(o5, api.I2.ExtensionEditorViewModel$d$b.class);
                    o5 = ((api.I2.ExtensionEditorViewModel$d$b) o5).a();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o4, o5);
                    if (i4 == 0) { block = 4; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o3 = o0;
                case 8:
                    o3 = bridge.Runtime.cast(o3, api.C.Extension.class);
                case 9:
                    if (o3 == null) { block = 13; continue; }
                case 10:
                    o1 = ((api.C.Extension) o3).d();
                    if (o1 == null) { block = 13; continue; }
                case 11:
                    o1 = ((api.C.ExtensionMeta) o1).getDownloadUrl();
                    if (o1 == null) { block = 13; continue; }
                case 12:
                    o1 = api.x3.StringExtensions.e(o1);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    block = 14; continue;
                case 13:
                    o1 = o0;
                case 14:
                    o2 = ((api.I2.ExtensionEditorViewModel$n$a) self).i;
                    o2 = api.I2.ExtensionEditorViewModel.o(o2);
                    o4 = ((api.I2.ExtensionEditorViewModel$n$a) self).e;
                    if (o3 == null) { block = 16; continue; }
                case 15:
                    o0 = ((api.C.Extension) o3).e();
                case 16:
                    o0 = ((api.C.d) o2).E4(o4, o1, o0);
                    o1 = api.I2.ExtensionEditorViewModel.r();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Extension parse result: ";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.C3.Logger) o1).debug(o2);
                    o1 = api.C.ExtensionsManager$c$b.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    o0 = api.I2.ExtensionEditorViewModel$g$b.$allocate();
                    o1 = api.I2.ExtensionEditorViewModel$c.ParseError;
                    ((api.I2.ExtensionEditorViewModel$g$b) o0).$init(o1);
                    ((api.I2.ExtensionEditorViewModel$b) arg1).i(o0);
                    block = 26; continue;
                case 18:
                    o1 = api.C.ExtensionsManager$c$d.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    o0 = api.I2.ExtensionEditorViewModel$g$b.$allocate();
                    o1 = api.I2.ExtensionEditorViewModel$c.UnsupportedUserStyle;
                    ((api.I2.ExtensionEditorViewModel$g$b) o0).$init(o1);
                    ((api.I2.ExtensionEditorViewModel$b) arg1).i(o0);
                    block = 26; continue;
                case 20:
                    o1 = api.C.ExtensionsManager$c$a.a;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o0 = api.I2.ExtensionEditorViewModel$g$b.$allocate();
                    o1 = api.I2.ExtensionEditorViewModel$c.NameTooLong;
                    ((api.I2.ExtensionEditorViewModel$g$b) o0).$init(o1);
                    ((api.I2.ExtensionEditorViewModel$b) arg1).i(o0);
                    block = 26; continue;
                case 22:
                    i1 = (o0 instanceof api.C.ExtensionsManager$c$c ? 1 : 0);
                    if (i1 == 0) { block = 26; continue; }
                case 23:
                    o1 = ((api.I2.ExtensionEditorViewModel$n$a) self).i;
                    o0 = bridge.Runtime.cast(o0, api.C.ExtensionsManager$c$c.class);
                    o2 = ((api.C.ExtensionsManager$c$c) o0).a();
                    o3 = ((api.I2.ExtensionEditorViewModel$b) arg1).a();
                    i1 = api.I2.ExtensionEditorViewModel.t(o1, o2, o3);
                    if (i1 != 0) { block = 25; continue; }
                case 24:
                    o1 = ((api.I2.ExtensionEditorViewModel$n$a) self).i;
                    o0 = ((api.C.ExtensionsManager$c$c) o0).a();
                    api.I2.ExtensionEditorViewModel.u(o1, o0, arg1);
                    block = 26; continue;
                case 25:
                    o1 = api.I2.ExtensionEditorViewModel$g$a.a;
                    ((api.I2.ExtensionEditorViewModel$b) arg1).i(o1);
                    o1 = api.I2.ExtensionEditorViewModel$f$a.$allocate();
                    o0 = ((api.C.ExtensionsManager$c$c) o0).a();
                    ((api.I2.ExtensionEditorViewModel$f$a) o1).$init(o0);
                    ((api.I2.ExtensionEditorViewModel$b) arg1).g(o1);
                case 26:
                    o0 = ((api.I2.ExtensionEditorViewModel$n$a) self).i;
                    arg1 = api.I2.ExtensionEditorViewModel.m(o0, arg1);
                    return arg1;
                case 27:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.ExtensionEditorViewModel$b.class);
        arg1 = ((api.I2.ExtensionEditorViewModel$n$a) self).a(arg1);
        return arg1;
    }
}
