package k3;

/** DeviceName.kt */
public final class b$a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final String a() {
        String text = android.os.Build.MANUFACTURER;
        String text2 = android.os.Build.MODEL;
        String text3 = android.os.Build.BRAND;
        String text4 = android.os.Build.VERSION.RELEASE;
        String text5 = android.os.Build.VERSION.SECURITY_PATCH;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("manufacturer=");
        stringBuilder.append(text);
        stringBuilder.append(" model=");
        stringBuilder.append(text2);
        stringBuilder.append(" brand=");
        stringBuilder.append(text3);
        stringBuilder.append(" version=");
        stringBuilder.append(text4);
        stringBuilder.append(" security_patch=");
        stringBuilder.append(text5);
        return stringBuilder.toString();
    }

    public final boolean b() {
        String text = android.os.Build.MANUFACTURER;
        kotlin.jvm.internal.p.f((Object) text, "MANUFACTURER");
        return N8.o.N((CharSequence) text, (CharSequence) "infinix", true);
    }

    public final boolean c() {
        String text = android.os.Build.MANUFACTURER;
        kotlin.jvm.internal.p.f((Object) text, "MANUFACTURER");
        return N8.o.N((CharSequence) text, (CharSequence) "xiaomi", true);
    }
}
