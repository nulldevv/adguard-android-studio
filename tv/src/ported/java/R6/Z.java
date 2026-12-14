package R6;

/** ScopesHolderForClass.kt */
public final class Z {
    public static final R6.Z$a e;
    public static final I6.k[] f;
    public final R6.e a;
    public final kotlin.jvm.functions.Function1 b;
    public final J7.g c;
    public final H7.i d;

    static {
        Class type = R6.Z.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        kotlin.jvm.internal.B item = new kotlin.jvm.internal.B((I6.e) kClass, "scopeForOwnerModule", "getScopeForOwnerModule()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;");
        I6.m item2 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item);
        I6.k[] array = new I6.k[1];
        array[0] = item2;
        f = array;
        R6.Z$a item3 = new R6.Z$a((kotlin.jvm.internal.h) null);
        e = item3;
    }

    public Z(R6.e item, H7.n item2, kotlin.jvm.functions.Function1 function1, J7.g item3) {
        this.a = item;
        this.b = function1;
        this.c = item3;
        R6.Z$c item4 = new R6.Z$c(this);
        H7.i item5 = item2.a((B6.a) item4);
        this.d = item5;
    }

    public Z(R6.e item, H7.n item2, kotlin.jvm.functions.Function1 function1, J7.g item3, kotlin.jvm.internal.h item4) {
        this(item, item2, function1, item3);
    }

    public static final J7.g a(R6.Z item) {
        return item.c;
    }

    public static final kotlin.jvm.functions.Function1 b(R6.Z item) {
        return item.b;
    }

    public final B7.h c(J7.g kotlinTypeRefiner) {
        kotlin.jvm.internal.p.f((Object) kotlinTypeRefiner, "kotlinTypeRefiner");
        R6.e item = this.a;
        R6.H item2 = y7.c.p((R6.m) item);
        boolean flag = kotlinTypeRefiner.d(item2);
        if (flag) {
            R6.e item3 = this.a;
            I7.h0 item4 = ((R6.h) item3).h();
            kotlin.jvm.internal.p.e((Object) item4, "getTypeConstructor(...)");
            boolean flag2 = kotlinTypeRefiner.e(item4);
            if (flag2) {
                R6.e item5 = this.a;
                R6.Z$b item6 = new R6.Z$b(this, kotlinTypeRefiner);
                return kotlinTypeRefiner.c(item5, (B6.a) item6);
            }
            return this.d();
        }
        return this.d();
    }

    public final B7.h d() {
        H7.i item = this.d;
        I6.k[] array = R6.Z.f;
        I6.k item2 = array[0];
        Object object = H7.m.a(item, (Object) this, item2);
        return (B7.h) object;
    }
}
