package androidx.work.impl;

/** WorkManagerImpl.java */
class WorkManagerImpl$2 implements androidx.arch.core.util.Function {
    final androidx.work.impl.WorkManagerImpl this$0;

    public WorkManagerImpl$2(androidx.work.impl.WorkManagerImpl workManagerImpl) {
        this.this$0 = workManagerImpl;
    }

    public androidx.work.WorkInfo apply(java.util.List list) {
        if (list == null) {
            return null;
        }
        int value = list.size();
        if (value <= 0) {
            return null;
        }
        Object object = list.get(0);
        androidx.work.impl.model.WorkSpec$WorkInfoPojo workInfoPojo = (androidx.work.impl.model.WorkSpec$WorkInfoPojo) object;
        androidx.work.WorkInfo workInfo = workInfoPojo.toWorkInfo();
        return workInfo;
    }

    public Object apply(Object object) {
        java.util.List list = (java.util.List) object;
        androidx.work.WorkInfo workInfo = this.apply(list);
        return workInfo;
    }
}
