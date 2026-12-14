package U7;

/** Sequences.kt */
public class n extends U7.m {
    public n() {
        super();
    }

    public static U7.h c(java.util.Iterator iterator) {
        kotlin.jvm.internal.p.f((Object) iterator, "<this>");
        U7.n$a item = new U7.n$a(iterator);
        return U7.k.d((U7.h) item);
    }

    public static U7.h d(U7.h item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        boolean flag = item instanceof U7.a;
        if (!flag) {
            U7.a item2 = new U7.a(item);
            return item2;
        }
        return item;
    }

    public static U7.h e() {
        U7.d item = U7.d.a;
        return item;
    }

    public static final U7.h f(U7.h item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        U7.n$b item2 = U7.n$b.e;
        return U7.n.g(item, (kotlin.jvm.functions.Function1) item2);
    }

    public static final U7.h g(U7.h item, kotlin.jvm.functions.Function1 function1) {
        boolean flag = item instanceof U7.r;
        if (!flag) {
            U7.n$c item2 = U7.n$c.e;
            U7.f item3 = new U7.f(item, (kotlin.jvm.functions.Function1) item2, function1);
            return item3;
        }
        U7.r item4 = (U7.r) item;
        return item4.d(function1);
    }

    public static U7.h h(B6.a nextFunction) {
        kotlin.jvm.internal.p.f((Object) nextFunction, "nextFunction");
        U7.n$d item = new U7.n$d(nextFunction);
        U7.g item2 = new U7.g(nextFunction, (kotlin.jvm.functions.Function1) item);
        return U7.k.d((U7.h) item2);
    }

    public static U7.h i(Object object, kotlin.jvm.functions.Function1 nextFunction) {
        kotlin.jvm.internal.p.f((Object) nextFunction, "nextFunction");
        if (object != null) {
            U7.n$e item = new U7.n$e(object);
            U7.g item2 = new U7.g((B6.a) item, nextFunction);
            return item2;
        }
        U7.d item3 = U7.d.a;
        return item3;
    }

    public static final U7.h j(Object[] elements) {
        kotlin.jvm.internal.p.f((Object) elements, "elements");
        int length = elements.length;
        if (length != 0) {
            return n6.i.y(elements);
        }
        U7.h item = U7.k.e();
        return item;
    }
}
