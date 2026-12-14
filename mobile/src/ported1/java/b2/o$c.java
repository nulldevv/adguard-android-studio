package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class o$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final O2.a e;
    public final t7.a i;

    public o$c(O2.a item, t7.a item2) {
        super(1);
        this.e = item;
        this.i = item2;
    }

    public final Boolean a(b2.o it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        O2.a item = this.e;
        boolean flag = item.f();
        t7.a item2 = it.i();
        Object object = item2.invoke();
        Boolean item3 = (Boolean) object;
        boolean flag2 = item3.booleanValue();
        if (flag != flag2) {
            return Boolean.valueOf(false);
        }
        t7.a item4 = this.i;
        Object object2 = item4.invoke();
        Boolean item5 = (Boolean) object2;
        boolean flag3 = item5.booleanValue();
        t7.a item6 = it.j();
        Object object3 = item6.invoke();
        Boolean item7 = (Boolean) object3;
        boolean flag4 = item7.booleanValue();
        if (flag3 != flag4) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        b2.o item = (b2.o) object;
        Boolean item2 = this.a(item);
        return item2;
    }
}
