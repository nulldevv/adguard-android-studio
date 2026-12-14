package u8;

/** ContextReceiver.kt */
public final class c extends u8.a implements u8.f {
    public final J7.a c;
    public final i8.f d;

    public c(J7.a declarationDescriptor, A8.G receiverType, i8.f item, u8.g item2) {
        super(receiverType, item2);
        kotlin.jvm.internal.p.g((Object) declarationDescriptor, "declarationDescriptor");
        kotlin.jvm.internal.p.g((Object) receiverType, "receiverType");
        this.c = declarationDescriptor;
        this.d = item;
    }

    public i8.f a() {
        return this.d;
    }

    public J7.a d() {
        return this.c;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cxt { ");
        J7.a item = this.d();
        stringBuilder.append((Object) item);
        stringBuilder.append(" }");
        return stringBuilder.toString();
    }
}
