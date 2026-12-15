package lowered.androidx.work.impl.workers;

/** DiagnosticsWorker.kt (androidx.work.impl.workers.DiagnosticsWorkerKt) */
public final class DiagnosticsWorkerKt {
    public static String TAG;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "DiagnosticsWrkr";
        o0 = api.androidx.work.Logger.tagWithPrefix(o0);
        o1 = "tagWithPrefix(\"DiagnosticsWrkr\")";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        api.androidx.work.impl.workers.DiagnosticsWorkerKt.TAG = o0;
        return;
    }

    /** access$getTAG$p()Ljava/lang/String; */
    public static Object access$getTAG$p() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.workers.DiagnosticsWorkerKt.TAG;
        return o0;
    }

    /** access$workSpecRows(Landroidx/work/impl/model/WorkNameDao;Landroidx/work/impl/model/WorkTagDao;Landroidx/work/impl/model/SystemIdInfoDao;Ljava/util/List;)Ljava/lang/String; */
    public static Object access$workSpecRows(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = api.androidx.work.impl.workers.DiagnosticsWorkerKt.workSpecRows(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** workSpecRow(Landroidx/work/impl/model/WorkSpec;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Ljava/lang/String; */
    public static Object workSpecRow(Object workSpec, Object name, Object systemId, Object tags) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA0 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        i1 = 10;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ((api.androidx.work.impl.model.WorkSpec) workSpec).id;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = "\t ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o2 = ((api.androidx.work.impl.model.WorkSpec) workSpec).workerClassName;
        ((api.java.lang.StringBuilder) o0).append(o2);
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(systemId);
        ((api.java.lang.StringBuilder) o0).append(o1);
        workSpec = ((api.androidx.work.impl.model.WorkSpec) workSpec).state;
        workSpec = ((api.java.lang.Enum) workSpec).name();
        ((api.java.lang.StringBuilder) o0).append(workSpec);
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(name);
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(tags);
        iA0 = 9;
        ((api.java.lang.StringBuilder) o0).append$2(iA0);
        workSpec = ((api.java.lang.StringBuilder) o0).$toString();
        return workSpec;
    }

    /** workSpecRows(Landroidx/work/impl/model/WorkNameDao;Landroidx/work/impl/model/WorkTagDao;Landroidx/work/impl/model/SystemIdInfoDao;Ljava/util/List;)Ljava/lang/String; */
    public static Object workSpecRows(Object workNameDao, Object workTagDao, Object systemIdInfoDao, Object workSpecs) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o17 = null;
        int i2 = 0, i3 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "\n Id \t Class Name\t ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "Job Id";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "\t State\t Unique Name\t Tags\t";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.lang.Iterable) workSpecs).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.work.impl.model.WorkSpec.class);
                    o3 = api.androidx.work.impl.model.WorkSpecKt.generationalId(o2);
                    o4 = systemIdInfoDao;
                    o3 = ((api.androidx.work.impl.model.SystemIdInfoDao) o4).getSystemIdInfo(o3);
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    i3 = ((api.androidx.work.impl.model.SystemIdInfo) o3).systemId;
                    o3 = api.java.lang.Integer.valueOf(i3);
                    block = 5; continue;
                case 4:
                    i3 = 0;
                    o3 = null;
                case 5:
                    o5 = ((api.androidx.work.impl.model.WorkSpec) o2).id;
                    o6 = workNameDao;
                    o7 = ((api.androidx.work.impl.model.WorkNameDao) o6).getNamesForWorkSpecId(o5);
                    i14 = 62;
                    i15 = 0;
                    o15 = null;
                    o8 = ",";
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i13 = 0;
                    o13 = null;
                    o5 = api.n6.q.v0(o7, o8, o9, o10, i11, o12, o13, i14, o15);
                    o7 = ((api.androidx.work.impl.model.WorkSpec) o2).id;
                    o8 = workTagDao;
                    o9 = ((api.androidx.work.impl.model.WorkTagDao) o8).getTagsForWorkSpecId(o7);
                    i16 = 62;
                    i17 = 0;
                    o17 = null;
                    o10 = ",";
                    i11 = 0;
                    o11 = null;
                    i13 = 0;
                    o13 = null;
                    i14 = 0;
                    o14 = null;
                    o7 = api.n6.q.v0(o9, o10, o11, o12, i13, o14, o15, i16, o17);
                    o2 = api.androidx.work.impl.workers.DiagnosticsWorkerKt.workSpecRow(o2, o5, o3, o7);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    block = 1; continue;
                case 6:
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    o1 = "StringBuilder().apply(builderAction).toString()";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    return o0;
            }
        }
    }
}
