package androidx.work.impl.utils;

/** ProcessUtils.kt */
public final class ProcessUtils {
    private static final String TAG;

    private ProcessUtils() {}

    static {
        String text = androidx.work.Logger.tagWithPrefix("ProcessUtils");
        kotlin.jvm.internal.p.e((Object) text, "tagWithPrefix(\"ProcessUtils\")");
        TAG = text;
    }

    private static final String getProcessName(android.content.Context context) {
        androidx.work.impl.utils.Api28Impl api28Impl = androidx.work.impl.utils.Api28Impl.INSTANCE;
        return api28Impl.getProcessName();
    }

    public static final boolean isDefaultProcess(android.content.Context context, androidx.work.Configuration configuration) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) configuration, "configuration");
        String text = androidx.work.impl.utils.ProcessUtils.getProcessName(context);
        String text2 = configuration.getDefaultProcessName();
        if (text2 == null) {
            android.content.pm.ApplicationInfo applicationInfo = context.getApplicationInfo();
            String text3 = applicationInfo.processName;
            return kotlin.jvm.internal.p.a((Object) text, (Object) text3);
        }
        int value = ((CharSequence) text2).length();
        if (value != 0) {
            String text4 = configuration.getDefaultProcessName();
            boolean flag = kotlin.jvm.internal.p.a((Object) text, (Object) text4);
            return flag;
        }
        android.content.pm.ApplicationInfo applicationInfo2 = context.getApplicationInfo();
        String text5 = applicationInfo2.processName;
        return kotlin.jvm.internal.p.a((Object) text, (Object) text5);
    }
}
