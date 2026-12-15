package lowered.C;

/** Extension.kt (C.a$a) */
public final class Extension$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.C.Extension$a) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.C.Extension$a) self).c(arg1);
        return arg1;
    }

    /** b(LX3/c;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;J)LC/a; */
    public static Object b(Object self, Object jsonSerializer, Object url, int enabled, Object source, Object metaInJson, long lastTimeDownloaded) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null;
        int i2 = 0;
        long l6 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = jsonSerializer;
                    o4 = metaInJson;
                    o1 = "jsonSerializer";
                    api.kotlin.jvm.internal.Intrinsics.g(jsonSerializer, o1);
                    o1 = "source";
                    o3 = source;
                    api.kotlin.jvm.internal.Intrinsics.g(source, o1);
                    o1 = "metaInJson";
                    api.kotlin.jvm.internal.Intrinsics.g(metaInJson, o1);
                    o1 = api.C.Extension.a();
                    i2 = 0;
                    o2 = null;
                case 1:
                    try {
                        o5 = api.C.ExtensionMeta.u;
                        o0 = ((api.X3.JsonSerializer) jsonSerializer).b(metaInJson, o5);
                        o0 = bridge.Runtime.cast(o0, api.C.ExtensionMeta.class);
                        if (o0 == null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        o5 = o0;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o0 = api.java.lang.IllegalArgumentException.$allocate();
                        o5 = "Invalid ExtensionMeta JSON";
                        ((api.java.lang.IllegalArgumentException) o0).$init(o5);
                        throw (Throwable) o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    o0 = caughtError;
                    o5 = "The error occurred while analyzing userscript meta";
                    ((api.C3.Logger) o1).error(o5, o0);
                    o5 = o2;
                case 5:
                    if (o5 == null) { block = 9; continue; }
                case 6:
                    o0 = ((api.C.ExtensionMeta) o5).isStyle();
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    o0 = api.java.lang.Boolean.FALSE;
                case 8:
                    ((api.C.ExtensionMeta) o5).setIsStyle(o0);
                    o8 = api.C.Extension.$allocate();
                    o0 = o8;
                    o1 = url;
                    i2 = enabled;
                    o3 = source;
                    o4 = metaInJson;
                    l6 = lastTimeDownloaded;
                    ((api.C.Extension) o0).$init(o1, i2, o3, o4, o5, l6);
                    return o8;
                case 9:
                    return o2;
            }
        }
    }

    /** c(Lc4/a;)LC/a; */
    public static Object c(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i3 = 0;
        long l0 = 0L, l7 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "url";
                    o2 = ((api.c4.DeserializedJsonView) view).p(o0);
                    o0 = "enabled";
                    o0 = ((api.c4.DeserializedJsonView) view).g(o0);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                case 2:
                    i3 = i0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 2; continue;
                case 4:
                    o0 = "source";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    o1 = "";
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o4 = o1;
                    block = 7; continue;
                case 6:
                    o4 = o0;
                case 7:
                    o0 = "metaInJson";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o5 = o1;
                    block = 10; continue;
                case 9:
                    o5 = o0;
                case 10:
                    o0 = "lastTimeDownloaded";
                    o0 = ((api.c4.DeserializedJsonView) view).a(o0);
                    if (o0 == null) { block = 13; continue; }
                case 11:
                    l0 = ((api.java.lang.Long) o0).longValue();
                case 12:
                    l7 = l0;
                    block = 14; continue;
                case 13:
                    l0 = 0L;
                    block = 12; continue;
                case 14:
                    o0 = "meta";
                    o1 = api.C.ExtensionMeta.u;
                    view = ((api.c4.DeserializedJsonView) view).q(o0, o1);
                    api.kotlin.jvm.internal.Intrinsics.d(view);
                    o6 = view;
                    o6 = bridge.Runtime.cast(o6, api.C.ExtensionMeta.class);
                    view = api.C.Extension.$allocate();
                    o1 = view;
                    ((api.C.Extension) o1).$init(o2, i3, o4, o5, o6, l7);
                    return view;
            }
        }
    }
}
