package o2;
import y.c;
import t7.a;
import o2.a0$x1$a;
import o2.a0;
import j5.b;
import e7.t;
import e7.n;

/** LowLevelSettingsCatalog.kt */
public final class a0$x1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final c e;
    public final a0 i;
    public final a j;

    public a0$x1(c item, a0 item2, a item3) {
        super(2);
        this.e = item;
        this.i = item2;
        this.j = item3;
    }

    public final b a(y4.b item, android.view.View noteView) {
        kotlin.jvm.internal.p.g((Object) item, "<anonymous parameter 0>");
        kotlin.jvm.internal.p.g((Object) noteView, "noteView");
        c item2 = this.e;
        a0 item3 = this.i;
        a item4 = this.j;
        a0$x1$a item5 = new a0$x1$a(noteView, item2, item3, item4);
        n item6 = t.a((Object) "enableDns", (Object) item5);
        n[] array = new n[] {item6};
        return new b(noteView, array);
    }

    public Object invoke(Object object, Object object2) {
        y4.b item = (y4.b) object;
        android.view.View view = (android.view.View) object2;
        b item2 = this.a(item, view);
        return item2;
    }
}
