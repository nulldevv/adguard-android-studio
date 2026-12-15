package lowered.o2;

/** ExtensionsCatalog.kt (o2.r$e$a) */
public final class ExtensionsCatalog$e$a {
    /** Lo2/r; */
    public Object e;
    public boolean i;
    public String j;

    /** <init>(Lo2/r;ZLjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        ((api.o2.ExtensionsCatalog$e$a) self).e = arg1;
        ((api.o2.ExtensionsCatalog$e$a) self).i = arg2;
        ((api.o2.ExtensionsCatalog$e$a) self).j = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a()Lo2/N0; */
    public static Object a(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.ExtensionsCatalog$e$a) self).e;
                    o0 = api.o2.ExtensionsCatalog.c(o0);
                    o0 = ((api.C.d) o0).U8();
                    o1 = ((api.o2.ExtensionsCatalog$e$a) self).j;
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.C.Extension.class);
                    o3 = ((api.C.Extension) o3).d();
                    o3 = ((api.C.ExtensionMeta) o3).getName();
                    i3 = api.kotlin.jvm.internal.Intrinsics.b(o3, o1);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i2 = 0;
                    o2 = null;
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.C.Extension.class);
                    if (o2 != null) { block = 7; continue; }
                case 6:
                    o0 = api.o2.ToggleOutcome$a.a;
                    return o0;
                case 7:
                    o0 = ((api.o2.ExtensionsCatalog$e$a) self).e;
                    o0 = api.o2.ExtensionsCatalog.c(o0);
                    i1 = ((api.o2.ExtensionsCatalog$e$a) self).i;
                    ((api.C.d) o0).M0(o2, i1);
                    i0 = ((api.o2.ExtensionsCatalog$e$a) self).i;
                    ((api.C.Extension) o2).h(i0);
                    o0 = api.o2.ToggleOutcome$a.a;
                    return o0;
            }
        }
    }

    /** invoke()Ljava/lang/Object; */
    public static Object invoke(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.ExtensionsCatalog$e$a) self).a();
        return o0;
    }
}
