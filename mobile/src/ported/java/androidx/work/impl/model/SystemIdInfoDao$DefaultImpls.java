package androidx.work.impl.model;

/** SystemIdInfoDao.kt */
public final class SystemIdInfoDao$DefaultImpls {
    private SystemIdInfoDao$DefaultImpls() {}

    public static androidx.work.impl.model.SystemIdInfo getSystemIdInfo(androidx.work.impl.model.SystemIdInfoDao systemIdInfoDao, androidx.work.impl.model.WorkGenerationalId id) {
        kotlin.jvm.internal.p.g((Object) id, "id");
        return androidx.work.impl.model.SystemIdInfoDao.access$getSystemIdInfo$jd(systemIdInfoDao, id);
    }

    public static void removeSystemIdInfo(androidx.work.impl.model.SystemIdInfoDao systemIdInfoDao, androidx.work.impl.model.WorkGenerationalId id) {
        kotlin.jvm.internal.p.g((Object) id, "id");
        androidx.work.impl.model.SystemIdInfoDao.access$removeSystemIdInfo$jd(systemIdInfoDao, id);
    }
}
