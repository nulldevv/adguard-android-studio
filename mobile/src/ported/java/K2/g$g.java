package K2;

/** TabAssistant.kt */
public final class g$g extends kotlin.jvm.internal.r implements t7.a {
    public final K2.g e;
    public final boolean i;

    public g$g(K2.g item, boolean flag) {
        super(0);
        this.e = item;
        this.i = flag;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        K2.g item = this.e;
        v2.c item2 = K2.g.r(item);
        K2.g item3 = this.e;
        String text = K2.g.x(item3);
        v2.c$c item4 = item2.h(text);
        if (item4 != null) {
            K2.g item5 = this.e;
            C5.b item6 = K2.g.s(item5);
            boolean flag = this.i;
            K2.h$d item7 = new K2.h$d(item4, flag);
            item6.e((Object) item7);
            K2.g item8 = this.e;
            androidx.lifecycle.MutableLiveData mutableLiveData = item8.F();
            K2.g item9 = this.e;
            C5.b item10 = K2.g.s(item9);
            mutableLiveData.postValue((Object) item10);
            return;
        }
    }
}
