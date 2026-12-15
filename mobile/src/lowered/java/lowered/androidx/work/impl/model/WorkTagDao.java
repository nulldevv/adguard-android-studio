package lowered.androidx.work.impl.model;

/** WorkTagDao.kt (androidx.work.impl.model.WorkTagDao) */
public abstract class WorkTagDao {

    /** deleteByWorkSpecId(Ljava/lang/String;)V */
    public abstract void deleteByWorkSpecId(String id);

    /** getTagsForWorkSpecId(Ljava/lang/String;)Ljava/util/List; */
    public abstract Object getTagsForWorkSpecId(String id);

    /** getWorkSpecIdsWithTag(Ljava/lang/String;)Ljava/util/List; */
    public abstract Object getWorkSpecIdsWithTag(String tag);

    /** insert(Landroidx/work/impl/model/WorkTag;)V */
    public abstract void insert(Object workTag);

    /** access$insertTags$jd(Landroidx/work/impl/model/WorkTagDao;Ljava/lang/String;Ljava/util/Set;)V */
    public static void access$insertTags$jd(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.work.impl.model.WorkTagDao) arg1).insertTags2(arg2, arg3);
        return;
    }

    /** insertTags(Ljava/lang/String;Ljava/util/Set;)V */
    public static void insertTags(Object self, Object id, Object tags) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "id";
                    api.kotlin.jvm.internal.Intrinsics.g(id, o0);
                    o0 = "tags";
                    api.kotlin.jvm.internal.Intrinsics.g(tags, o0);
                    tags = ((api.java.lang.Iterable) tags).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) tags).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) tags).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = api.androidx.work.impl.model.WorkTag.$allocate();
                    ((api.androidx.work.impl.model.WorkTag) o1).$init(o0, id);
                    ((api.androidx.work.impl.model.WorkTagDao) self).insert(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
