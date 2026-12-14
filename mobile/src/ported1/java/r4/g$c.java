package r4;

/** AndroidZipperImpl.kt */
public final class g$c extends kotlin.jvm.internal.r implements t7.a {
    public final r4.g e;
    public final l4.a i;
    public final String j;

    public g$c(r4.g item, l4.a item2, String text) {
        super(0);
        this.e = item;
        this.i = item2;
        this.j = text;
    }

    public final byte[] a() {
        r4.g item = this.e;
        com.adguard.mobile.multikit.common.storage.zip.ZipperNative zipperNative = r4.g.i(item);
        l4.a item2 = this.i;
        int value = item2.getValue();
        String text = this.j;
        byte[] array = zipperNative.nativeReadEntry(value, text);
        if (array != null) {
            return array;
        }
        return new byte[0];
    }

    public Object invoke() {
        byte[] array = this.a();
        return array;
    }
}
