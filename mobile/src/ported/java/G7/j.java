package G7;

/** ReflectionTypes.kt */
public final class j {
    public static final G7.j$b k;
    public static final A7.k[] l;
    public final J7.K a;
    public final e7.g b;
    public final G7.j$a c;
    public final G7.j$a d;
    public final G7.j$a e;
    public final G7.j$a f;
    public final G7.j$a g;
    public final G7.j$a h;
    public final G7.j$a i;
    public final G7.j$a j;

    static {
        Class type = G7.j.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        kotlin.jvm.internal.B item = new kotlin.jvm.internal.B((A7.e) kClass, "kClass", "getKClass()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        A7.m item2 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item);
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type);
        kotlin.jvm.internal.B item3 = new kotlin.jvm.internal.B((A7.e) kClass2, "kProperty", "getKProperty()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        A7.m item4 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item3);
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type);
        kotlin.jvm.internal.B item5 = new kotlin.jvm.internal.B((A7.e) kClass3, "kProperty0", "getKProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        A7.m item6 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item5);
        kotlin.reflect.KClass kClass4 = kotlin.jvm.internal.H.b(type);
        kotlin.jvm.internal.B item7 = new kotlin.jvm.internal.B((A7.e) kClass4, "kProperty1", "getKProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        A7.m item8 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item7);
        kotlin.reflect.KClass kClass5 = kotlin.jvm.internal.H.b(type);
        kotlin.jvm.internal.B item9 = new kotlin.jvm.internal.B((A7.e) kClass5, "kProperty2", "getKProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        A7.m item10 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item9);
        kotlin.reflect.KClass kClass6 = kotlin.jvm.internal.H.b(type);
        kotlin.jvm.internal.B item11 = new kotlin.jvm.internal.B((A7.e) kClass6, "kMutableProperty0", "getKMutableProperty0()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        A7.m item12 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item11);
        kotlin.reflect.KClass kClass7 = kotlin.jvm.internal.H.b(type);
        kotlin.jvm.internal.B item13 = new kotlin.jvm.internal.B((A7.e) kClass7, "kMutableProperty1", "getKMutableProperty1()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        A7.m item14 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item13);
        kotlin.reflect.KClass kClass8 = kotlin.jvm.internal.H.b(type);
        kotlin.jvm.internal.B item15 = new kotlin.jvm.internal.B((A7.e) kClass8, "kMutableProperty2", "getKMutableProperty2()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;");
        A7.m item16 = kotlin.jvm.internal.H.h((kotlin.jvm.internal.A) item15);
        A7.k[] array = new A7.k[8];
        array[0] = item2;
        array[1] = item4;
        array[2] = item6;
        array[3] = item8;
        array[4] = item10;
        array[5] = item12;
        array[6] = item14;
        array[7] = item16;
        l = array;
        G7.j$b item17 = new G7.j$b((kotlin.jvm.internal.h) null);
        k = item17;
    }

    public j(J7.H module, J7.K notFoundClasses) {
        kotlin.jvm.internal.p.g((Object) module, "module");
        kotlin.jvm.internal.p.g((Object) notFoundClasses, "notFoundClasses");
        this.a = notFoundClasses;
        e7.k item = e7.k.PUBLICATION;
        G7.j$c item2 = new G7.j$c(module);
        e7.g item3 = e7.h.a(item, (t7.a) item2);
        this.b = item3;
        G7.j$a item4 = new G7.j$a(1);
        this.c = item4;
        G7.j$a item5 = new G7.j$a(1);
        this.d = item5;
        G7.j$a item6 = new G7.j$a(1);
        this.e = item6;
        G7.j$a item7 = new G7.j$a(2);
        this.f = item7;
        G7.j$a item8 = new G7.j$a(3);
        this.g = item8;
        G7.j$a item9 = new G7.j$a(1);
        this.h = item9;
        G7.j$a item10 = new G7.j$a(2);
        this.i = item10;
        G7.j$a item11 = new G7.j$a(3);
        this.j = item11;
    }

    public static final J7.e a(G7.j item, String text, int value) {
        return item.b(text, value);
    }

    public final J7.e b(String text, int value) {
        i8.f item = i8.f.j(text);
        kotlin.jvm.internal.p.f((Object) item, "identifier(...)");
        t8.h item2 = this.d();
        R7.d item3 = R7.d.FROM_REFLECTION;
        J7.h item4 = ((t8.k) item2).e(item, (R7.b) item3);
        boolean flag = item4 instanceof J7.e;
        if (!flag) {
            if (0 != 0) {
                return null;
            }
            J7.K item5 = this.a;
            i8.c item6 = G7.k.v;
            i8.b item7 = new i8.b(item6, item);
            Integer integer = Integer.valueOf(value);
            java.util.List list = f7.q.e((Object) integer);
            return item5.d(item7, list);
        }
        J7.e item8 = (J7.e) item4;
        if (item8 != null) {
            return item8;
        }
        J7.K item9 = this.a;
        i8.c item10 = G7.k.v;
        i8.b item11 = new i8.b(item10, item);
        Integer integer2 = Integer.valueOf(value);
        java.util.List list2 = f7.q.e((Object) integer2);
        return item9.d(item11, list2);
    }

    public final J7.e c() {
        G7.j$a item = this.c;
        A7.k[] array = G7.j.l;
        A7.k item2 = array[0];
        return item.a(this, item2);
    }

    public final t8.h d() {
        e7.g item = this.b;
        Object object = item.getValue();
        return (t8.h) object;
    }
}
