package D7;

import D7.a;
import D7.d;
import e7.o;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

/** CacheByClass.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0016\u0010\u0004\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0003\u0012\u0004\u0012\u00028\u00000\u0002H\u0000\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"},
    d2 = {"", "V", "Lkotlin/Function1;", "Ljava/lang/Class;", "compute", "LD7/a;", "a", "(Lkotlin/jvm/functions/Function1;)LD7/a;", "kotlin-reflection"},
    k = 2,
    mv = {1, 9, 0}
)
public final class b {
    private b() {}

    static {
        Object object;
        try {
            object = o.e;
            object = o.a(Class.forName("java.lang.ClassValue"));
        }
        catch (Throwable throwable) {
            object = o.e;
            object = o.a((Object)e7.p.a(throwable));
        }
        Object object2 = object;
        if (o.d((Object)object)) {
            object = (Class)object;
            object2 = Boolean.TRUE;
        }
        object2 = o.a((Object)object2);
        Boolean bl = Boolean.FALSE;
        object = object2;
        if (o.c((Object)object2)) {
            object = bl;
        }
        ((Boolean)object).booleanValue();
    }

    public static final a a(Function1 function1) {
        p.g(function1, "compute");
        return new d(function1);
    }
}
