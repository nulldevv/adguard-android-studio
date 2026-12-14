package lowered.androidx.room;

/** androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1 */
public final class CoroutinesRoom$Companion$createFlow$1$1$observer$1 {
    /** LZ7/d; */
    public Object $observerChannel;

    /** <init>([Ljava/lang/String;LZ7/d;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1) self).$observerChannel = arg2;
        ((api.androidx.room.InvalidationTracker$Observer) self).$init(arg1);
        return;
    }

    /** onInvalidated(Ljava/util/Set;)V */
    public static void onInvalidated(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "tables";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        arg1 = ((api.androidx.room.CoroutinesRoom$Companion$createFlow$1$1$observer$1) self).$observerChannel;
        o0 = api.m6.E.a;
        ((api.Z7.u) arg1).l(o0);
        return;
    }
}
