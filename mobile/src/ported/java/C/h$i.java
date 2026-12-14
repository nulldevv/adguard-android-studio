package C;

/** ExtensionsManagerImpl.kt */
public final class h$i extends kotlin.jvm.internal.r implements t7.a {
    public final C.h e;
    public final String i;

    public h$i(C.h item, String text) {
        super(0);
        this.e = item;
        this.i = text;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.n item = C.h.U0();
        item.info("Request \'provide extension\' received");
        C.h item2 = this.e;
        String text = this.i;
        C.d$a item3 = item2.y9(text);
        C.h item4 = this.e;
        m3.e item5 = C.h.S2(item4);
        Class type = C.d$a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        item5.a((Object) kClass, (Object) item3);
    }
}
