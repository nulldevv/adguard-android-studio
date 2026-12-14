package b8;

/** KotlinJvmBinaryPackageSourceElement.kt */
public final class u implements J7.b0 {
    public final W7.h b;

    public u(W7.h packageFragment) {
        kotlin.jvm.internal.p.g((Object) packageFragment, "packageFragment");
        this.b = packageFragment;
    }

    public J7.c0 a() {
        J7.c0 item = J7.c0.a;
        kotlin.jvm.internal.p.f((Object) item, "NO_SOURCE_FILE");
        return item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        W7.h item = this.b;
        stringBuilder.append((Object) item);
        stringBuilder.append(": ");
        W7.h item2 = this.b;
        java.util.Map map = item2.K0();
        java.util.Set set = map.keySet();
        stringBuilder.append((Object) set);
        return stringBuilder.toString();
    }
}
