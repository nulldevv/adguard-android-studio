package T2;

/** HttpResponseJsonResult.kt */
public final class m {
    private m() {}

    public static final Object a(T2.l item, a3.a deserializable, a3.c jsonSerializer) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) deserializable, "deserializable");
        kotlin.jvm.internal.p.f((Object) jsonSerializer, "jsonSerializer");
        T2.m$a item2 = new T2.m$a(jsonSerializer, deserializable);
        return item.f((kotlin.jvm.functions.Function1) item2);
    }
}
