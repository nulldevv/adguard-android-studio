package I4;

/** DialogViewModel.kt */
public final class f {
    public final kotlin.reflect.KClass a;
    public final I4.e b;
    public final kotlin.reflect.KClass c;

    public f(kotlin.reflect.KClass dialogConfiguredEventClass, I4.e dialogCreatedEvent, kotlin.reflect.KClass dialogCreatedEventType) {
        kotlin.jvm.internal.p.g((Object) dialogConfiguredEventClass, "dialogConfiguredEventClass");
        kotlin.jvm.internal.p.g((Object) dialogCreatedEvent, "dialogCreatedEvent");
        kotlin.jvm.internal.p.g((Object) dialogCreatedEventType, "dialogCreatedEventType");
        this.a = dialogConfiguredEventClass;
        this.b = dialogCreatedEvent;
        this.c = dialogCreatedEventType;
    }

    public final kotlin.reflect.KClass a() {
        return this.a;
    }

    public final I4.e b() {
        return this.b;
    }

    public final kotlin.reflect.KClass c() {
        return this.c;
    }
}
