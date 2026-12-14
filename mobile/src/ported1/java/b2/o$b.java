package b2;
import b2.o;
import L.a;

/** RelatedToImportExportSettingsExtensions.kt */
public final class o$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final O2.a e;

    public o$b(O2.a item) {
        super(1);
        this.e = item;
    }

    public final Boolean a(o it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        O2.a item = this.e;
        a item2 = item.c();
        O2.a item3 = it.k();
        a item4 = item3.c();
        if (item2 != item4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        o item = (o) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
