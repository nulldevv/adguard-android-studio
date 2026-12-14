package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class o$a$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final t7.a e;
    public final kotlin.jvm.functions.Function1 i;

    public o$a$a(t7.a item, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = function1;
    }

    public final void a(boolean flag) {
        t7.a item = this.e;
        Object object = item.invoke();
        Boolean item2 = (Boolean) object;
        boolean flag2 = item2.booleanValue();
        if (!flag2) {
            return;
        }
        kotlin.jvm.functions.Function1 function1 = this.i;
        Boolean item3 = Boolean.valueOf(flag);
        function1.invoke((Object) item3);
    }

    public Object invoke(Object object) {
        Boolean item = (Boolean) object;
        boolean flag = item.booleanValue();
        this.a(flag);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
