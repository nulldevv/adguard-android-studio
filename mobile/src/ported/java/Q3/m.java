package Q3;

/** HttpResponseJsonResult.kt */
public final class m {
    private m() {}

    public static final Object a(Q3.l item, X3.a deserializable, X3.c jsonSerializer) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) deserializable, "deserializable");
        kotlin.jvm.internal.p.g((Object) jsonSerializer, "jsonSerializer");
        Q3.m$a item2 = new Q3.m$a(jsonSerializer, deserializable);
        return item.f((kotlin.jvm.functions.Function1) item2);
    }
}
