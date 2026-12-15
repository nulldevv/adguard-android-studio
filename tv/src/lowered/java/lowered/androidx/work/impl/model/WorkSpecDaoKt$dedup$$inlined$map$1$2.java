package lowered.androidx.work.impl.model;

/** Emitters.kt (androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2) */
public final class WorkSpecDaoKt$dedup$$inlined$map$1$2 {
    /** La8/f; */
    public Object $this_unsafeFlow;

    /** <init>(La8/f;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2) self).$this_unsafeFlow = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** emit(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object; */
    public static Object emit(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2$1 ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2$1.class);
                    i1 = ((api.androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2$1) o0).label;
                    i2 = -2147483648;
                    i3 = i1 & i2;
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    i1 = i1 - i2;
                    ((api.androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2$1) o0).label = i1;
                    block = 4; continue;
                case 3:
                    o0 = api.androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2$1.$allocate();
                    ((api.androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2$1) o0).$init(self, arg2);
                case 4:
                    arg2 = ((api.androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2$1) o0).result;
                    o1 = api.s6.b.d();
                    i2 = ((api.androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2$1) o0).label;
                    i3 = 1;
                    if (i2 == 0) { block = 8; continue; }
                case 5:
                    if (i2 != i3) { block = 7; continue; }
                case 6:
                    api.m6.Result$p.b(arg2);
                    block = 13; continue;
                case 7:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "call to \'resume\' before \'invoke\' with coroutine";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 8:
                    api.m6.Result$p.b(arg2);
                    arg2 = ((api.androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2) self).$this_unsafeFlow;
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    o2 = api.java.util.ArrayList.$allocate();
                    i4 = 10;
                    i4 = api.n6.q.x(arg1, i4);
                    ((api.java.util.ArrayList) o2).$init(i4);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 9:
                    i4 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i4 == 0) { block = 11; continue; }
                case 10:
                    o4 = ((api.java.util.Iterator) arg1).next();
                    o4 = bridge.Runtime.cast(o4, api.androidx.work.impl.model.WorkSpec$WorkInfoPojo.class);
                    o4 = ((api.androidx.work.impl.model.WorkSpec$WorkInfoPojo) o4).toWorkInfo();
                    ((api.java.util.Collection) o2).add(o4);
                    block = 9; continue;
                case 11:
                    ((api.androidx.work.impl.model.WorkSpecDaoKt$dedup$$inlined$map$1$2$1) o0).label = i3;
                    arg1 = ((api.a8.FlowCollector) arg2).emit(o2, o0);
                    if (arg1 != o1) { block = 13; continue; }
                case 12:
                    return o1;
                case 13:
                    arg1 = api.m6.Unit.a;
                    return arg1;
            }
        }
    }
}
