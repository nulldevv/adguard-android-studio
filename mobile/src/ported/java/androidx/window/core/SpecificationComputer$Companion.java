package androidx.window.core;

/** SpecificationComputer.kt */
public final class SpecificationComputer$Companion {
    private SpecificationComputer$Companion() {}

    public SpecificationComputer$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public static androidx.window.core.SpecificationComputer startSpecification$default(androidx.window.core.SpecificationComputer$Companion companion, Object object, String text, androidx.window.core.SpecificationComputer$VerificationMode verificationMode, androidx.window.core.Logger logger, int value, Object object2) {
        int value2 = (value & 2);
        if (value2 == 0) {
            int value3 = (value & 4);
            if (value3 == 0) {
                return companion.startSpecification(object, text, verificationMode, logger);
            }
            androidx.window.core.AndroidLogger androidLogger = androidx.window.core.AndroidLogger.INSTANCE;
            return companion.startSpecification(object, text, verificationMode, (androidx.window.core.Logger) androidLogger);
        }
        androidx.window.core.BuildConfig buildConfig = androidx.window.core.BuildConfig.INSTANCE;
        androidx.window.core.SpecificationComputer$VerificationMode verificationMode2 = buildConfig.getVerificationMode();
        int value4 = (value & 4);
        if (value4 == 0) {
            return companion.startSpecification(object, text, verificationMode2, logger);
        }
        androidx.window.core.AndroidLogger androidLogger2 = androidx.window.core.AndroidLogger.INSTANCE;
        return companion.startSpecification(object, text, verificationMode2, (androidx.window.core.Logger) androidLogger2);
    }

    public final androidx.window.core.SpecificationComputer startSpecification(Object object, String tag, androidx.window.core.SpecificationComputer$VerificationMode verificationMode, androidx.window.core.Logger logger) {
        kotlin.jvm.internal.p.g(object, "<this>");
        kotlin.jvm.internal.p.g((Object) tag, "tag");
        kotlin.jvm.internal.p.g((Object) verificationMode, "verificationMode");
        kotlin.jvm.internal.p.g((Object) logger, "logger");
        androidx.window.core.ValidSpecification validSpecification = new androidx.window.core.ValidSpecification(object, tag, verificationMode, logger);
        return validSpecification;
    }
}
