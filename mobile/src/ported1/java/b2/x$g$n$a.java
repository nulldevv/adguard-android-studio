package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$n$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final N2.b i;
    public final androidx.activity.ComponentActivity j;
    public final C5.c k;
    public final int l;

    public x$g$n$a(kotlin.jvm.internal.D item, N2.b item2, androidx.activity.ComponentActivity componentActivity, C5.c item3, int value) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = componentActivity;
        this.k = item3;
        this.l = value;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        kotlin.jvm.internal.D item2 = this.e;
        N2.b item3 = this.i;
        androidx.activity.ComponentActivity componentActivity = this.j;
        C5.c item4 = this.k;
        int value = this.l;
        b2.x$g$n$a$a item5 = new b2.x$g$n$a$a(item2, item3, componentActivity, item4, value);
        item.q((kotlin.jvm.functions.Function1) item5);
        N2.b item6 = this.i;
        b2.x$g$n$a$b item7 = new b2.x$g$n$a$b(item6);
        item.o((kotlin.jvm.functions.Function1) item7);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
