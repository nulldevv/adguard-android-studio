package lowered.androidx.work.impl.model;

/** androidx.work.impl.model.SystemIdInfoDao */
public abstract class SystemIdInfoDao {

    /** getSystemIdInfo(Ljava/lang/String;I)Landroidx/work/impl/model/SystemIdInfo; */
    public abstract Object getSystemIdInfo$(String arg1, int arg2);

    /** getWorkSpecIds()Ljava/util/List; */
    public abstract Object getWorkSpecIds();

    /** insertSystemIdInfo(Landroidx/work/impl/model/SystemIdInfo;)V */
    public abstract void insertSystemIdInfo(Object arg1);

    /** removeSystemIdInfo(Ljava/lang/String;)V */
    public abstract void removeSystemIdInfo$(String arg1);

    /** removeSystemIdInfo(Ljava/lang/String;I)V */
    public abstract void removeSystemIdInfo$$(String arg1, int arg2);

    /** access$getSystemIdInfo$jd(Landroidx/work/impl/model/SystemIdInfoDao;Landroidx/work/impl/model/WorkGenerationalId;)Landroidx/work/impl/model/SystemIdInfo; */
    public static Object access$getSystemIdInfo$jd(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao) arg1).$parent$getSystemIdInfo(arg2);
        return arg1;
    }

    /** access$removeSystemIdInfo$jd(Landroidx/work/impl/model/SystemIdInfoDao;Landroidx/work/impl/model/WorkGenerationalId;)V */
    public static void access$removeSystemIdInfo$jd(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.SystemIdInfoDao) arg1).$parent$removeSystemIdInfo(arg2);
        return;
    }

    /** getSystemIdInfo(Landroidx/work/impl/model/WorkGenerationalId;)Landroidx/work/impl/model/SystemIdInfo; */
    public static Object getSystemIdInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "id";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.work.impl.model.WorkGenerationalId) arg1).getWorkSpecId();
        iA1 = ((api.androidx.work.impl.model.WorkGenerationalId) arg1).getGeneration();
        arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao) self).getSystemIdInfo(o0, iA1);
        return arg1;
    }

    /** removeSystemIdInfo(Landroidx/work/impl/model/WorkGenerationalId;)V */
    public static void removeSystemIdInfo(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "id";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = ((api.androidx.work.impl.model.WorkGenerationalId) arg1).getWorkSpecId();
        iA1 = ((api.androidx.work.impl.model.WorkGenerationalId) arg1).getGeneration();
        ((api.androidx.work.impl.model.SystemIdInfoDao) self).removeSystemIdInfo(o0, iA1);
        return;
    }
}
