package r4;

/** R8$$SyntheticClass */
public final class f implements com.adguard.mobile.multikit.common.storage.zip.EntryInfoCallback {
    public final java.util.List a;

    public f(java.util.List list) {
        this.a = list;
    }

    public final boolean onEntry(String text, long value, long value2, boolean flag) {
        java.util.List list = this.a;
        return r4.g.f(list, text, value, value2, flag);
    }
}
