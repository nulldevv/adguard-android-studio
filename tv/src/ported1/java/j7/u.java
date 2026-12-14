package j7;

/** KotlinJvmBinaryPackageSourceElement.kt */
public final class u implements R6.b0 {
    public final e7.h b;

    public u(e7.h packageFragment) {
        kotlin.jvm.internal.p.f((Object) packageFragment, "packageFragment");
        this.b = packageFragment;
    }

    public R6.c0 a() {
        R6.c0 item = R6.c0.a;
        kotlin.jvm.internal.p.e((Object) item, "NO_SOURCE_FILE");
        return item;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        e7.h item = this.b;
        stringBuilder.append((Object) item);
        stringBuilder.append(": ");
        e7.h item2 = this.b;
        java.util.Map map = item2.K0();
        java.util.Set set = map.keySet();
        stringBuilder.append((Object) set);
        return stringBuilder.toString();
    }
}
