package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$g$l$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.D e;
    public final N2.b i;
    public final androidx.activity.ComponentActivity j;
    public final kotlin.jvm.internal.D k;
    public final C5.c l;
    public final int m;

    public x$g$l$a(kotlin.jvm.internal.D item, N2.b item2, androidx.activity.ComponentActivity componentActivity, kotlin.jvm.internal.D item3, C5.c item4, int value) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = componentActivity;
        this.k = item3;
        this.l = item4;
        this.m = value;
    }

    public final void a(E4.b item) {
        kotlin.jvm.internal.p.g((Object) item, "$this$buttons");
        kotlin.jvm.internal.D item2 = this.e;
        N2.b item3 = this.i;
        androidx.activity.ComponentActivity componentActivity = this.j;
        kotlin.jvm.internal.D item4 = this.k;
        C5.c item5 = this.l;
        int value = this.m;
        b2.x$g$l$a$a item6 = new b2.x$g$l$a$a(item2, item3, componentActivity, item4, item5, value);
        item.q((kotlin.jvm.functions.Function1) item6);
        N2.b item7 = this.i;
        b2.x$g$l$a$b item8 = new b2.x$g$l$a$b(item7);
        item.o((kotlin.jvm.functions.Function1) item8);
    }

    public Object invoke(Object object) {
        E4.b item = (E4.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
