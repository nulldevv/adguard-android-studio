package V2;

/** RecentActivityViewModel.kt */
public final class l$q extends kotlin.jvm.internal.r implements t7.a {
    public final G.n$d e;
    public final V2.l i;

    public l$q(G.n$d item, V2.l item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        G.n$d item = this.e;
        int[] array = V2.l$q$c.a;
        int value = ((Enum) item).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            G.n$d item2 = this.e;
            String text = item2.getFileName();
            G.n$d item3 = this.e;
            android.net.Uri uri = item3.getUri();
            V2.l$h$d item4 = new V2.l$h$d(text, uri);
            V2.l item5 = this.i;
            f5.a item6 = V2.l.v(item5);
            V2.l$q$a item7 = new V2.l$q$a(item4);
            V2.l item8 = this.i;
            String text2 = V2.l.q(item8);
            kotlin.jvm.functions.Function1 function1 = V2.l.o(item8, text2);
            item6.e((kotlin.jvm.functions.Function1) item7, function1);
            return;
        }
        if (value2 == 2) {
            V2.l item9 = this.i;
            f5.a item10 = V2.l.v(item9);
            V2.l$q$b item11 = V2.l$q$b.e;
            V2.l item12 = this.i;
            String text3 = V2.l.q(item12);
            kotlin.jvm.functions.Function1 function12 = V2.l.o(item12, text3);
            item10.e((kotlin.jvm.functions.Function1) item11, function12);
            return;
        }
    }
}
