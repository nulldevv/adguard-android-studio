package androidx.work.impl.model;

/** Emitters.kt */
public final class WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2 implements S8.f {
    final S8.f $this_unsafeFlow;

    public WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2(S8.f item) {
        this.$this_unsafeFlow = item;
    }

    public final Object emit(Object object, j7.d item) {
        boolean flag = item instanceof androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1;
        if (!flag) {
            androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1 item2 = new androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1(this, item);
            Object object2 = item2.result;
            Object object3 = k7.b.d();
            int value = item2.label;
            if (value == 0) {
                e7.p.b(object2);
                S8.f item3 = this.$this_unsafeFlow;
                java.util.List list = (java.util.List) object;
                Object object4 = f7.q.n0(list);
                androidx.work.impl.model.WorkSpec$WorkInfoPojo workInfoPojo = (androidx.work.impl.model.WorkSpec$WorkInfoPojo) object4;
                if (workInfoPojo == null) {
                    item2.label = 1;
                    Object object5 = item3.emit((Object) null, (j7.d) item2);
                    if (object5 != object3) {
                        e7.E item4 = e7.E.a;
                        return item4;
                    }
                    return object3;
                }
                androidx.work.WorkInfo workInfo = workInfoPojo.toWorkInfo();
                item2.label = 1;
                Object object6 = item3.emit((Object) workInfo, (j7.d) item2);
                if (object6 != object3) {
                    e7.E item5 = e7.E.a;
                    return item5;
                }
                return object3;
            }
            if (value != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                throw illegalStateException;
            }
            e7.p.b(object2);
            e7.E item6 = e7.E.a;
            return item6;
        }
        androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1 item7 = (androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1) item;
        int value2 = item7.label;
        int value3 = (value2 & -2147483648);
        if (value3 == 0) {
            androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1 item8 = new androidx.work.impl.model.WorkSpecDaoKt$getWorkStatusPojoFlowDataForIds$$inlined$map$1$2$1(this, item);
            Object object7 = item8.result;
            Object object8 = k7.b.d();
            int value4 = item8.label;
            if (value4 == 0) {
                e7.p.b(object7);
                S8.f item9 = this.$this_unsafeFlow;
                java.util.List list2 = (java.util.List) object;
                Object object9 = f7.q.n0(list2);
                androidx.work.impl.model.WorkSpec$WorkInfoPojo workInfoPojo2 = (androidx.work.impl.model.WorkSpec$WorkInfoPojo) object9;
                if (workInfoPojo2 == null) {
                    item8.label = 1;
                    Object object10 = item9.emit((Object) null, (j7.d) item8);
                    if (object10 != object8) {
                        e7.E item10 = e7.E.a;
                        return item10;
                    }
                    return object8;
                }
                androidx.work.WorkInfo workInfo2 = workInfoPojo2.toWorkInfo();
                item8.label = 1;
                Object object11 = item9.emit((Object) workInfo2, (j7.d) item8);
                if (object11 != object8) {
                    e7.E item11 = e7.E.a;
                    return item11;
                }
                return object8;
            }
            if (value4 != 1) {
                IllegalStateException illegalStateException2 = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                throw illegalStateException2;
            }
            e7.p.b(object7);
            e7.E item12 = e7.E.a;
            return item12;
        }
        int value5 = (value2 - -2147483648);
        item7.label = value5;
        Object object12 = item7.result;
        Object object13 = k7.b.d();
        int value6 = item7.label;
        if (value6 == 0) {
            e7.p.b(object12);
            S8.f item13 = this.$this_unsafeFlow;
            java.util.List list3 = (java.util.List) object;
            Object object14 = f7.q.n0(list3);
            androidx.work.impl.model.WorkSpec$WorkInfoPojo workInfoPojo3 = (androidx.work.impl.model.WorkSpec$WorkInfoPojo) object14;
            if (workInfoPojo3 == null) {
                item7.label = 1;
                Object object15 = item13.emit((Object) null, (j7.d) item7);
                if (object15 != object13) {
                    e7.E item14 = e7.E.a;
                    return item14;
                }
                return object13;
            }
            androidx.work.WorkInfo workInfo3 = workInfoPojo3.toWorkInfo();
            item7.label = 1;
            Object object16 = item13.emit((Object) workInfo3, (j7.d) item7);
            if (object16 != object13) {
                e7.E item15 = e7.E.a;
                return item15;
            }
            return object13;
        }
        if (value6 != 1) {
            IllegalStateException illegalStateException3 = new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            throw illegalStateException3;
        }
        e7.p.b(object12);
        e7.E item16 = e7.E.a;
        return item16;
    }
}
