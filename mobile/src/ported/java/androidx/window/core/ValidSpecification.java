package androidx.window.core;

/** SpecificationComputer.kt */
final class ValidSpecification extends androidx.window.core.SpecificationComputer {
    private final androidx.window.core.Logger logger;
    private final String tag;
    private final Object value;
    private final androidx.window.core.SpecificationComputer$VerificationMode verificationMode;

    public ValidSpecification(Object value, String tag, androidx.window.core.SpecificationComputer$VerificationMode verificationMode, androidx.window.core.Logger logger) {
        super();
        kotlin.jvm.internal.p.g(value, "value");
        kotlin.jvm.internal.p.g((Object) tag, "tag");
        kotlin.jvm.internal.p.g((Object) verificationMode, "verificationMode");
        kotlin.jvm.internal.p.g((Object) logger, "logger");
        this.value = value;
        this.tag = tag;
        this.verificationMode = verificationMode;
        this.logger = logger;
    }

    public Object compute() {
        return this.value;
    }

    public final androidx.window.core.Logger getLogger() {
        return this.logger;
    }

    public final String getTag() {
        return this.tag;
    }

    public final Object getValue() {
        return this.value;
    }

    public final androidx.window.core.SpecificationComputer$VerificationMode getVerificationMode() {
        return this.verificationMode;
    }

    public androidx.window.core.SpecificationComputer require(String message, kotlin.jvm.functions.Function1 condition) {
        kotlin.jvm.internal.p.g((Object) message, "message");
        kotlin.jvm.internal.p.g((Object) condition, "condition");
        Object object = this.value;
        Object object2 = condition.invoke(object);
        Boolean item = (Boolean) object2;
        boolean flag = item.booleanValue();
        if (!flag) {
            Object object3 = this.value;
            String text = this.tag;
            androidx.window.core.Logger logger2 = this.logger;
            androidx.window.core.SpecificationComputer$VerificationMode verificationMode2 = this.verificationMode;
            androidx.window.core.FailedSpecification failedSpecification = new androidx.window.core.FailedSpecification(object3, text, message, logger2, verificationMode2);
            return failedSpecification;
        }
        return this;
    }
}
