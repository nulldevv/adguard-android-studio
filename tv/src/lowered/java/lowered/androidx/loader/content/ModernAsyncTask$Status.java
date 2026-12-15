package lowered.androidx.loader.content;

/** ModernAsyncTask.java (androidx.loader.content.ModernAsyncTask$Status) */
public final class ModernAsyncTask$Status {
    /** [Landroidx/loader/content/ModernAsyncTask$Status; */
    public static Object[] $VALUES;
    /** Landroidx/loader/content/ModernAsyncTask$Status; */
    public static Object FINISHED;
    /** Landroidx/loader/content/ModernAsyncTask$Status; */
    public static Object PENDING;
    /** Landroidx/loader/content/ModernAsyncTask$Status; */
    public static Object RUNNING;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        o0 = api.androidx.loader.content.ModernAsyncTask$Status.$allocate();
        o1 = "PENDING";
        i2 = 0;
        o2 = null;
        ((api.androidx.loader.content.ModernAsyncTask$Status) o0).$init(o1, i2);
        api.androidx.loader.content.ModernAsyncTask$Status.PENDING = o0;
        o1 = api.androidx.loader.content.ModernAsyncTask$Status.$allocate();
        o2 = "RUNNING";
        i3 = 1;
        ((api.androidx.loader.content.ModernAsyncTask$Status) o1).$init(o2, i3);
        api.androidx.loader.content.ModernAsyncTask$Status.RUNNING = o1;
        o2 = api.androidx.loader.content.ModernAsyncTask$Status.$allocate();
        o3 = "FINISHED";
        i4 = 2;
        ((api.androidx.loader.content.ModernAsyncTask$Status) o2).$init(o3, i4);
        api.androidx.loader.content.ModernAsyncTask$Status.FINISHED = o2;
        o0 = new api.androidx.loader.content.ModernAsyncTask$Status[] {(api.androidx.loader.content.ModernAsyncTask$Status) o0, (api.androidx.loader.content.ModernAsyncTask$Status) o1, (api.androidx.loader.content.ModernAsyncTask$Status) o2};
        api.androidx.loader.content.ModernAsyncTask$Status.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/loader/content/ModernAsyncTask$Status; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.loader.content.ModernAsyncTask$Status.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.loader.content.ModernAsyncTask$Status.class);
        return arg1;
    }

    /** values()[Landroidx/loader/content/ModernAsyncTask$Status; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.loader.content.ModernAsyncTask$Status.$VALUES;
        o0 = ((api.arrays.api_androidx_loader_content_ModernAsyncTask$Status$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.loader.content.ModernAsyncTask$Status[].class);
        return o0;
    }
}
