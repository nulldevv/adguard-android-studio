package J7;

/** ScopesHolderForClass.kt */
public final class Z {
    public static final J7.Z$a e;
    public static final A7.k[] f;
    public final J7.e a;
    public final kotlin.jvm.functions.Function1 b;
    public final B8.g c;
    public final z8.i d;

    static {
        Class type = J7.Z.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        kotlin.jvm.internal.B item = new kotlin.jvm.internal.B((A7.e) kClass, "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;");
        A7.m item2 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item);
        A7.k[] array = new A7.k[1];
        array[0] = item2;
        f = array;
        J7.Z$a item3 = new J7.Z$a((kotlin.jvm.internal.h) null);
        e = item3;
    }

    public Z(J7.e item, z8.n item2, kotlin.jvm.functions.Function1 function1, B8.g item3) {
        this.a = item;
        this.b = function1;
        this.c = item3;
        J7.Z$c item4 = new J7.Z$c(this);
        z8.i item5 = item2.f((t7.a) item4);
        this.d = item5;
    }

    public Z(J7.e item, z8.n item2, kotlin.jvm.functions.Function1 function1, B8.g item3, kotlin.jvm.internal.h item4) {
        this(item, item2, function1, item3);
    }

    public static final B8.g a(J7.Z item) {
        return item.c;
    }

    public static final kotlin.jvm.functions.Function1 b(J7.Z item) {
        return item.b;
    }

    public final t8.h c(B8.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.g((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        J7.e item = this.a;
        J7.H item2 = q8.c.p((J7.m) item);
        boolean flag = kotlinTypeRefiner.d(item2);
        if (flag) {
            J7.e item3 = this.a;
            A8.h0 item4 = ((J7.h) item3).h();
            kotlin.jvm.internal.p.f((Object) item4, "getTypeConstructor(...)");
            boolean flag2 = kotlinTypeRefiner.e(item4);
            if (flag2) {
                J7.e item5 = this.a;
                J7.Z$b item6 = new J7.Z$b(this, kotlinTypeRefiner);
                return kotlinTypeRefiner.c(item5, (t7.a) item6);
            }
            return this.d();
        }
        return this.d();
    }

    public final t8.h d() {
        z8.i item = this.d;
        A7.k[] array = J7.Z.f;
        A7.k item2 = array[0];
        Object object = z8.m.a(item, (Object) this, item2);
        return (t8.h) object;
    }
}
