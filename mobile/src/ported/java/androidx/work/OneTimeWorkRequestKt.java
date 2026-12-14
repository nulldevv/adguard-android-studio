package androidx.work;

/** OneTimeWorkRequest.kt */
public final class OneTimeWorkRequestKt {
    private OneTimeWorkRequestKt() {}

    public static final androidx.work.OneTimeWorkRequest$Builder OneTimeWorkRequestBuilder() {
        kotlin.jvm.internal.p.m(4, "W");
        Class type = androidx.work.ListenableWorker.class;
        return new androidx.work.OneTimeWorkRequest$Builder(type);
    }

    public static final androidx.work.OneTimeWorkRequest$Builder setInputMerger(androidx.work.OneTimeWorkRequest$Builder builder, kotlin.reflect.KClass inputMerger) {
        kotlin.jvm.internal.p.g((Object) builder, "<this>");
        kotlin.jvm.internal.p.g((Object) inputMerger, "inputMerger");
        Class type = s7.a.b(inputMerger);
        return builder.setInputMerger(type);
    }
}
