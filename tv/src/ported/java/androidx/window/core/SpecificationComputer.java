package androidx.window.core;

/** SpecificationComputer.kt */
public abstract class SpecificationComputer {
    public static final androidx.window.core.SpecificationComputer$Companion Companion;

    static {
        androidx.window.core.SpecificationComputer$Companion companion = new androidx.window.core.SpecificationComputer$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
    }

    public SpecificationComputer() {}

    public abstract Object compute();

    public final String createMessage(Object value, String message) {
        kotlin.jvm.internal.p.f(value, "value");
        kotlin.jvm.internal.p.f((Object) message, "message");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(message);
        stringBuilder.append(" value: ");
        stringBuilder.append(value);
        return stringBuilder.toString();
    }

    public abstract androidx.window.core.SpecificationComputer require(String text, kotlin.jvm.functions.Function1 function1);
}
