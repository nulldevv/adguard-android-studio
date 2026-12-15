package lowered.I2;

/** ExtensionEditorViewModel.kt (I2.v) */
public final class ExtensionEditorViewModel {
    /** LI2/v$a; */
    public static Object h;
    /** LC3/n; */
    public static Object i;
    /** LC/d; */
    public Object extensionsManager;
    public String initialSource;
    public String currentSource;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.I2.ExtensionEditorViewModel$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.I2.ExtensionEditorViewModel$a) o0).$init(o1);
        api.I2.ExtensionEditorViewModel.h = o0;
        o0 = api.C3.LoggerFactory.a;
        o1 = api.I2.ExtensionEditorViewModel.class;
        o1 = api.kotlin.jvm.internal.Reflection.b(o1);
        o0 = ((api.C3.LoggerFactory) o0).b(o1);
        api.I2.ExtensionEditorViewModel.i = o0;
        return;
    }

    /** <init>(LC/d;LJ3/t;Lm3/N;)V */
    public static void initialize(Object self, Object extensionsManager, Object eventsManager, Object threading) throws Throwable {
        Object o0 = null;
        o0 = "extensionsManager";
        api.kotlin.jvm.internal.Intrinsics.g(extensionsManager, o0);
        o0 = "eventsManager";
        api.kotlin.jvm.internal.Intrinsics.g(eventsManager, o0);
        o0 = "threading";
        api.kotlin.jvm.internal.Intrinsics.g(threading, o0);
        o0 = "extension-editor";
        ((api.M5.UiStateViewModel) self).$init(eventsManager, o0, threading);
        ((api.I2.ExtensionEditorViewModel) self).extensionsManager = extensionsManager;
        extensionsManager = "";
        ((api.I2.ExtensionEditorViewModel) self).initialSource = extensionsManager;
        ((api.I2.ExtensionEditorViewModel) self).currentSource = extensionsManager;
        return;
    }

    /** m(LI2/v;LI2/v$b;)LI2/v$b; */
    public static Object m(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.M5.UiStateViewModel) arg1).c(arg2);
        arg1 = bridge.Runtime.cast(arg1, api.I2.ExtensionEditorViewModel$b.class);
        return arg1;
    }

    /** n(LI2/v;)Ljava/lang/String; */
    public static Object n(Object arg1) throws Throwable {
        arg1 = ((api.I2.ExtensionEditorViewModel) arg1).currentSource;
        return arg1;
    }

    /** o(LI2/v;)LC/d; */
    public static Object o(Object arg1) throws Throwable {
        arg1 = ((api.I2.ExtensionEditorViewModel) arg1).extensionsManager;
        return arg1;
    }

    /** p(LI2/v;LI2/v$d;LI2/v$e;)Ljava/lang/String; */
    public static Object p(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.I2.ExtensionEditorViewModel) arg1).z(arg2, arg3);
        return arg1;
    }

    /** q(LI2/v;)Ljava/lang/String; */
    public static Object q(Object arg1) throws Throwable {
        arg1 = ((api.I2.ExtensionEditorViewModel) arg1).initialSource;
        return arg1;
    }

    /** r()LC3/n; */
    public static Object r() throws Throwable {
        Object o0 = null;
        o0 = api.I2.ExtensionEditorViewModel.i;
        return o0;
    }

    /** s(LI2/v;)Lf5/a; */
    public static Object s(Object arg1) throws Throwable {
        arg1 = ((api.M5.UiStateViewModel) arg1).getModelAdapter();
        return arg1;
    }

    /** t(LI2/v;LC/a;LI2/v$d;)Z */
    public static int t(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.I2.ExtensionEditorViewModel) arg1).B(arg2, arg3);
        return iA0;
    }

    /** u(LI2/v;LC/a;LI2/v$b;)LI2/v$b; */
    public static Object u(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.I2.ExtensionEditorViewModel) arg1).E(arg2, arg3);
        return arg1;
    }

    /** v(LI2/v;Ljava/lang/String;)V */
    public static void v(Object arg1, Object arg2) throws Throwable {
        ((api.I2.ExtensionEditorViewModel) arg1).currentSource = arg2;
        return;
    }

    /** w(LI2/v;Ljava/lang/String;)V */
    public static void w(Object arg1, Object arg2) throws Throwable {
        ((api.I2.ExtensionEditorViewModel) arg1).initialSource = arg2;
        return;
    }

    /** A(Ljava/lang/String;)V */
    public static void A(Object self, Object source) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "source";
        api.kotlin.jvm.internal.Intrinsics.g(source, o0);
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.I2.ExtensionEditorViewModel$k.$allocate();
        ((api.I2.ExtensionEditorViewModel$k) o1).$init(self, source);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** B(LC/a;LI2/v$d;)Z */
    public static int B(Object self, Object parsedExtension, Object mode) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    parsedExtension = ((api.C.Extension) parsedExtension).d();
                    parsedExtension = ((api.C.ExtensionMeta) parsedExtension).getName();
                    if (parsedExtension != null) { block = 2; continue; }
                case 1:
                    parsedExtension = "";
                case 2:
                    o0 = api.I2.ExtensionEditorViewModel$d$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(mode, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    mode = ((api.I2.ExtensionEditorViewModel) self).extensionsManager;
                    iA1 = ((api.C.d) mode).R8(parsedExtension);
                    block = 9; continue;
                case 4:
                    i0 = (mode instanceof api.I2.ExtensionEditorViewModel$d$b ? 1 : 0);
                    if (i0 == 0) { block = 10; continue; }
                case 5:
                    mode = bridge.Runtime.cast(mode, api.I2.ExtensionEditorViewModel$d$b.class);
                    mode = ((api.I2.ExtensionEditorViewModel$d$b) mode).a();
                    iA2 = api.kotlin.jvm.internal.Intrinsics.b(parsedExtension, mode);
                    if (iA2 != 0) { block = 8; continue; }
                case 6:
                    mode = ((api.I2.ExtensionEditorViewModel) self).extensionsManager;
                    iA1 = ((api.C.d) mode).R8(parsedExtension);
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    iA1 = 1;
                    block = 9; continue;
                case 8:
                    iA1 = 0;
                    parsedExtension = null;
                case 9:
                    return iA1;
                case 10:
                    parsedExtension = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) parsedExtension).$init();
                    throw (Throwable) parsedExtension;
            }
        }
    }

    /** C(LC/a;)V */
    public static void C(Object self, Object extension) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extension";
        api.kotlin.jvm.internal.Intrinsics.g(extension, o0);
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.I2.ExtensionEditorViewModel$l.$allocate();
        ((api.I2.ExtensionEditorViewModel$l) o1).$init(self, extension);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** D(Ljava/lang/String;LI2/v$e;)V */
    public static void D(Object self, Object extensionName, Object extensionType) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "extensionType";
        api.kotlin.jvm.internal.Intrinsics.g(extensionType, o0);
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.I2.ExtensionEditorViewModel$m.$allocate();
        ((api.I2.ExtensionEditorViewModel$m) o1).$init(extensionName, extensionType, self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** E(LC/a;LI2/v$b;)LI2/v$b; */
    public static Object E(Object self, Object parsedExtension, Object configuration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C.Extension) parsedExtension).d();
                    o0 = ((api.C.ExtensionMeta) o0).getName();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    o1 = ((api.I2.ExtensionEditorViewModel$b) configuration).a();
                    o2 = api.I2.ExtensionEditorViewModel$d$a.a;
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o1, o2);
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.I2.ExtensionEditorViewModel) self).extensionsManager;
                    i0 = ((api.C.d) o1).R8(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = api.I2.ExtensionEditorViewModel$g$a.a;
                    ((api.I2.ExtensionEditorViewModel$b) configuration).i(o0);
                    o0 = api.I2.ExtensionEditorViewModel$f$a.$allocate();
                    ((api.I2.ExtensionEditorViewModel$f$a) o0).$init(parsedExtension);
                    ((api.I2.ExtensionEditorViewModel$b) configuration).g(o0);
                    block = 18; continue;
                case 5:
                    o0 = api.I2.ExtensionEditorViewModel$g$c.$allocate();
                    o1 = api.I2.ExtensionEditorViewModel$h.Save;
                    ((api.I2.ExtensionEditorViewModel$g$c) o0).$init(o1, o4, i3, o4);
                    ((api.I2.ExtensionEditorViewModel$b) configuration).i(o0);
                    o0 = ((api.I2.ExtensionEditorViewModel) self).extensionsManager;
                    ((api.C.d) o0).X9(parsedExtension);
                    block = 18; continue;
                case 6:
                    i2 = (o1 instanceof api.I2.ExtensionEditorViewModel$d$b ? 1 : 0);
                    if (i2 == 0) { block = 18; continue; }
                case 7:
                    o1 = bridge.Runtime.cast(o1, api.I2.ExtensionEditorViewModel$d$b.class);
                    o1 = ((api.I2.ExtensionEditorViewModel$d$b) o1).a();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o0, o1);
                    i2 = i2 ^ 1;
                    if (i2 != 0) { block = 9; continue; }
                case 8:
                    o0 = api.I2.ExtensionEditorViewModel$g$c.$allocate();
                    o1 = api.I2.ExtensionEditorViewModel$h.Save;
                    ((api.I2.ExtensionEditorViewModel$g$c) o0).$init(o1, o4, i3, o4);
                    ((api.I2.ExtensionEditorViewModel$b) configuration).i(o0);
                    o0 = ((api.I2.ExtensionEditorViewModel) self).extensionsManager;
                    ((api.C.d) o0).o1(parsedExtension);
                    parsedExtension = ((api.M5.UiStateViewModel) self).c(configuration);
                    parsedExtension = bridge.Runtime.cast(parsedExtension, api.I2.ExtensionEditorViewModel$b.class);
                    return parsedExtension;
                case 9:
                    o2 = ((api.I2.ExtensionEditorViewModel) self).extensionsManager;
                    i2 = ((api.C.d) o2).R8(o0);
                    if (i2 == 0) { block = 11; continue; }
                case 10:
                    o0 = api.I2.ExtensionEditorViewModel$g$a.a;
                    ((api.I2.ExtensionEditorViewModel$b) configuration).i(o0);
                    o0 = api.I2.ExtensionEditorViewModel$f$a.$allocate();
                    ((api.I2.ExtensionEditorViewModel$f$a) o0).$init(parsedExtension);
                    ((api.I2.ExtensionEditorViewModel$b) configuration).g(o0);
                    parsedExtension = ((api.M5.UiStateViewModel) self).c(configuration);
                    parsedExtension = bridge.Runtime.cast(parsedExtension, api.I2.ExtensionEditorViewModel$b.class);
                    return parsedExtension;
                case 11:
                    o2 = ((api.I2.ExtensionEditorViewModel) self).extensionsManager;
                    o2 = ((api.C.d) o2).U8();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 12:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o5 = o3;
                    o5 = bridge.Runtime.cast(o5, api.C.Extension.class);
                    o5 = ((api.C.Extension) o5).d();
                    o5 = ((api.C.ExtensionMeta) o5).getName();
                    i5 = api.kotlin.jvm.internal.Intrinsics.b(o5, o1);
                    if (i5 == 0) { block = 12; continue; }
                case 14:
                    o4 = o3;
                case 15:
                    o4 = bridge.Runtime.cast(o4, api.C.Extension.class);
                    if (o4 == null) { block = 17; continue; }
                case 16:
                    o1 = ((api.I2.ExtensionEditorViewModel) self).extensionsManager;
                    ((api.C.d) o1).g0(o4);
                case 17:
                    o1 = ((api.I2.ExtensionEditorViewModel) self).extensionsManager;
                    ((api.C.d) o1).X9(parsedExtension);
                    parsedExtension = api.I2.ExtensionEditorViewModel$g$c.$allocate();
                    o1 = api.I2.ExtensionEditorViewModel$h.Save;
                    ((api.I2.ExtensionEditorViewModel$g$c) parsedExtension).$init(o1, o0);
                    ((api.I2.ExtensionEditorViewModel$b) configuration).i(parsedExtension);
                case 18:
                    parsedExtension = ((api.M5.UiStateViewModel) self).c(configuration);
                    parsedExtension = bridge.Runtime.cast(parsedExtension, api.I2.ExtensionEditorViewModel$b.class);
                    return parsedExtension;
            }
        }
    }

    /** F(Ljava/lang/String;)V */
    public static void F(Object self, Object source) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "source";
        api.kotlin.jvm.internal.Intrinsics.g(source, o0);
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.I2.ExtensionEditorViewModel$n.$allocate();
        ((api.I2.ExtensionEditorViewModel$n) o1).$init(self, source);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** G()V */
    public static void G(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.I2.ExtensionEditorViewModel$o.$allocate();
        ((api.I2.ExtensionEditorViewModel$o) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** H(Ljava/lang/String;)V */
    public static void H(Object self, Object source) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "source";
        api.kotlin.jvm.internal.Intrinsics.g(source, o0);
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.I2.ExtensionEditorViewModel$p.$allocate();
        ((api.I2.ExtensionEditorViewModel$p) o1).$init(self, source);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** d()LM5/b$a; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.I2.ExtensionEditorViewModel) self).k();
        return o0;
    }

    /** e(LM5/b$a;LM5/b$a;)V */
    public static void e(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.I2.ExtensionEditorViewModel$b.class);
        arg2 = bridge.Runtime.cast(arg2, api.I2.ExtensionEditorViewModel$b.class);
        ((api.I2.ExtensionEditorViewModel) self).l(arg1, arg2);
        return;
    }

    /** k()LI2/v$b; */
    public static Object k(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i5 = 0;
        o6 = api.I2.ExtensionEditorViewModel$b.$allocate();
        o1 = api.I2.ExtensionEditorViewModel$d$a.a;
        o2 = api.I2.ExtensionEditorViewModel$e.Userscript;
        o4 = api.I2.ExtensionEditorViewModel$g$a.a;
        i5 = 0;
        o5 = null;
        o3 = "";
        o0 = o6;
        ((api.I2.ExtensionEditorViewModel$b) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** l(LI2/v$b;LI2/v$b;)V */
    public static void l(Object self, Object previousConfiguration, Object configuration) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "configuration";
                    api.kotlin.jvm.internal.Intrinsics.g(configuration, o0);
                    ((api.M5.UiStateViewModel) self).$parent$e(previousConfiguration, configuration);
                    if (previousConfiguration == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.I2.ExtensionEditorViewModel$b) previousConfiguration).a();
                    ((api.I2.ExtensionEditorViewModel$b) configuration).f(o0);
                    o0 = ((api.I2.ExtensionEditorViewModel$b) previousConfiguration).e();
                    ((api.I2.ExtensionEditorViewModel$b) configuration).j(o0);
                    o0 = ((api.I2.ExtensionEditorViewModel$b) previousConfiguration).d();
                    ((api.I2.ExtensionEditorViewModel$b) configuration).i(o0);
                    previousConfiguration = ((api.I2.ExtensionEditorViewModel$b) previousConfiguration).b();
                    ((api.I2.ExtensionEditorViewModel$b) configuration).g(previousConfiguration);
                case 2:
                    previousConfiguration = ((api.I2.ExtensionEditorViewModel) self).currentSource;
                    ((api.I2.ExtensionEditorViewModel$b) configuration).h(previousConfiguration);
                    return;
            }
        }
    }

    /** x()V */
    public static void x(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.M5.UiStateViewModel) self).getSerial();
        o1 = api.I2.ExtensionEditorViewModel$j.$allocate();
        ((api.I2.ExtensionEditorViewModel$j) o1).$init(self);
        ((api.m3.WorkExecutor$P) o0).d(o1);
        return;
    }

    /** y(LI2/v$e;)Ljava/lang/String; */
    public static Object y(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.I2.ExtensionEditorViewModel$i.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 4; continue; }
                case 1:
                    i0 = 2;
                    if (iA1 != i0) { block = 3; continue; }
                case 2:
                    arg1 = "/* ==UserStyle==\n@name New userstyle\n@version 1.0\n==/UserStyle== */\nbody {\n/* No styles yet... */\n}";
                    block = 5; continue;
                case 3:
                    arg1 = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) arg1).$init();
                    throw (Throwable) arg1;
                case 4:
                    arg1 = "// ==UserScript==\n// @name New userscript\n// @version 1.0\n// ==/UserScript==\nfunction main() {\n// Do something...\n}\nmain();\n";
                case 5:
                    return arg1;
            }
        }
    }

    /** z(LI2/v$d;LI2/v$e;)Ljava/lang/String; */
    public static Object z(Object self, Object mode, Object type) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I2.ExtensionEditorViewModel) self).initialSource;
                    i1 = api.N8.o.y(o0);
                    if (i1 == 0) { block = 14; continue; }
                case 1:
                    o0 = api.I2.ExtensionEditorViewModel$d$a.a;
                    i0 = api.kotlin.jvm.internal.Intrinsics.b(mode, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 2:
                    mode = ((api.I2.ExtensionEditorViewModel) self).y(type);
                case 3:
                    o0 = mode;
                    block = 14; continue;
                case 4:
                    i0 = (mode instanceof api.I2.ExtensionEditorViewModel$d$b ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 5:
                    o0 = ((api.I2.ExtensionEditorViewModel) self).extensionsManager;
                    o0 = ((api.C.d) o0).U8();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 9; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = o1;
                    o2 = bridge.Runtime.cast(o2, api.C.Extension.class);
                    o2 = ((api.C.Extension) o2).d();
                    o2 = ((api.C.ExtensionMeta) o2).getName();
                    o3 = mode;
                    o3 = bridge.Runtime.cast(o3, api.I2.ExtensionEditorViewModel$d$b.class);
                    o3 = ((api.I2.ExtensionEditorViewModel$d$b) o3).a();
                    i2 = api.kotlin.jvm.internal.Intrinsics.b(o2, o3);
                    if (i2 == 0) { block = 6; continue; }
                case 8:
                    block = 10; continue;
                case 9:
                    i1 = 0;
                    o1 = null;
                case 10:
                    o1 = bridge.Runtime.cast(o1, api.C.Extension.class);
                    if (o1 == null) { block = 12; continue; }
                case 11:
                    mode = ((api.C.Extension) o1).f();
                    if (mode != null) { block = 3; continue; }
                case 12:
                    mode = ((api.I2.ExtensionEditorViewModel) self).y(type);
                    block = 3; continue;
                case 13:
                    mode = api.e7.NoWhenBranchMatchedException.$allocate();
                    ((api.e7.NoWhenBranchMatchedException) mode).$init();
                    throw (Throwable) mode;
                case 14:
                    return o0;
            }
        }
    }
}
