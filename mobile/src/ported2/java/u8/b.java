package u8;

/** ContextClassReceiver.kt */
public final class b extends u8.a implements u8.f {
    public final J7.e c;
    public final i8.f d;

    public b(J7.e classDescriptor, A8.G receiverType, i8.f item, u8.g item2) {
        super(receiverType, item2);
        kotlin.jvm.internal.p.g((Object) classDescriptor, "classDescriptor");
        kotlin.jvm.internal.p.g((Object) receiverType, "receiverType");
        this.c = classDescriptor;
        this.d = item;
    }

    public i8.f a() {
        return this.d;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        A8.G item = this.getType();
        stringBuilder.append((Object) item);
        stringBuilder.append(": Ctx { ");
        J7.e item2 = this.c;
        stringBuilder.append((Object) item2);
        stringBuilder.append(" }");
        return stringBuilder.toString();
    }
}
