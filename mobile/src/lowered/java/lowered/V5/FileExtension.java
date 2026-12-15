package lowered.V5;

/** FileExtension.java (V5.c) */
public final class FileExtension {
    /** [LV5/c; */
    public static Object[] $VALUES;
    /** LV5/c; */
    public static Object JSON;
    /** LV5/c; */
    public static Object ZIP;
    public String extension;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        o0 = api.V5.FileExtension.$allocate();
        i1 = 0;
        o1 = null;
        o2 = ".json";
        o3 = "JSON";
        ((api.V5.FileExtension) o0).$init(o3, i1, o2);
        api.V5.FileExtension.JSON = o0;
        o1 = api.V5.FileExtension.$allocate();
        i2 = 1;
        o3 = ".zip";
        o4 = "ZIP";
        ((api.V5.FileExtension) o1).$init(o4, i2, o3);
        api.V5.FileExtension.ZIP = o1;
        o0 = new api.V5.FileExtension[] {(api.V5.FileExtension) o0, (api.V5.FileExtension) o1};
        api.V5.FileExtension.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;ILjava/lang/String;)V */
    public static void initialize(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        ((api.V5.FileExtension) self).extension = arg3;
        return;
    }

    /** valueOf(Ljava/lang/String;)LV5/c; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.V5.FileExtension.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.V5.FileExtension.class);
        return arg1;
    }

    /** values()[LV5/c; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.V5.FileExtension.$VALUES;
        o0 = ((api.arrays.api_V5_c$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.V5.FileExtension[].class);
        return o0;
    }

    /** tempExtension()Ljava/lang/String; */
    public static Object tempExtension(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ".temp";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.V5.FileExtension) self).extension;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.V5.FileExtension) self).extension;
        return o0;
    }
}
