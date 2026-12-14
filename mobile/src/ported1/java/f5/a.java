package f5;

/** DataModelUiAdapter.kt */
public final class a {
    public final u3.d a;
    public final Y4.a b;

    public a(u3.d dataModel, Y4.a liveData) {
        kotlin.jvm.internal.p.g((Object) dataModel, "dataModel");
        kotlin.jvm.internal.p.g((Object) liveData, "liveData");
        this.a = dataModel;
        this.b = liveData;
    }

    public final void a(kotlin.jvm.functions.Function1 calculate) {
        kotlin.jvm.internal.p.g((Object) calculate, "calculate");
        f5.a$a item = f5.a$a.e;
        this.b(calculate, (kotlin.jvm.functions.Function1) item);
    }

    public final void b(kotlin.jvm.functions.Function1 calculate, kotlin.jvm.functions.Function1 convert) {
        kotlin.jvm.internal.p.g((Object) calculate, "calculate");
        kotlin.jvm.internal.p.g((Object) convert, "convert");
        u3.d item = this.a;
        u3.f item2 = item.f(calculate, convert);
        Object object = item2.a();
        Y4.a item3 = this.b;
        item3.e(object);
    }

    public final void c(kotlin.jvm.functions.Function1 calculate, kotlin.jvm.functions.Function1 convert) {
        kotlin.jvm.internal.p.g((Object) calculate, "calculate");
        kotlin.jvm.internal.p.g((Object) convert, "convert");
        u3.d item = this.a;
        u3.f item2 = item.b(calculate, convert);
        Object object = item2.a();
        Y4.a item3 = this.b;
        item3.e(object);
    }

    public final void d(kotlin.jvm.functions.Function1 update) {
        kotlin.jvm.internal.p.g((Object) update, "update");
        f5.a$b item = f5.a$b.e;
        this.e(update, (kotlin.jvm.functions.Function1) item);
    }

    public final void e(kotlin.jvm.functions.Function1 update, kotlin.jvm.functions.Function1 convert) {
        kotlin.jvm.internal.p.g((Object) update, "update");
        kotlin.jvm.internal.p.g((Object) convert, "convert");
        u3.d item = this.a;
        m3.s item2 = item.e(update, convert);
        if (item2 != null) {
            Object object = item2.c();
            Y4.a item3 = this.b;
            item3.e(object);
            return;
        }
    }
}
