package e0;

/** VpnSettingsImpExData.kt */
public final class a$a implements a3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(f3.a item) {
        e0.a item2 = this.b(item);
        return item2;
    }

    public e0.a b(f3.a view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        J.b item = J.b.VpnMtu;
        String text = item.getIdentifier();
        Integer integer = view.b(text);
        J.b item2 = J.b.VpnIpv4Address;
        String text2 = item2.getIdentifier();
        String text3 = view.o(text2);
        J.b item3 = J.b.VpnIncludeGateway;
        String text4 = item3.getIdentifier();
        Boolean item4 = view.g(text4);
        J.b item5 = J.b.VpnForceIPv4DefaultRoute;
        String text5 = item5.getIdentifier();
        Boolean item6 = view.g(text5);
        J.b item7 = J.b.VpnForceIPv4ComplexRoute;
        String text6 = item7.getIdentifier();
        Boolean item8 = view.g(text6);
        J.b item9 = J.b.VpnIpv6Address;
        String text7 = item9.getIdentifier();
        String text8 = view.o(text7);
        J.b item10 = J.b.VpnWritePcap;
        String text9 = item10.getIdentifier();
        Boolean item11 = view.g(text9);
        e0.a item12 = new e0.a(integer, text3, item4, item6, item8, text8, item11);
        return item12;
    }

    public final e0.a c() {
        e0.a item = new e0.a((Integer) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Boolean) null);
        return item;
    }
}
