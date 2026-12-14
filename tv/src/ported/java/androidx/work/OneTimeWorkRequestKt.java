package androidx.work;

/** OneTimeWorkRequest.kt */
public final class OneTimeWorkRequestKt {
    private OneTimeWorkRequestKt() {}

    public static final androidx.work.OneTimeWorkRequest$Builder OneTimeWorkRequestBuilder() {
        kotlin.jvm.internal.p.l(4, "W");
        Class type = androidx.work.ListenableWorker.class;
        return new androidx.work.OneTimeWorkRequest$Builder(type);
    }

    public static final androidx.work.OneTimeWorkRequest$Builder setInputMerger(androidx.work.OneTimeWorkRequest$Builder builder, kotlin.reflect.KClass inputMerger) {
        kotlin.jvm.internal.p.f((Object) builder, "<this>");
        kotlin.jvm.internal.p.f((Object) inputMerger, "inputMerger");
        Class type = A6.a.b(inputMerger);
        return builder.setInputMerger(type);
    }
}
