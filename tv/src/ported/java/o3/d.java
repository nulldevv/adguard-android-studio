package o3;

/** UrlImpl.kt */
public abstract class d implements o3.c {
    public final String a;

    public d(String absoluteUrl) {
        kotlin.jvm.internal.p.f((Object) absoluteUrl, "absoluteUrl");
        this.a = absoluteUrl;
    }

    public String a() {
        String text = this.e();
        String text2 = V7.o.Q0(text, "://", (String) null, 2, (Object) null);
        boolean flag = V7.o.K(text2, "/", false, 2, (Object) null);
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("/");
            stringBuilder.append(text2);
            return stringBuilder.toString();
        }
        return text2;
    }

    public o3.c b(String path) {
        kotlin.jvm.internal.p.f((Object) path, "path");
        char[] array = new char[1];
        array[0] = (char) 47;
        String text = V7.o.g1(path, array);
        String text2 = this.a();
        boolean flag = V7.o.w(text2, "/", false, 2, (Object) null);
        if (!flag) {
            String text3 = this.a();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(text3);
            stringBuilder.append("/");
            String text4 = stringBuilder.toString();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(text4);
            stringBuilder2.append(text);
            String text5 = stringBuilder2.toString();
            return this.d(text5);
        }
        String text6 = this.a();
        StringBuilder stringBuilder3 = new StringBuilder();
        stringBuilder3.append(text6);
        stringBuilder3.append(text);
        String text7 = stringBuilder3.toString();
        return this.d(text7);
    }

    public String c() {
        String text = this.a();
        char[] array = new char[1];
        array[0] = (char) 47;
        String text2 = V7.o.e1(text, array);
        return V7.o.T0(text2, (char) 47, (String) null, 2, (Object) null);
    }

    public abstract o3.c d(String text);

    public String e() {
        return this.a;
    }

    public o3.c getParent() {
        String text = this.a();
        boolean flag = kotlin.jvm.internal.p.a((Object) text, (Object) "/");
        if (flag) {
            return null;
        }
        String text2 = this.a();
        int value = ((CharSequence) text2).length();
        if (value != 0) {
            String text3 = this.a();
            char[] array = new char[1];
            array[0] = (char) 47;
            String text4 = V7.o.e1(text3, array);
            int value2 = V7.o.g0((CharSequence) text4, (char) 47, 0, false, 6, (Object) null);
            if (value2 != -1) {
                String text5 = text4.substring(0, value2);
                kotlin.jvm.internal.p.e((Object) text5, "substring(...)");
                return this.d(text5);
            }
            return null;
        }
        return null;
    }

    public String toString() {
        String text = this.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[url=\'");
        stringBuilder.append(text);
        stringBuilder.append("\']");
        return stringBuilder.toString();
    }
}
