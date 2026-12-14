package r4;

/** R8$$SyntheticClass */
public final class e implements com.adguard.mobile.multikit.common.storage.zip.EntryInfoCallback {
    public final kotlin.jvm.internal.D a;
    public final kotlin.jvm.functions.Function2 b;
    public final r4.g c;
    public final l4.a d;

    public e(kotlin.jvm.internal.D item, kotlin.jvm.functions.Function2 function2, r4.g item2, l4.a item3) {
        this.a = item;
        this.b = function2;
        this.c = item2;
        this.d = item3;
    }

    public final boolean onEntry(String text, long value, long value2, boolean flag) {
        kotlin.jvm.internal.D item = this.a;
        kotlin.jvm.functions.Function2 function2 = this.b;
        r4.g item2 = this.c;
        l4.a item3 = this.d;
        return r4.g.g(item, function2, item2, item3, text, value, value2, flag);
    }
}
