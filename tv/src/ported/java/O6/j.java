package O6;

/** ReflectionTypes.kt */
public final class j {
    public static final O6.j$b k;
    public static final I6.k[] l;
    public final R6.K a;
    public final m6.g b;
    public final O6.j$a c;
    public final O6.j$a d;
    public final O6.j$a e;
    public final O6.j$a f;
    public final O6.j$a g;
    public final O6.j$a h;
    public final O6.j$a i;
    public final O6.j$a j;

    static {
        Class type = O6.j.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        kotlin.jvm.internal.B item = new kotlin.jvm.internal.B((I6.e) kClass, "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        I6.m item2 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item);
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type);
        kotlin.jvm.internal.B item3 = new kotlin.jvm.internal.B((I6.e) kClass2, "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        I6.m item4 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item3);
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type);
        kotlin.jvm.internal.B item5 = new kotlin.jvm.internal.B((I6.e) kClass3, "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        I6.m item6 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item5);
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.G.b(type);
        kotlin.jvm.internal.B item7 = new kotlin.jvm.internal.B((I6.e) kClass4, "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        I6.m item8 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item7);
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.G.b(type);
        kotlin.jvm.internal.B item9 = new kotlin.jvm.internal.B((I6.e) kClass5, "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        I6.m item10 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item9);
        kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.G.b(type);
        kotlin.jvm.internal.B item11 = new kotlin.jvm.internal.B((I6.e) kClass6, "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        I6.m item12 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item11);
        kotlin.reflect.KClass kClass7 = kotlin.jvm.internal.G.b(type);
        kotlin.jvm.internal.B item13 = new kotlin.jvm.internal.B((I6.e) kClass7, "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        I6.m item14 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item13);
        kotlin.reflect.KClass kClass8 = kotlin.jvm.internal.G.b(type);
        kotlin.jvm.internal.B item15 = new kotlin.jvm.internal.B((I6.e) kClass8, "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        I6.m item16 = kotlin.jvm.internal.G.h((kotlin.jvm.internal.A) item15);
        I6.k[] array = new I6.k[8];
        array[0] = item2;
        array[1] = item4;
        array[2] = item6;
        array[3] = item8;
        array[4] = item10;
        array[5] = item12;
        array[6] = item14;
        array[7] = item16;
        l = array;
        O6.j$b item17 = new O6.j$b((kotlin.jvm.internal.h) null);
        k = item17;
    }

    public j(R6.H module, R6.K notFoundClasses) {
        kotlin.jvm.internal.p.f((Object) module, "module");
        kotlin.jvm.internal.p.f((Object) notFoundClasses, "notFoundClasses");
        this.a = notFoundClasses;
        m6.k item = m6.k.PUBLICATION;
        O6.j$c item2 = new O6.j$c(module);
        m6.g item3 = m6.h.b(item, (B6.a) item2);
        this.b = item3;
        O6.j$a item4 = new O6.j$a(1);
        this.c = item4;
        O6.j$a item5 = new O6.j$a(1);
        this.d = item5;
        O6.j$a item6 = new O6.j$a(1);
        this.e = item6;
        O6.j$a item7 = new O6.j$a(2);
        this.f = item7;
        O6.j$a item8 = new O6.j$a(3);
        this.g = item8;
        O6.j$a item9 = new O6.j$a(1);
        this.h = item9;
        O6.j$a item10 = new O6.j$a(2);
        this.i = item10;
        O6.j$a item11 = new O6.j$a(3);
        this.j = item11;
    }

    public static final R6.e a(O6.j item, String text, int value) {
        return item.b(text, value);
    }

    public final R6.e b(String text, int value) {
        q7.f item = q7.f.j(text);
        kotlin.jvm.internal.p.e((Object) item, "identifier(...)");
        B7.h item2 = this.d();
        Z6.d item3 = Z6.d.FROM_REFLECTION;
        R6.h item4 = ((B7.k) item2).e(item, (Z6.b) item3);
        boolean flag = item4 instanceof R6.e;
        if (!flag) {
            if (0 != 0) {
                return null;
            }
            R6.K item5 = this.a;
            q7.c item6 = O6.k.v;
            q7.b item7 = new q7.b(item6, item);
            Integer integer = Integer.valueOf(value);
            java.util.List list = n6.q.e((Object) integer);
            return item5.d(item7, list);
        }
        R6.e item8 = (R6.e) item4;
        if (item8 != null) {
            return item8;
        }
        R6.K item9 = this.a;
        q7.c item10 = O6.k.v;
        q7.b item11 = new q7.b(item10, item);
        Integer integer2 = Integer.valueOf(value);
        java.util.List list2 = n6.q.e((Object) integer2);
        return item9.d(item11, list2);
    }

    public final R6.e c() {
        O6.j$a item = this.c;
        I6.k[] array = O6.j.l;
        I6.k item2 = array[0];
        return item.a(this, item2);
    }

    public final B7.h d() {
        m6.g item = this.b;
        Object object = item.getValue();
        return (B7.h) object;
    }
}
