package lowered.ch.qos.logback.classic.db.names;

/** ch.qos.logback.classic.db.names.TableName */
public final class TableName {
    /** [Lch/qos/logback/classic/db/names/TableName; */
    public static Object[] $VALUES;
    /** Lch/qos/logback/classic/db/names/TableName; */
    public static Object LOGGING_EVENT;
    /** Lch/qos/logback/classic/db/names/TableName; */
    public static Object LOGGING_EVENT_EXCEPTION;
    /** Lch/qos/logback/classic/db/names/TableName; */
    public static Object LOGGING_EVENT_PROPERTY;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.ch.qos.logback.classic.db.names.TableName.$allocate();
        o1 = "LOGGING_EVENT";
        i2 = 0;
        o2 = null;
        ((api.ch.qos.logback.classic.db.names.TableName) o0).$init(o1, i2);
        api.ch.qos.logback.classic.db.names.TableName.LOGGING_EVENT = o0;
        o1 = api.ch.qos.logback.classic.db.names.TableName.$allocate();
        o2 = "LOGGING_EVENT_PROPERTY";
        i3 = 1;
        ((api.ch.qos.logback.classic.db.names.TableName) o1).$init(o2, i3);
        api.ch.qos.logback.classic.db.names.TableName.LOGGING_EVENT_PROPERTY = o1;
        o2 = api.ch.qos.logback.classic.db.names.TableName.$allocate();
        o3 = "LOGGING_EVENT_EXCEPTION";
        i4 = 2;
        ((api.ch.qos.logback.classic.db.names.TableName) o2).$init(o3, i4);
        api.ch.qos.logback.classic.db.names.TableName.LOGGING_EVENT_EXCEPTION = o2;
        o0 = new api.ch.qos.logback.classic.db.names.TableName[] {(api.ch.qos.logback.classic.db.names.TableName) o0, (api.ch.qos.logback.classic.db.names.TableName) o1, (api.ch.qos.logback.classic.db.names.TableName) o2};
        api.ch.qos.logback.classic.db.names.TableName.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Lch/qos/logback/classic/db/names/TableName; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.classic.db.names.TableName.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.ch.qos.logback.classic.db.names.TableName.class);
        return arg1;
    }

    /** values()[Lch/qos/logback/classic/db/names/TableName; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.ch.qos.logback.classic.db.names.TableName.$VALUES;
        o0 = ((api.arrays.api_ch_qos_logback_classic_db_names_TableName$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.ch.qos.logback.classic.db.names.TableName[].class);
        return o0;
    }
}
