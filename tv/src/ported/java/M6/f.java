package M6;

/** CallerImpl.kt */
public abstract class f implements M6.e {
    public static final M6.f$d e;
    public final java.lang.reflect.Member a;
    public final java.lang.reflect.Type b;
    public final Class c;
    public final java.util.List d;

    static {
        M6.f$d item = new M6.f$d((kotlin.jvm.internal.h) null);
        e = item;
    }

    public f(java.lang.reflect.Member member, java.lang.reflect.Type type, Class type2, java.lang.reflect.Type[] array) {
        this.a = member;
        this.b = type;
        this.c = type2;
        if (type2 == null) {
            java.util.List list = n6.i.u0((Object[]) array);
            this.d = list;
            return;
        }
        kotlin.jvm.internal.J item = new kotlin.jvm.internal.J(2);
        item.a((Object) type2);
        item.b((Object) array);
        int value = item.c();
        java.lang.reflect.Type[] array2 = new java.lang.reflect.Type[value];
        Object[] array3 = item.d((Object[]) array2);
        java.util.List list2 = n6.q.p(array3);
        if (list2 != null) {
            this.d = list2;
            return;
        }
        java.util.List list3 = n6.i.u0((Object[]) array);
        this.d = list3;
    }

    public f(java.lang.reflect.Member member, java.lang.reflect.Type type, Class type2, java.lang.reflect.Type[] array, kotlin.jvm.internal.h item) {
        this(member, type, type2, array);
    }

    public java.util.List a() {
        return this.d;
    }

    public void b(Object[] array) {
        M6.e$a.a((M6.e) this, array);
    }

    public final void c(Object object) {
        if (object == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
            throw illegalArgumentException;
        }
        java.lang.reflect.Member member = this.a;
        Class type = member.getDeclaringClass();
        boolean flag = type.isInstance(object);
        if (!flag) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("An object member requires the object instance passed as the first argument.");
            throw illegalArgumentException2;
        }
    }

    public final Class d() {
        return this.c;
    }

    public final java.lang.reflect.Member getMember() {
        return this.a;
    }

    public final java.lang.reflect.Type getReturnType() {
        return this.b;
    }
}
