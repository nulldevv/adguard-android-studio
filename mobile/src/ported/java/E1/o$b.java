package E1;

/** ExtensionsSettingsStorageImpl.kt */
public final class o$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final int e;
    public final z1.g i;

    public o$b(int value, z1.g item) {
        super(1);
        this.e = value;
        this.i = item;
    }

    public Object invoke(Object object) {
        java.util.List list = (java.util.List) object;
        this.invoke(list);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(java.util.List list) {
        kotlin.jvm.internal.p.g((Object) list, "$this$updateExtensionInfos");
        int value = this.e;
        if (value != -1) {
            z1.g item = this.i;
            list.add(value, (Object) item);
            return;
        }
        z1.g item2 = this.i;
        list.add((Object) item2);
    }
}
