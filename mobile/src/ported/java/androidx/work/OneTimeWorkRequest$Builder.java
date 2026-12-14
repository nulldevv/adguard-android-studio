package androidx.work;

/** OneTimeWorkRequest.kt */
public final class OneTimeWorkRequest$Builder extends androidx.work.WorkRequest$Builder {
    public OneTimeWorkRequest$Builder(Class workerClass) {
        super(workerClass);
        kotlin.jvm.internal.p.g((Object) workerClass, "workerClass");
    }

    public androidx.work.OneTimeWorkRequest buildInternal$work_runtime_releaseTyped() {
        boolean flag = this.getBackoffCriteriaSet$work_runtime_release();
        if (!flag) {
            return new androidx.work.OneTimeWorkRequest(this);
        }
        androidx.work.impl.model.WorkSpec workSpec = this.getWorkSpec$work_runtime_release();
        androidx.work.Constraints constraints = workSpec.constraints;
        boolean flag2 = constraints.requiresDeviceIdle();
        if (flag2) {
            String text = "Cannot set backoff criteria on an idle mode job".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
        return new androidx.work.OneTimeWorkRequest(this);
    }

    public androidx.work.WorkRequest buildInternal$work_runtime_release() {
        androidx.work.OneTimeWorkRequest oneTimeWorkRequest = this.buildInternal$work_runtime_releaseTyped();
        return oneTimeWorkRequest;
    }

    public androidx.work.OneTimeWorkRequest$Builder getThisObject$work_runtime_releaseTyped() {
        return this;
    }

    public androidx.work.WorkRequest$Builder getThisObject$work_runtime_release() {
        androidx.work.OneTimeWorkRequest$Builder builder = this.getThisObject$work_runtime_releaseTyped();
        return builder;
    }

    public final androidx.work.OneTimeWorkRequest$Builder setInputMerger(Class inputMerger) {
        kotlin.jvm.internal.p.g((Object) inputMerger, "inputMerger");
        androidx.work.impl.model.WorkSpec workSpec = this.getWorkSpec$work_runtime_release();
        String text = inputMerger.getName();
        kotlin.jvm.internal.p.f((Object) text, "inputMerger.name");
        workSpec.inputMergerClassName = text;
        return this;
    }
}
