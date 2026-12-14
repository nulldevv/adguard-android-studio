package R2;

/** SettingsSearchViewModel.kt */
public final class c$d extends kotlin.jvm.internal.r implements t7.a {
    public final String e;
    public final R2.c i;

    public c$d(String text, R2.c item) {
        super(0);
        this.e = text;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        String text = this.e;
        String text2 = r2.c.b(text);
        R2.c item = this.i;
        String text3 = R2.c.i(item);
        boolean flag = kotlin.jvm.internal.p.b((Object) text3, (Object) text2);
        if (!flag) {
            R2.c item2 = this.i;
            R2.c.k(item2, text2);
            R2.c item3 = this.i;
            C5.b item4 = R2.c.h(item3);
            R2.c item5 = this.i;
            java.util.LinkedHashMap linkedHashMap = R2.c.j(item5);
            java.util.Collection collection = linkedHashMap.values();
            kotlin.jvm.internal.p.f((Object) collection, "<get-values>(...)");
            java.util.List list = f7.q.Z0((Iterable) collection);
            java.util.List list2 = R2.c.g(item5, list);
            R2.c$b item6 = new R2.c$b(list2);
            item4.e((Object) item6);
            R2.c item7 = this.i;
            g5.l item8 = item7.m();
            R2.c item9 = this.i;
            C5.b item10 = R2.c.h(item9);
            ((androidx.lifecycle.MutableLiveData) item8).postValue((Object) item10);
            return;
        }
    }
}
