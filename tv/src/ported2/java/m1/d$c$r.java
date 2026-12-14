package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$r extends kotlin.jvm.internal.r implements B6.a {
    public final y2.e e;
    public final y2.g i;

    public d$c$r(y2.e item, y2.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final k2.d a() {
        y2.e item = this.e;
        Class type = s1.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item.b((Object) kClass, (String) null);
        s1.h item2 = (s1.h) object;
        y2.e item3 = this.e;
        Class type2 = k2.f.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        k2.f item4 = (k2.f) object2;
        y2.e item5 = this.e;
        Class type3 = q3.h.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        q3.h item6 = (q3.h) object3;
        y2.g item7 = this.i;
        android.content.Context context = item7.a();
        C.c item8 = new C.c(context, item4);
        C.b item9 = new C.b(item6, (C.a) item8);
        item9.a();
        String text = item2.v();
        String text2 = item2.m();
        String text3 = item2.o();
        String text4 = item2.G();
        java.util.Locale locale = java.util.Locale.getDefault();
        String text5 = locale.getLanguage();
        kotlin.jvm.internal.p.e((Object) text5, "getLanguage(...)");
        k2.e item10 = new k2.e(item4, text, text2, text3, text4, text5);
        k2.d$a item11 = k2.d.j;
        return item11.a(item10);
    }

    public Object invoke() {
        k2.d item = this.a();
        return item;
    }
}
