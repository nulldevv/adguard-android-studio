package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$r extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;
    public final v3.g i;

    public d$c$r(v3.e item, v3.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final f3.d a() {
        v3.e item = this.e;
        Class type = D1.h.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        D1.h item2 = (D1.h) object;
        v3.e item3 = this.e;
        Class type2 = f3.f.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
        Object object2 = item3.b((Object) kClass2, (String) null);
        f3.f item4 = (f3.f) object2;
        v3.e item5 = this.e;
        Class type3 = n4.h.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.H.b(type3);
        Object object3 = item5.b((Object) kClass3, (String) null);
        n4.h item6 = (n4.h) object3;
        v3.g item7 = this.i;
        android.content.Context context = item7.a();
        E.c item8 = new E.c(context, item4);
        E.b item9 = new E.b(item6, (E.a) item8);
        item9.a();
        String text = item2.H();
        String text2 = item2.x();
        String text3 = item2.z();
        String text4 = item2.d0();
        java.util.Locale locale = java.util.Locale.getDefault();
        String text5 = locale.getLanguage();
        kotlin.jvm.internal.p.f((Object) text5, "getLanguage(...)");
        f3.e item10 = new f3.e(item4, text, text2, text3, text4, text5);
        f3.d$a item11 = f3.d.j;
        return item11.a(item10);
    }

    public Object invoke() {
        f3.d item = this.a();
        return item;
    }
}
