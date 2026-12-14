package b2;

/** RelatedToImportExportSettingsExtensions.kt */
public final class o extends N4.o {
    public final O2.a g;
    public final t7.a h;
    public final t7.a i;
    public final t7.a j;
    public final int k;
    public final kotlin.jvm.functions.Function1 l;

    public o(O2.a item, t7.a checked, t7.a enabled, t7.a filtersCategoryCheckedProvider, int value, kotlin.jvm.functions.Function1 onToggle) {
        super((t7.o) new b2.o$a(item, filtersCategoryCheckedProvider, value, checked, enabled, onToggle), (t7.a) null, (kotlin.jvm.functions.Function1) new b2.o$b(item), (kotlin.jvm.functions.Function1) new b2.o$c(item, filtersCategoryCheckedProvider), false, 18, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) item, "item");
        kotlin.jvm.internal.p.g((Object) checked, "checked");
        kotlin.jvm.internal.p.g((Object) enabled, "enabled");
        kotlin.jvm.internal.p.g((Object) filtersCategoryCheckedProvider, "filtersCategoryCheckedProvider");
        kotlin.jvm.internal.p.g((Object) onToggle, "onToggle");
        this.g = item;
        this.h = checked;
        this.i = enabled;
        this.j = filtersCategoryCheckedProvider;
        this.k = value;
        this.l = onToggle;
    }

    public final t7.a i() {
        return this.i;
    }

    public final t7.a j() {
        return this.j;
    }

    public final O2.a k() {
        return this.g;
    }
}
