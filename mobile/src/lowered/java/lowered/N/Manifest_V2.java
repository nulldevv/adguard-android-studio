package lowered.N;

/** Manifest_V2.kt (N.a) */
public final class Manifest_V2 {
    /** Ljava/lang/Integer; */
    public Object e;
    public String version;
    /** Ljava/util/Date; */
    public Object dateExported;
    public String platform;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.N.Manifest_V2) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LN/a; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "id";
                    o0 = ((api.c4.DeserializedJsonView) view).b(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    ((api.N.Manifest_V2) self).e = o0;
                case 2:
                    o0 = "version";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    ((api.N.Manifest_V2) self).version = o0;
                case 4:
                    o0 = "dateExported";
                    o0 = ((api.c4.DeserializedJsonView) view).p(o0);
                    if (o0 == null) { block = 7; continue; }
                case 5:
                    o0 = ((api.N.Manifest_V2) self).g(o0);
                    if (o0 == null) { block = 7; continue; }
                case 6:
                    ((api.N.Manifest_V2) self).dateExported = o0;
                case 7:
                    o0 = "platform";
                    view = ((api.c4.DeserializedJsonView) view).p(o0);
                    if (view == null) { block = 9; continue; }
                case 8:
                    ((api.N.Manifest_V2) self).platform = view;
                case 9:
                    return self;
            }
        }
    }

    /** c()Ljava/util/Date; */
    public static Object getDateExported(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N.Manifest_V2) self).dateExported;
        return o0;
    }

    /** d()Ljava/lang/Integer; */
    public static Object getId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N.Manifest_V2) self).e;
        return o0;
    }

    /** e()Ljava/lang/String; */
    public static Object getPlatform(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N.Manifest_V2) self).platform;
        return o0;
    }

    /** f()Ljava/lang/String; */
    public static Object getVersion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.N.Manifest_V2) self).version;
        return o0;
    }

    /** g(Ljava/lang/String;)Ljava/util/Date; */
    public static Object g(Object self, Object isoDate) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.java.text.SimpleDateFormat.$allocate();
                        o1 = "yyyy-MM-dd\'T\'HH:mm:ssZ";
                        o2 = api.java.util.Locale.US;
                        ((api.java.text.SimpleDateFormat) o0).$init(o1, o2);
                        isoDate = ((api.java.text.DateFormat) o0).parse(isoDate);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    isoDate = null;
                case 3:
                    return isoDate;
            }
        }
    }

    /** h(Ljava/util/Date;)V */
    public static void setDateExported(Object self, Object arg1) throws Throwable {
        ((api.N.Manifest_V2) self).dateExported = arg1;
        return;
    }

    /** i(Ljava/lang/Integer;)V */
    public static void setId(Object self, Object arg1) throws Throwable {
        ((api.N.Manifest_V2) self).e = arg1;
        return;
    }

    /** j(Ljava/lang/String;)V */
    public static void setPlatform(Object self, Object arg1) throws Throwable {
        ((api.N.Manifest_V2) self).platform = arg1;
        return;
    }

    /** k(Ljava/lang/String;)V */
    public static void setVersion(Object self, Object arg1) throws Throwable {
        ((api.N.Manifest_V2) self).version = arg1;
        return;
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = ((api.N.Manifest_V2) self).e;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Number) o0).intValue();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    o1 = "id";
                    ((api.c4.SerializedJsonView) view).j(o1, o0);
                case 2:
                    o0 = ((api.N.Manifest_V2) self).version;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o1 = "version";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 4:
                    o0 = ((api.N.Manifest_V2) self).dateExported;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o1 = api.java.text.SimpleDateFormat.$allocate();
                    o2 = "yyyy-MM-dd\'T\'HH:mm:ssZ";
                    o3 = api.java.util.Locale.US;
                    ((api.java.text.SimpleDateFormat) o1).$init(o2, o3);
                    o2 = "dateExported";
                    o0 = ((api.java.text.DateFormat) o1).format(o0);
                    ((api.c4.SerializedJsonView) view).e(o2, o0);
                case 6:
                    o0 = ((api.N.Manifest_V2) self).platform;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o1 = "platform";
                    ((api.c4.SerializedJsonView) view).e(o1, o0);
                case 8:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.N.Manifest_V2) self).e;
        o1 = ((api.N.Manifest_V2) self).version;
        o2 = ((api.N.Manifest_V2) self).dateExported;
        o3 = ((api.N.Manifest_V2) self).platform;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "Manifest_V2(id=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append$2(o0);
        o0 = ", version=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o1);
        o0 = ", dateExported=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o2);
        o0 = ", platform=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o3);
        o0 = ")";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
