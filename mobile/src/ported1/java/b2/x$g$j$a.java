package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$j$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final N2.b i;
    public final androidx.activity.ComponentActivity j;

    public x$g$j$a(kotlin.jvm.internal.D item, N2.b item2, androidx.activity.ComponentActivity componentActivity) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = componentActivity;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        kotlin.jvm.internal.D item2 = this.e;
        N2.b item3 = this.i;
        androidx.activity.ComponentActivity componentActivity = this.j;
        b2.x$g$j$a$a item4 = new b2.x$g$j$a$a(item2, item3, componentActivity);
        item.q((kotlin.jvm.functions.Function1) item4);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
