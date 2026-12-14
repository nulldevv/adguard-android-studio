package a8;

/** predefinedEnhancementInfo.kt */
public final class j {
    public static final a8.e a;
    public static final a8.e b;
    public static final a8.e c;
    public static final java.util.Map d;

    private j() {}

    static {
        a8.h item = a8.h.NULLABLE;
        a8.e item2 = new a8.e(item, (a8.f) null, false, false, 8, (kotlin.jvm.internal.h) null);
        a = item2;
        a8.h item3 = a8.h.NOT_NULL;
        a8.e item4 = new a8.e(item3, (a8.f) null, false, false, 8, (kotlin.jvm.internal.h) null);
        b = item4;
        a8.e item5 = new a8.e(item3, (a8.f) null, true, false, 8, (kotlin.jvm.internal.h) null);
        c = item5;
        b8.A item6 = b8.A.a;
        String text = item6.h("Object");
        String text2 = item6.g("Predicate");
        String text3 = item6.g("Function");
        String text4 = item6.g("Consumer");
        String text5 = item6.g("BiFunction");
        String text6 = item6.g("BiConsumer");
        String text7 = item6.g("UnaryOperator");
        String text8 = item6.i("stream/Stream");
        String text9 = item6.i("Optional");
        a8.m item7 = new a8.m();
        String text10 = item6.i("Iterator");
        a8.m$a item8 = new a8.m$a(item7, text10);
        a8.j$a item9 = new a8.j$a(text4);
        item8.a("forEachRemaining", (kotlin.jvm.functions.Function1) item9);
        String text11 = item6.h("Iterable");
        a8.m$a item10 = new a8.m$a(item7, text11);
        a8.j$g item11 = new a8.j$g(item6);
        item10.a("spliterator", (kotlin.jvm.functions.Function1) item11);
        String text12 = item6.i("Collection");
        a8.m$a item12 = new a8.m$a(item7, text12);
        a8.j$h item13 = new a8.j$h(text2);
        item12.a("removeIf", (kotlin.jvm.functions.Function1) item13);
        a8.j$i item14 = new a8.j$i(text8);
        item12.a("stream", (kotlin.jvm.functions.Function1) item14);
        a8.j$j item15 = new a8.j$j(text8);
        item12.a("parallelStream", (kotlin.jvm.functions.Function1) item15);
        String text13 = item6.i("List");
        a8.m$a item16 = new a8.m$a(item7, text13);
        a8.j$k item17 = new a8.j$k(text7);
        item16.a("replaceAll", (kotlin.jvm.functions.Function1) item17);
        String text14 = item6.i("Map");
        a8.m$a item18 = new a8.m$a(item7, text14);
        a8.j$l item19 = new a8.j$l(text6);
        item18.a("forEach", (kotlin.jvm.functions.Function1) item19);
        a8.j$m item20 = new a8.j$m(text);
        item18.a("putIfAbsent", (kotlin.jvm.functions.Function1) item20);
        a8.j$n item21 = new a8.j$n(text);
        item18.a("replace", (kotlin.jvm.functions.Function1) item21);
        a8.j$o item22 = new a8.j$o(text);
        item18.a("replace", (kotlin.jvm.functions.Function1) item22);
        a8.j$p item23 = new a8.j$p(text5);
        item18.a("replaceAll", (kotlin.jvm.functions.Function1) item23);
        a8.j$q item24 = new a8.j$q(text, text5);
        item18.a("compute", (kotlin.jvm.functions.Function1) item24);
        a8.j$r item25 = new a8.j$r(text, text3);
        item18.a("computeIfAbsent", (kotlin.jvm.functions.Function1) item25);
        a8.j$s item26 = new a8.j$s(text, text5);
        item18.a("computeIfPresent", (kotlin.jvm.functions.Function1) item26);
        a8.j$t item27 = new a8.j$t(text, text5);
        item18.a("merge", (kotlin.jvm.functions.Function1) item27);
        a8.m$a item28 = new a8.m$a(item7, text9);
        a8.j$u item29 = new a8.j$u(text9);
        item28.a("empty", (kotlin.jvm.functions.Function1) item29);
        a8.j$v item30 = new a8.j$v(text, text9);
        item28.a("of", (kotlin.jvm.functions.Function1) item30);
        a8.j$w item31 = new a8.j$w(text, text9);
        item28.a("ofNullable", (kotlin.jvm.functions.Function1) item31);
        a8.j$x item32 = new a8.j$x(text);
        item28.a("get", (kotlin.jvm.functions.Function1) item32);
        a8.j$y item33 = new a8.j$y(text4);
        item28.a("ifPresent", (kotlin.jvm.functions.Function1) item33);
        String text15 = item6.h("ref/Reference");
        a8.m$a item34 = new a8.m$a(item7, text15);
        a8.j$z item35 = new a8.j$z(text);
        item34.a("get", (kotlin.jvm.functions.Function1) item35);
        a8.m$a item36 = new a8.m$a(item7, text2);
        a8.j$A item37 = new a8.j$A(text);
        item36.a("test", (kotlin.jvm.functions.Function1) item37);
        String text16 = item6.g("BiPredicate");
        a8.m$a item38 = new a8.m$a(item7, text16);
        a8.j$B item39 = new a8.j$B(text);
        item38.a("test", (kotlin.jvm.functions.Function1) item39);
        a8.m$a item40 = new a8.m$a(item7, text4);
        a8.j$b item41 = new a8.j$b(text);
        item40.a("accept", (kotlin.jvm.functions.Function1) item41);
        a8.m$a item42 = new a8.m$a(item7, text6);
        a8.j$c item43 = new a8.j$c(text);
        item42.a("accept", (kotlin.jvm.functions.Function1) item43);
        a8.m$a item44 = new a8.m$a(item7, text3);
        a8.j$d item45 = new a8.j$d(text);
        item44.a("apply", (kotlin.jvm.functions.Function1) item45);
        a8.m$a item46 = new a8.m$a(item7, text5);
        a8.j$e item47 = new a8.j$e(text);
        item46.a("apply", (kotlin.jvm.functions.Function1) item47);
        String text17 = item6.g("Supplier");
        a8.m$a item48 = new a8.m$a(item7, text17);
        a8.j$f item49 = new a8.j$f(text);
        item48.a("get", (kotlin.jvm.functions.Function1) item49);
        java.util.Map map = item7.b();
        d = map;
    }

    public static final a8.e a() {
        return a8.j.c;
    }

    public static final a8.e b() {
        return a8.j.b;
    }

    public static final a8.e c() {
        return a8.j.a;
    }

    public static final java.util.Map d() {
        return a8.j.d;
    }
}
