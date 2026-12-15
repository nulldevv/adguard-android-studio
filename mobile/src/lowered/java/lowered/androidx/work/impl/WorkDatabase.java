package lowered.androidx.work.impl;

/** WorkDatabase.kt (androidx.work.impl.WorkDatabase) */
public abstract class WorkDatabase {
    /** Landroidx/work/impl/WorkDatabase$Companion; */
    public static Object Companion;

    /** dependencyDao()Landroidx/work/impl/model/DependencyDao; */
    public abstract Object dependencyDao();

    /** preferenceDao()Landroidx/work/impl/model/PreferenceDao; */
    public abstract Object preferenceDao();

    /** rawWorkInfoDao()Landroidx/work/impl/model/RawWorkInfoDao; */
    public abstract Object rawWorkInfoDao();

    /** systemIdInfoDao()Landroidx/work/impl/model/SystemIdInfoDao; */
    public abstract Object systemIdInfoDao();

    /** workNameDao()Landroidx/work/impl/model/WorkNameDao; */
    public abstract Object workNameDao();

    /** workProgressDao()Landroidx/work/impl/model/WorkProgressDao; */
    public abstract Object workProgressDao();

    /** workSpecDao()Landroidx/work/impl/model/WorkSpecDao; */
    public abstract Object workSpecDao();

    /** workTagDao()Landroidx/work/impl/model/WorkTagDao; */
    public abstract Object workTagDao();

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.androidx.work.impl.WorkDatabase$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.work.impl.WorkDatabase$Companion) o0).$init(o1);
        api.androidx.work.impl.WorkDatabase.Companion = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.androidx.room.RoomDatabase) self).$init();
        return;
    }

    /** create(Landroid/content/Context;Ljava/util/concurrent/Executor;Landroidx/work/Clock;Z)Landroidx/work/impl/WorkDatabase; */
    public static Object create(Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.WorkDatabase.Companion;
        arg1 = ((api.androidx.work.impl.WorkDatabase$Companion) o0).create(arg1, arg2, arg3, arg4);
        return arg1;
    }
}
