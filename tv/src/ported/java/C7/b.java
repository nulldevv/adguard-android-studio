package C7;

/** ContextClassReceiver.kt */
public final class b extends C7.a implements C7.f {
    public final R6.e c;
    public final q7.f d;

    public b(R6.e classDescriptor, I7.G receiverType, q7.f item, C7.g item2) {
        super(receiverType, item2);
        kotlin.jvm.internal.p.f((Object) classDescriptor, "classDescriptor");
        kotlin.jvm.internal.p.f((Object) receiverType, "receiverType");
        this.c = classDescriptor;
        this.d = item;
    }

    public q7.f a() {
        return this.d;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        I7.G item = this.getType();
        stringBuilder.append((Object) item);
        stringBuilder.append(": Ctx { ");
        R6.e item2 = this.c;
        stringBuilder.append((Object) item2);
        stringBuilder.append(" }");
        return stringBuilder.toString();
    }
}
