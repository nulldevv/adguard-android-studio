package I3;

/** DialogViewModel.kt */
public final class f {
    public final kotlin.reflect.KClass a;
    public final I3.e b;
    public final kotlin.reflect.KClass c;

    public f(kotlin.reflect.KClass dialogConfiguredEventClass, I3.e dialogCreatedEvent, kotlin.reflect.KClass dialogCreatedEventType) {
        kotlin.jvm.internal.p.f((Object) dialogConfiguredEventClass, "dialogConfiguredEventClass");
        kotlin.jvm.internal.p.f((Object) dialogCreatedEvent, "dialogCreatedEvent");
        kotlin.jvm.internal.p.f((Object) dialogCreatedEventType, "dialogCreatedEventType");
        this.a = dialogConfiguredEventClass;
        this.b = dialogCreatedEvent;
        this.c = dialogCreatedEventType;
    }

    public final kotlin.reflect.KClass a() {
        return this.a;
    }

    public final I3.e b() {
        return this.b;
    }

    public final kotlin.reflect.KClass c() {
        return this.c;
    }
}
