package L6;

import L6.a;
import L6.d;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import m6.o;

/** CacheByClass.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0000\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"},
    d2 = {"", "V", "Lkotlin/Function1;", "Ljava/lang/Class;", "compute", "LL6/a;", "a", "(Lkotlin/jvm/functions/Function1;)LL6/a;", "kotlin-reflection"},
    k = 2,
    mv = {1, 9, 0}
)
public final class b {
    private b() {}

    static {
        Object object;
        Object object2;
        try {
            object2 = o.e;
            object2 = o.a(Class.forName("java.lang.ClassValue"));
        }
        catch (Throwable throwable) {
            object = o.e;
            object2 = o.a((Object)m6.p.a(throwable));
        }
        object = object2;
        if (o.d((Object)object2)) {
            object2 = (Class)object2;
            object = Boolean.TRUE;
        }
        object = o.a((Object)object);
        Boolean bl = Boolean.FALSE;
        object2 = object;
        if (o.c((Object)object)) {
            object2 = bl;
        }
        ((Boolean)object2).booleanValue();
    }

    public static final a a(Function1 function1) {
        p.f(function1, "compute");
        return new d(function1);
    }
}
