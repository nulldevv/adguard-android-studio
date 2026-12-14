package q7;

/** Exceptions.kt */
public final class d {
    private d() {}

    public static final String a(java.io.File file, java.io.File file2, String text) {
        return q7.d.b(file, file2, text);
    }

    public static final String b(java.io.File file, java.io.File file2, String text) {
        String text2 = file.toString();
        StringBuilder stringBuilder = new StringBuilder(text2);
        if (file2 == null) {
            if (text == null) {
                String text3 = stringBuilder.toString();
                kotlin.jvm.internal.p.f((Object) text3, "toString(...)");
                return text3;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(": ");
            stringBuilder2.append(text);
            String text4 = stringBuilder2.toString();
            stringBuilder.append(text4);
            String text5 = stringBuilder.toString();
            kotlin.jvm.internal.p.f((Object) text5, "toString(...)");
            return text5;
        }
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(" -> ");
        stringBuilder3.append((Object) file2);
        String text6 = stringBuilder3.toString();
        stringBuilder.append(text6);
        if (text == null) {
            String text7 = stringBuilder.toString();
            kotlin.jvm.internal.p.f((Object) text7, "toString(...)");
            return text7;
        }
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append(": ");
        stringBuilder4.append(text);
        String text8 = stringBuilder4.toString();
        stringBuilder.append(text8);
        String text9 = stringBuilder.toString();
        kotlin.jvm.internal.p.f((Object) text9, "toString(...)");
        return text9;
    }
}
