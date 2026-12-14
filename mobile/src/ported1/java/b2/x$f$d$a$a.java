package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class x$f$d$a$a extends kotlin.jvm.internal.r implements t7.a {
    public final kotlin.jvm.internal.G e;

    public x$f$d$a$a(kotlin.jvm.internal.G item) {
        super(0);
        this.e = item;
    }

    public final Boolean invokeTyped() {
        kotlin.jvm.internal.G item = this.e;
        Object object = item.e;
        O2.f$a item2 = (O2.f$a) object;
        if (item2 == null) {
            return Boolean.valueOf(false);
        }
        boolean flag = item2.c();
        if (flag != true) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke() {
        Boolean item = this.invokeTyped();
        return item;
    }
}
