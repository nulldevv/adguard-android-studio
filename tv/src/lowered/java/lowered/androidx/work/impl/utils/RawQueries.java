package lowered.androidx.work.impl.utils;

/** RawQueries.kt (androidx.work.impl.utils.RawQueries) */
public final class RawQueries {

    /** bindings(Ljava/lang/StringBuilder;I)V */
    public static void bindings(Object builder, int count) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null, oA1 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (count > 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(count);
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (i1 >= count) { block = 5; continue; }
                case 4:
                    o2 = "?";
                    ((api.java.util.ArrayList) o0).add(o2);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    i7 = 62;
                    i8 = 0;
                    o8 = null;
                    o1 = ",";
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    oA1 = api.n6.q.v0(o0, o1, o2, o3, i4, o5, o6, i7, o8);
                    ((api.java.lang.StringBuilder) builder).append(oA1);
                    return;
            }
        }
    }

    /** toRawQuery(Landroidx/work/WorkQuery;)Landroidx/sqlite/db/SupportSQLiteQuery; */
    public static Object toRawQuery(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i5 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    o2 = "SELECT * FROM workspec";
                    ((api.java.lang.StringBuilder) o1).$init$2(o2);
                    o2 = ((api.androidx.work.WorkQuery) arg1).getStates();
                    o3 = "states";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    i2 = ((api.java.util.Collection) o2).isEmpty();
                    i2 = i2 ^ 1;
                    o4 = ")";
                    i5 = 10;
                    o6 = " AND";
                    o7 = " WHERE";
                    if (i2 == 0) { block = 5; continue; }
                case 1:
                    o2 = ((api.androidx.work.WorkQuery) arg1).getStates();
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i8 = api.n6.q.x(o2, i5);
                    ((api.java.util.ArrayList) o3).$init(i8);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 2:
                    i8 = ((api.java.util.Iterator) o2).hasNext();
                    if (i8 == 0) { block = 4; continue; }
                case 3:
                    o8 = ((api.java.util.Iterator) o2).next();
                    o8 = bridge.Runtime.cast(o8, api.androidx.work.WorkInfo$State.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o8);
                    i8 = api.androidx.work.impl.model.WorkTypeConverters.stateToInt(o8);
                    o8 = api.java.lang.Integer.valueOf(i8);
                    ((api.java.util.Collection) o3).add(o8);
                    block = 2; continue;
                case 4:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    o7 = " state IN (";
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    i2 = ((api.java.util.List) o3).size();
                    api.androidx.work.impl.utils.RawQueries.bindings(o1, i2);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.util.List) o0).addAll(o3);
                    o7 = o6;
                case 5:
                    o2 = ((api.androidx.work.WorkQuery) arg1).getIds();
                    o3 = "ids";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    i2 = ((api.java.util.Collection) o2).isEmpty();
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 10; continue; }
                case 6:
                    o2 = ((api.androidx.work.WorkQuery) arg1).getIds();
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    o3 = api.java.util.ArrayList.$allocate();
                    i5 = api.n6.q.x(o2, i5);
                    ((api.java.util.ArrayList) o3).$init(i5);
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 7:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 9; continue; }
                case 8:
                    o5 = ((api.java.util.Iterator) o2).next();
                    o5 = bridge.Runtime.cast(o5, api.java.util.UUID.class);
                    o5 = ((api.java.util.UUID) o5).$toString();
                    ((api.java.util.Collection) o3).add(o5);
                    block = 7; continue;
                case 9:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    o5 = " id IN (";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.work.WorkQuery) arg1).getIds();
                    i2 = ((api.java.util.List) o2).size();
                    api.androidx.work.impl.utils.RawQueries.bindings(o1, i2);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    ((api.java.util.List) o0).addAll(o3);
                    o7 = o6;
                case 10:
                    o2 = ((api.androidx.work.WorkQuery) arg1).getTags();
                    o3 = "tags";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    i2 = ((api.java.util.Collection) o2).isEmpty();
                    i2 = i2 ^ 1;
                    o4 = "))";
                    if (i2 == 0) { block = 12; continue; }
                case 11:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o7);
                    o5 = " id IN (SELECT work_spec_id FROM worktag WHERE tag IN (";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.work.WorkQuery) arg1).getTags();
                    i2 = ((api.java.util.List) o2).size();
                    api.androidx.work.impl.utils.RawQueries.bindings(o1, i2);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    o2 = ((api.androidx.work.WorkQuery) arg1).getTags();
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    ((api.java.util.List) o0).addAll(o2);
                    block = 13; continue;
                case 12:
                    o6 = o7;
                case 13:
                    o2 = ((api.androidx.work.WorkQuery) arg1).getUniqueWorkNames();
                    o3 = "uniqueWorkNames";
                    api.kotlin.jvm.internal.Intrinsics.e(o2, o3);
                    i2 = ((api.java.util.Collection) o2).isEmpty();
                    i2 = i2 ^ 1;
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o6);
                    o5 = " id IN (SELECT work_spec_id FROM workname WHERE name IN (";
                    ((api.java.lang.StringBuilder) o2).append(o5);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.androidx.work.WorkQuery) arg1).getUniqueWorkNames();
                    i2 = ((api.java.util.List) o2).size();
                    api.androidx.work.impl.utils.RawQueries.bindings(o1, i2);
                    ((api.java.lang.StringBuilder) o1).append(o4);
                    arg1 = ((api.androidx.work.WorkQuery) arg1).getUniqueWorkNames();
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o3);
                    ((api.java.util.List) o0).addAll(arg1);
                case 15:
                    arg1 = ";";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = api.androidx.sqlite.db.SimpleSQLiteQuery.$allocate();
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    o2 = "builder.toString()";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    i2 = 0;
                    o2 = null;
                    o2 = new api.java.lang.Object[i2];
                    o0 = ((api.java.util.Collection) o0).toArray(o2);
                    ((api.androidx.sqlite.db.SimpleSQLiteQuery) arg1).$init(o1, o0);
                    return arg1;
            }
        }
    }
}
