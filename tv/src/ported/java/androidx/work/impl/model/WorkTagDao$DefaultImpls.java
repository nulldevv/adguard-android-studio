package androidx.work.impl.model;

/** WorkTagDao.kt */
public final class WorkTagDao$DefaultImpls {
    private WorkTagDao$DefaultImpls() {}

    public static void insertTags(androidx.work.impl.model.WorkTagDao workTagDao, String id, java.util.Set tags) {
        kotlin.jvm.internal.p.f((Object) id, "id");
        kotlin.jvm.internal.p.f((Object) tags, "tags");
        androidx.work.impl.model.WorkTagDao.access$insertTags$jd(workTagDao, id, tags);
    }
}
