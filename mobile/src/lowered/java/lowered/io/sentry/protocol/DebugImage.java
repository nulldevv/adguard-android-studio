package lowered.io.sentry.protocol;

/** DebugImage.java (io.sentry.protocol.DebugImage) */
public final class DebugImage {
    public static final String JVM = "jvm";
    public static final String PROGUARD = "proguard";
    public String arch;
    public String codeFile;
    public String codeId;
    public String debugFile;
    public String debugId;
    public String imageAddr;
    /** Ljava/lang/Long; */
    public Object imageSize;
    public String type;
    /** Ljava/util/Map; */
    public Object unknown;
    public String uuid;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** access$002(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$002(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) arg1).uuid = arg2;
        return arg2;
    }

    /** access$102(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$102(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) arg1).type = arg2;
        return arg2;
    }

    /** access$202(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$202(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) arg1).debugId = arg2;
        return arg2;
    }

    /** access$302(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$302(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) arg1).debugFile = arg2;
        return arg2;
    }

    /** access$402(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$402(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) arg1).codeId = arg2;
        return arg2;
    }

    /** access$502(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$502(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) arg1).codeFile = arg2;
        return arg2;
    }

    /** access$602(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$602(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) arg1).imageAddr = arg2;
        return arg2;
    }

    /** access$702(Lio/sentry/protocol/DebugImage;Ljava/lang/Long;)Ljava/lang/Long; */
    public static Object access$702(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) arg1).imageSize = arg2;
        return arg2;
    }

    /** access$802(Lio/sentry/protocol/DebugImage;Ljava/lang/String;)Ljava/lang/String; */
    public static Object access$802(Object arg1, Object arg2) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) arg1).arch = arg2;
        return arg2;
    }

    /** getArch()Ljava/lang/String; */
    public static Object getArch(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.DebugImage) self).arch;
        return o0;
    }

    /** getCodeFile()Ljava/lang/String; */
    public static Object getCodeFile(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.DebugImage) self).codeFile;
        return o0;
    }

    /** getCodeId()Ljava/lang/String; */
    public static Object getCodeId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.DebugImage) self).codeId;
        return o0;
    }

    /** getDebugFile()Ljava/lang/String; */
    public static Object getDebugFile(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.DebugImage) self).debugFile;
        return o0;
    }

    /** getDebugId()Ljava/lang/String; */
    public static Object getDebugId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.DebugImage) self).debugId;
        return o0;
    }

    /** getImageAddr()Ljava/lang/String; */
    public static Object getImageAddr(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.DebugImage) self).imageAddr;
        return o0;
    }

    /** getImageSize()Ljava/lang/Long; */
    public static Object getImageSize(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.DebugImage) self).imageSize;
        return o0;
    }

    /** getType()Ljava/lang/String; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.DebugImage) self).type;
        return o0;
    }

    /** getUnknown()Ljava/util/Map; */
    public static Object getUnknown(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.DebugImage) self).unknown;
        return o0;
    }

    /** getUuid()Ljava/lang/String; */
    public static Object getUuid(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.io.sentry.protocol.DebugImage) self).uuid;
        return o0;
    }

    /** serialize(Lio/sentry/N0;Lio/sentry/ILogger;)V */
    public static void serialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.io.sentry.ObjectWriter) arg1).m();
                    o0 = ((api.io.sentry.protocol.DebugImage) self).uuid;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = "uuid";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.DebugImage) self).uuid;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 2:
                    o0 = ((api.io.sentry.protocol.DebugImage) self).type;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = "type";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.DebugImage) self).type;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 4:
                    o0 = ((api.io.sentry.protocol.DebugImage) self).debugId;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    o0 = "debug_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.DebugImage) self).debugId;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 6:
                    o0 = ((api.io.sentry.protocol.DebugImage) self).debugFile;
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o0 = "debug_file";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.DebugImage) self).debugFile;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 8:
                    o0 = ((api.io.sentry.protocol.DebugImage) self).codeId;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = "code_id";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.DebugImage) self).codeId;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 10:
                    o0 = ((api.io.sentry.protocol.DebugImage) self).codeFile;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    o0 = "code_file";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.DebugImage) self).codeFile;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 12:
                    o0 = ((api.io.sentry.protocol.DebugImage) self).imageAddr;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    o0 = "image_addr";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.DebugImage) self).imageAddr;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 14:
                    o0 = ((api.io.sentry.protocol.DebugImage) self).imageSize;
                    if (o0 == null) { block = 16; continue; }
                case 15:
                    o0 = "image_size";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.DebugImage) self).imageSize;
                    ((api.io.sentry.ObjectWriter) o0).f(o1);
                case 16:
                    o0 = ((api.io.sentry.protocol.DebugImage) self).arch;
                    if (o0 == null) { block = 18; continue; }
                case 17:
                    o0 = "arch";
                    o0 = ((api.io.sentry.ObjectWriter) arg1).n(o0);
                    o1 = ((api.io.sentry.protocol.DebugImage) self).arch;
                    ((api.io.sentry.ObjectWriter) o0).c(o1);
                case 18:
                    o0 = ((api.io.sentry.protocol.DebugImage) self).unknown;
                    if (o0 == null) { block = 22; continue; }
                case 19:
                    o0 = ((api.java.util.Map) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 20:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    o2 = ((api.io.sentry.protocol.DebugImage) self).unknown;
                    o2 = ((api.java.util.Map) o2).get(o1);
                    o1 = ((api.io.sentry.ObjectWriter) arg1).n(o1);
                    ((api.io.sentry.ObjectWriter) o1).g(arg2, o2);
                    block = 20; continue;
                case 22:
                    ((api.io.sentry.ObjectWriter) arg1).k();
                    return;
            }
        }
    }

    /** setArch(Ljava/lang/String;)V */
    public static void setArch(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) self).arch = arg1;
        return;
    }

    /** setCodeFile(Ljava/lang/String;)V */
    public static void setCodeFile(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) self).codeFile = arg1;
        return;
    }

    /** setCodeId(Ljava/lang/String;)V */
    public static void setCodeId(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) self).codeId = arg1;
        return;
    }

    /** setDebugFile(Ljava/lang/String;)V */
    public static void setDebugFile(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) self).debugFile = arg1;
        return;
    }

    /** setDebugId(Ljava/lang/String;)V */
    public static void setDebugId(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) self).debugId = arg1;
        return;
    }

    /** setImageAddr(Ljava/lang/String;)V */
    public static void setImageAddr(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) self).imageAddr = arg1;
        return;
    }

    /** setImageSize(J)V */
    public static void setImageSize(Object self, long arg1) throws Throwable {
        Object oA1 = null;
        oA1 = api.java.lang.Long.valueOf(arg1);
        ((api.io.sentry.protocol.DebugImage) self).imageSize = oA1;
        return;
    }

    /** setImageSize(Ljava/lang/Long;)V */
    public static void setImageSize$2(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) self).imageSize = arg1;
        return;
    }

    /** setType(Ljava/lang/String;)V */
    public static void setType(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) self).type = arg1;
        return;
    }

    /** setUnknown(Ljava/util/Map;)V */
    public static void setUnknown(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) self).unknown = arg1;
        return;
    }

    /** setUuid(Ljava/lang/String;)V */
    public static void setUuid(Object self, Object arg1) throws Throwable {
        ((api.io.sentry.protocol.DebugImage) self).uuid = arg1;
        return;
    }
}
