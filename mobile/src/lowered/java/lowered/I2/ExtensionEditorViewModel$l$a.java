package lowered.I2;

/** ExtensionEditorViewModel.kt (I2.v$l$a) */
public final class ExtensionEditorViewModel$l$a {
    /** LC/a; */
    public Object e;
    /** LI2/v; */
    public Object i;

    /** <init>(LC/a;LI2/v;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.I2.ExtensionEditorViewModel$l$a) self).e = arg1;
        ((api.I2.ExtensionEditorViewModel$l$a) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LI2/v$b;)LI2/v$b; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    ((api.I2.ExtensionEditorViewModel$b) arg1).g(o0);
                    o1 = ((api.I2.ExtensionEditorViewModel$b) arg1).a();
                    o2 = api.I2.ExtensionEditorViewModel$d$a.a;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    if (i2 == 0) { block = 3; continue; }
                case 1:
                    o1 = ((api.I2.ExtensionEditorViewModel$l$a) self).e;
                    o1 = ((api.C.Extension) o1).d();
                    o1 = ((api.C.ExtensionMeta) o1).getName();
                    if (o1 != null) { block = 5; continue; }
                case 2:
                    o1 = "";
                    block = 5; continue;
                case 3:
                    i2 = (o1 instanceof api.I2.ExtensionEditorViewModel$d$b ? 1 : 0);
                    if (i2 == 0) { block = 19; continue; }
                case 4:
                    o1 = bridge.Runtime.cast(o1, api.I2.ExtensionEditorViewModel$d$b.class);
                    o1 = ((api.I2.ExtensionEditorViewModel$d$b) o1).a();
                case 5:
                    o2 = api.I2.ExtensionEditorViewModel.r();
                    o3 = ((api.I2.ExtensionEditorViewModel$l$a) self).e;
                    o3 = ((api.C.Extension) o3).d();
                    o3 = ((api.C.ExtensionMeta) o3).getName();
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Overwriting extension with name ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o1);
                    o5 = " to ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    o3 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.C3.Logger) o2).info(o3);
                    o2 = ((api.I2.ExtensionEditorViewModel$l$a) self).i;
                    o2 = api.I2.ExtensionEditorViewModel.o(o2);
                    o2 = ((api.C.d) o2).U8();
                    o3 = ((api.I2.ExtensionEditorViewModel$l$a) self).e;
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 6:
                    i4 = ((api.java.util.Iterator) o2).hasNext();
                    if (i4 == 0) { block = 9; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o5 = o4;
                    o5 = bridge.Runtime.cast(o5, api.C.Extension.class);
                    o6 = ((api.C.Extension) o3).d();
                    o6 = ((api.C.ExtensionMeta) o6).getName();
                    o5 = ((api.C.Extension) o5).d();
                    o5 = ((api.C.ExtensionMeta) o5).getName();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o6, o5);
                    if (i5 == 0) { block = 6; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    o4 = o0;
                case 10:
                    o4 = bridge.Runtime.cast(o4, api.C.Extension.class);
                    if (o4 == null) { block = 12; continue; }
                case 11:
                    o2 = ((api.I2.ExtensionEditorViewModel$l$a) self).i;
                    o2 = api.I2.ExtensionEditorViewModel.o(o2);
                    ((api.C.d) o2).g0(o4);
                case 12:
                    o2 = ((api.I2.ExtensionEditorViewModel$l$a) self).i;
                    o2 = api.I2.ExtensionEditorViewModel.o(o2);
                    o2 = ((api.C.d) o2).U8();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 13:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 16; continue; }
                case 14:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.C.Extension.class);
                    o4 = ((api.C.Extension) o4).d();
                    o4 = ((api.C.ExtensionMeta) o4).getName();
                    i4 = api.kotlin.jvm.internal.Intrinsics.b(o1, o4);
                    if (i4 == 0) { block = 13; continue; }
                case 15:
                    o0 = o3;
                case 16:
                    o0 = bridge.Runtime.cast(o0, api.C.Extension.class);
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o1 = ((api.I2.ExtensionEditorViewModel$l$a) self).i;
                    o1 = api.I2.ExtensionEditorViewModel.o(o1);
                    ((api.C.d) o1).g0(o0);
                case 18:
                    o0 = ((api.I2.ExtensionEditorViewModel$l$a) self).i;
                    o0 = api.I2.ExtensionEditorViewModel.o(o0);
                    o1 = ((api.I2.ExtensionEditorViewModel$l$a) self).e;
                    ((api.C.d) o0).X9(o1);
                    o0 = api.I2.ExtensionEditorViewModel$g$c.$allocate();
                    o1 = api.I2.ExtensionEditorViewModel$h.Replace;
                    o2 = ((api.I2.ExtensionEditorViewModel$l$a) self).e;
                    o2 = ((api.C.Extension) o2).d();
                    o2 = ((api.C.ExtensionMeta) o2).getName();
                    ((api.I2.ExtensionEditorViewModel$g$c) o0).$init(o1, o2);
                    ((api.I2.ExtensionEditorViewModel$b) arg1).i(o0);
                    o0 = ((api.I2.ExtensionEditorViewModel$l$a) self).i;
                    arg1 = api.I2.ExtensionEditorViewModel.m(o0, arg1);
                    return arg1;
                case 19:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.ExtensionEditorViewModel$b.class);
        arg1 = ((api.I2.ExtensionEditorViewModel$l$a) self).a(arg1);
        return arg1;
    }
}
