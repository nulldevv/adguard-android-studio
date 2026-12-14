package M8;

/** Sequences.kt */
public class n extends M8.m {
    public n() {
        super();
    }

    public static M8.h c(java.util.Iterator iterator) {
        kotlin.jvm.internal.p.g((Object) iterator, "<this>");
        M8.n$a item = new M8.n$a(iterator);
        return M8.k.d((M8.h) item);
    }

    public static M8.h d(M8.h item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        boolean flag = item instanceof M8.a;
        if (!flag) {
            M8.a item2 = new M8.a(item);
            return item2;
        }
        return item;
    }

    public static M8.h e() {
        M8.d item = M8.d.a;
        return item;
    }

    public static final M8.h f(M8.h item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        M8.n$b item2 = M8.n$b.e;
        return M8.n.g(item, (kotlin.jvm.functions.Function1) item2);
    }

    public static final M8.h g(M8.h item, kotlin.jvm.functions.Function1 function1) {
        boolean flag = item instanceof M8.t;
        if (!flag) {
            M8.n$c item2 = M8.n$c.e;
            M8.f item3 = new M8.f(item, (kotlin.jvm.functions.Function1) item2, function1);
            return item3;
        }
        M8.t item4 = (M8.t) item;
        return item4.e(function1);
    }

    public static M8.h h(Object object, kotlin.jvm.functions.Function1 nextFunction) {
        kotlin.jvm.internal.p.g((Object) nextFunction, "nextFunction");
        if (object != null) {
            M8.n$e item = new M8.n$e(object);
            M8.g item2 = new M8.g((t7.a) item, nextFunction);
            return item2;
        }
        M8.d item3 = M8.d.a;
        return item3;
    }

    public static M8.h i(t7.a nextFunction) {
        kotlin.jvm.internal.p.g((Object) nextFunction, "nextFunction");
        M8.n$d item = new M8.n$d(nextFunction);
        M8.g item2 = new M8.g(nextFunction, (kotlin.jvm.functions.Function1) item);
        return M8.k.d((M8.h) item2);
    }

    public static final M8.h j(Object[] elements) {
        kotlin.jvm.internal.p.g((Object) elements, "elements");
        int length = elements.length;
        if (length != 0) {
            return f7.i.y(elements);
        }
        M8.h item = M8.k.e();
        return item;
    }
}
