package D3;

/** DownloadProvider.kt */
public final class a$a$d extends kotlin.jvm.internal.r implements t7.a {
    public final D3.a$a e;
    public final int i;

    public a$a$d(D3.a$a item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        D3.a$a item = this.e;
        D3.a$a$b item2 = D3.a$a.d(item);
        P3.n item3 = new P3.n((P3.e) item2);
        D3.a$a item4 = this.e;
        String text = item4.q();
        P3.a item5 = ((P3.a) item3).j(text);
        P3.n item6 = (P3.n) item5;
        int value = this.i;
        P3.h item7 = ((P3.h) item6).J(value);
        P3.n item8 = (P3.n) item7;
        P3.v item9 = ((P3.a) item8).x();
        D3.a$a item10 = this.e;
        Exception exception = item9.a();
        if (exception == null) {
            return;
        }
        D3.a item11 = D3.a.a;
        C3.n item12 = D3.a.a();
        D3.a$a$d$a item13 = new D3.a$a$d$a((Object) item12);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Exception occurred while file downloading: ");
        stringBuilder.append((Object) exception);
        String text2 = stringBuilder.toString();
        D3.a.d(item11, item10, (kotlin.jvm.functions.Function1) item13, text2);
    }
}
