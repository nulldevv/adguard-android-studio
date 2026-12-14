package G2;

/** DownloadProvider.kt */
public final class a$a$d extends kotlin.jvm.internal.r implements B6.a {
    public final G2.a$a e;
    public final int i;

    public a$a$d(G2.a$a item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        G2.a$a item = this.e;
        G2.a$a$b item2 = G2.a$a.d(item);
        S2.n item3 = new S2.n((S2.e) item2);
        G2.a$a item4 = this.e;
        String text = item4.p();
        S2.a item5 = ((S2.a) item3).j(text);
        S2.n item6 = (S2.n) item5;
        int value = this.i;
        S2.h item7 = ((S2.h) item6).J(value);
        S2.n item8 = (S2.n) item7;
        S2.v item9 = ((S2.a) item8).x();
        G2.a$a item10 = this.e;
        Exception exception = item9.a();
        if (exception == null) {
            return;
        }
        G2.a item11 = G2.a.a;
        F2.n item12 = G2.a.a();
        G2.a$a$d$a item13 = new G2.a$a$d$a((Object) item12);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Exception occurred while file downloading: ");
        stringBuilder.append((Object) exception);
        String text2 = stringBuilder.toString();
        G2.a.d(item11, item10, (kotlin.jvm.functions.Function1) item13, text2);
    }
}
