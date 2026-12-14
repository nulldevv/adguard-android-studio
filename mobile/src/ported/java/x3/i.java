package x3;

/** DataModelExtensions.kt */
public final class i {
    private i() {}

    public static final f5.a a(u3.d item, Y4.a liveData) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) liveData, "liveData");
        return new f5.a(item, liveData);
    }

    public static final u3.d b(u3.d item, kotlin.jvm.functions.Function1 initializer) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) initializer, "initializer");
        u3.e item2 = new u3.e(item, initializer);
        return item2;
    }
}
