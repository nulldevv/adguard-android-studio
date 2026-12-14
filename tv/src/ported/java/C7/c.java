package C7;

/** ContextReceiver.kt */
public final class c extends C7.a implements C7.f {
    public final R6.a c;
    public final q7.f d;

    public c(R6.a declarationDescriptor, I7.G receiverType, q7.f item, C7.g item2) {
        super(receiverType, item2);
        kotlin.jvm.internal.p.f((Object) declarationDescriptor, "declarationDescriptor");
        kotlin.jvm.internal.p.f((Object) receiverType, "receiverType");
        this.c = declarationDescriptor;
        this.d = item;
    }

    public q7.f a() {
        return this.d;
    }

    public R6.a d() {
        return this.c;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cxt { ");
        R6.a item = this.d();
        stringBuilder.append((Object) item);
        stringBuilder.append(" }");
        return stringBuilder.toString();
    }
}
