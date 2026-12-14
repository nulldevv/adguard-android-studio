package lowered.androidx.work.impl.model;

/** androidx.work.impl.model.WorkTagDao */
public abstract class WorkTagDao {

    /** deleteByWorkSpecId(Ljava/lang/String;)V */
    public abstract void deleteByWorkSpecId(String arg1);

    /** getTagsForWorkSpecId(Ljava/lang/String;)Ljava/util/List; */
    public abstract Object getTagsForWorkSpecId(String arg1);

    /** getWorkSpecIdsWithTag(Ljava/lang/String;)Ljava/util/List; */
    public abstract Object getWorkSpecIdsWithTag(String arg1);

    /** insert(Landroidx/work/impl/model/WorkTag;)V */
    public abstract void insert(Object arg1);

    /** access$insertTags$jd(Landroidx/work/impl/model/WorkTagDao;Ljava/lang/String;Ljava/util/Set;)V */
    public static void access$insertTags$jd(Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.androidx.work.impl.model.WorkTagDao) arg1).$parent$insertTags(arg2, arg3);
        return;
    }

    /** insertTags(Ljava/lang/String;Ljava/util/Set;)V */
    public static void insertTags(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "id";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "tags";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i0 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) arg2).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    o1 = api.androidx.work.impl.model.WorkTag.$allocate();
                    ((api.androidx.work.impl.model.WorkTag) o1).$init(o0, arg1);
                    ((api.androidx.work.impl.model.WorkTagDao) self).insert(o1);
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }
}
