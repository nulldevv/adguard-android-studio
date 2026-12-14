package i7;

/** predefinedEnhancementInfo.kt */
public final class j {
    public static final i7.e a;
    public static final i7.e b;
    public static final i7.e c;
    public static final java.util.Map d;

    private j() {}

    static {
        i7.h item = i7.h.NULLABLE;
        i7.e item2 = new i7.e(item, (i7.f) null, false, false, 8, (kotlin.jvm.internal.h) null);
        a = item2;
        i7.h item3 = i7.h.NOT_NULL;
        i7.e item4 = new i7.e(item3, (i7.f) null, false, false, 8, (kotlin.jvm.internal.h) null);
        b = item4;
        i7.e item5 = new i7.e(item3, (i7.f) null, true, false, 8, (kotlin.jvm.internal.h) null);
        c = item5;
        j7.A item6 = j7.A.a;
        String text = item6.h("Object");
        String text2 = item6.g("Predicate");
        String text3 = item6.g("Function");
        String text4 = item6.g("Consumer");
        String text5 = item6.g("BiFunction");
        String text6 = item6.g("BiConsumer");
        String text7 = item6.g("UnaryOperator");
        String text8 = item6.i("stream/Stream");
        String text9 = item6.i("Optional");
        i7.m item7 = new i7.m();
        String text10 = item6.i("Iterator");
        i7.m$a item8 = new i7.m$a(item7, text10);
        i7.j$a item9 = new i7.j$a(text4);
        item8.a("forEachRemaining", (kotlin.jvm.functions.Function1) item9);
        String text11 = item6.h("Iterable");
        i7.m$a item10 = new i7.m$a(item7, text11);
        i7.j$g item11 = new i7.j$g(item6);
        item10.a("spliterator", (kotlin.jvm.functions.Function1) item11);
        String text12 = item6.i("Collection");
        i7.m$a item12 = new i7.m$a(item7, text12);
        i7.j$h item13 = new i7.j$h(text2);
        item12.a("removeIf", (kotlin.jvm.functions.Function1) item13);
        i7.j$i item14 = new i7.j$i(text8);
        item12.a("stream", (kotlin.jvm.functions.Function1) item14);
        i7.j$j item15 = new i7.j$j(text8);
        item12.a("parallelStream", (kotlin.jvm.functions.Function1) item15);
        String text13 = item6.i("List");
        i7.m$a item16 = new i7.m$a(item7, text13);
        i7.j$k item17 = new i7.j$k(text7);
        item16.a("replaceAll", (kotlin.jvm.functions.Function1) item17);
        String text14 = item6.i("Map");
        i7.m$a item18 = new i7.m$a(item7, text14);
        i7.j$l item19 = new i7.j$l(text6);
        item18.a("forEach", (kotlin.jvm.functions.Function1) item19);
        i7.j$m item20 = new i7.j$m(text);
        item18.a("putIfAbsent", (kotlin.jvm.functions.Function1) item20);
        i7.j$n item21 = new i7.j$n(text);
        item18.a("replace", (kotlin.jvm.functions.Function1) item21);
        i7.j$o item22 = new i7.j$o(text);
        item18.a("replace", (kotlin.jvm.functions.Function1) item22);
        i7.j$p item23 = new i7.j$p(text5);
        item18.a("replaceAll", (kotlin.jvm.functions.Function1) item23);
        i7.j$q item24 = new i7.j$q(text, text5);
        item18.a("compute", (kotlin.jvm.functions.Function1) item24);
        i7.j$r item25 = new i7.j$r(text, text3);
        item18.a("computeIfAbsent", (kotlin.jvm.functions.Function1) item25);
        i7.j$s item26 = new i7.j$s(text, text5);
        item18.a("computeIfPresent", (kotlin.jvm.functions.Function1) item26);
        i7.j$t item27 = new i7.j$t(text, text5);
        item18.a("merge", (kotlin.jvm.functions.Function1) item27);
        i7.m$a item28 = new i7.m$a(item7, text9);
        i7.j$u item29 = new i7.j$u(text9);
        item28.a("empty", (kotlin.jvm.functions.Function1) item29);
        i7.j$v item30 = new i7.j$v(text, text9);
        item28.a("of", (kotlin.jvm.functions.Function1) item30);
        i7.j$w item31 = new i7.j$w(text, text9);
        item28.a("ofNullable", (kotlin.jvm.functions.Function1) item31);
        i7.j$x item32 = new i7.j$x(text);
        item28.a("get", (kotlin.jvm.functions.Function1) item32);
        i7.j$y item33 = new i7.j$y(text4);
        item28.a("ifPresent", (kotlin.jvm.functions.Function1) item33);
        String text15 = item6.h("ref/Reference");
        i7.m$a item34 = new i7.m$a(item7, text15);
        i7.j$z item35 = new i7.j$z(text);
        item34.a("get", (kotlin.jvm.functions.Function1) item35);
        i7.m$a item36 = new i7.m$a(item7, text2);
        i7.j$A item37 = new i7.j$A(text);
        item36.a("test", (kotlin.jvm.functions.Function1) item37);
        String text16 = item6.g("BiPredicate");
        i7.m$a item38 = new i7.m$a(item7, text16);
        i7.j$B item39 = new i7.j$B(text);
        item38.a("test", (kotlin.jvm.functions.Function1) item39);
        i7.m$a item40 = new i7.m$a(item7, text4);
        i7.j$b item41 = new i7.j$b(text);
        item40.a("accept", (kotlin.jvm.functions.Function1) item41);
        i7.m$a item42 = new i7.m$a(item7, text6);
        i7.j$c item43 = new i7.j$c(text);
        item42.a("accept", (kotlin.jvm.functions.Function1) item43);
        i7.m$a item44 = new i7.m$a(item7, text3);
        i7.j$d item45 = new i7.j$d(text);
        item44.a("apply", (kotlin.jvm.functions.Function1) item45);
        i7.m$a item46 = new i7.m$a(item7, text5);
        i7.j$e item47 = new i7.j$e(text);
        item46.a("apply", (kotlin.jvm.functions.Function1) item47);
        String text17 = item6.g("Supplier");
        i7.m$a item48 = new i7.m$a(item7, text17);
        i7.j$f item49 = new i7.j$f(text);
        item48.a("get", (kotlin.jvm.functions.Function1) item49);
        java.util.Map map = item7.b();
        d = map;
    }

    public static final i7.e a() {
        return i7.j.c;
    }

    public static final i7.e b() {
        return i7.j.b;
    }

    public static final i7.e c() {
        return i7.j.a;
    }

    public static final java.util.Map d() {
        return i7.j.d;
    }
}
