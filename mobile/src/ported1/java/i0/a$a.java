package i0;

/** VpnSettingsImpExData.kt */
public final class a$a implements X3.a {
    public a$a() {}

    public a$a(kotlin.jvm.internal.h item) {
        this();
    }

    public Object a(c4.a item) {
        i0.a item2 = this.b(item);
        return item2;
    }

    public i0.a b(c4.a view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L.c item = L.c.VpnMtu;
        String text = item.getIdentifier();
        Integer integer = view.b(text);
        L.c item2 = L.c.VpnIpv4Address;
        String text2 = item2.getIdentifier();
        String text3 = view.p(text2);
        L.c item3 = L.c.VpnIncludeGateway;
        String text4 = item3.getIdentifier();
        Boolean item4 = view.g(text4);
        L.c item5 = L.c.VpnForceIPv4DefaultRoute;
        String text5 = item5.getIdentifier();
        Boolean item6 = view.g(text5);
        L.c item7 = L.c.VpnForceIPv4ComplexRoute;
        String text6 = item7.getIdentifier();
        Boolean item8 = view.g(text6);
        L.c item9 = L.c.VpnIpv6Address;
        String text7 = item9.getIdentifier();
        String text8 = view.p(text7);
        L.c item10 = L.c.VpnWritePcap;
        String text9 = item10.getIdentifier();
        Boolean item11 = view.g(text9);
        i0.a item12 = new i0.a(integer, text3, item4, item6, item8, text8, item11);
        return item12;
    }

    public final i0.a c() {
        i0.a item = new i0.a((Integer) null, (String) null, (Boolean) null, (Boolean) null, (Boolean) null, (String) null, (Boolean) null);
        return item;
    }
}
