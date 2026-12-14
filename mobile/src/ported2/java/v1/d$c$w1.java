package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$w1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.e e;
    public final v1.d i;

    public d$c$w1(v3.e item, v1.d item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final E1.x a() {
        v3.e item = this.e;
        Class type = o4.b.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.b((Object) kClass, (String) null);
        o4.b item2 = (o4.b) object;
        v1.d item3 = this.i;
        v3.e item4 = this.e;
        v3.g item5 = ((W3.c) item3).u();
        String text = item5.b();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("encrypted-");
        stringBuilder.append(text);
        String text2 = stringBuilder.toString();
        o4.b item6 = v1.d.D(item3, item4, text2);
        E1.y item7 = new E1.y(item2, item6);
        return item7;
    }

    public Object invoke() {
        E1.x item = this.a();
        return item;
    }
}
