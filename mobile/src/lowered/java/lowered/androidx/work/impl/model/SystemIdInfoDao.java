package lowered.androidx.work.impl.model;

/** SystemIdInfoDao.kt (androidx.work.impl.model.SystemIdInfoDao) */
public abstract class SystemIdInfoDao {

    /** getSystemIdInfo(Ljava/lang/String;I)Landroidx/work/impl/model/SystemIdInfo; */
    public abstract Object getSystemIdInfo2(String workSpecId, int generation);

    /** getWorkSpecIds()Ljava/util/List; */
    public abstract Object getWorkSpecIds();

    /** insertSystemIdInfo(Landroidx/work/impl/model/SystemIdInfo;)V */
    public abstract void insertSystemIdInfo(Object systemIdInfo);

    /** removeSystemIdInfo(Ljava/lang/String;)V */
    public abstract void removeSystemIdInfo2(String workSpecId);

    /** removeSystemIdInfo(Ljava/lang/String;I)V */
    public abstract void removeSystemIdInfo3(String workSpecId, int generation);

    /** access$getSystemIdInfo$jd(Landroidx/work/impl/model/SystemIdInfoDao;Landroidx/work/impl/model/WorkGenerationalId;)Landroidx/work/impl/model/SystemIdInfo; */
    public static Object access$getSystemIdInfo$jd(Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.androidx.work.impl.model.SystemIdInfoDao) arg1).getSystemIdInfo2(arg2);
        return arg1;
    }

    /** access$removeSystemIdInfo$jd(Landroidx/work/impl/model/SystemIdInfoDao;Landroidx/work/impl/model/WorkGenerationalId;)V */
    public static void access$removeSystemIdInfo$jd(Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.impl.model.SystemIdInfoDao) arg1).removeSystemIdInfo2(arg2);
        return;
    }

    /** getSystemIdInfo(Landroidx/work/impl/model/WorkGenerationalId;)Landroidx/work/impl/model/SystemIdInfo; */
    public static Object getSystemIdInfo(Object self, Object id) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.g(id, o0);
        o0 = ((api.androidx.work.impl.model.WorkGenerationalId) id).getWorkSpecId();
        iA1 = ((api.androidx.work.impl.model.WorkGenerationalId) id).getGeneration();
        id = ((api.androidx.work.impl.model.SystemIdInfoDao) self).getSystemIdInfo(o0, iA1);
        return id;
    }

    /** removeSystemIdInfo(Landroidx/work/impl/model/WorkGenerationalId;)V */
    public static void removeSystemIdInfo(Object self, Object id) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "id";
        api.kotlin.jvm.internal.Intrinsics.g(id, o0);
        o0 = ((api.androidx.work.impl.model.WorkGenerationalId) id).getWorkSpecId();
        iA1 = ((api.androidx.work.impl.model.WorkGenerationalId) id).getGeneration();
        ((api.androidx.work.impl.model.SystemIdInfoDao) self).removeSystemIdInfo(o0, iA1);
        return;
    }
}
