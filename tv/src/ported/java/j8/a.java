package j8;

/** BlockContent.java */
public class a {
    public final StringBuilder a;
    public int b;

    public a() {
        this.b = 0;
        StringBuilder stringBuilder = new StringBuilder();
        this.a = stringBuilder;
    }

    public void a(CharSequence charSequence) {
        int value = this.b;
        if (value == 0) {
            StringBuilder stringBuilder = this.a;
            stringBuilder.append(charSequence);
            int value2 = this.b;
            int value3 = (value2 + 1);
            this.b = value3;
            return;
        }
        StringBuilder stringBuilder2 = this.a;
        stringBuilder2.append((char) 10);
        StringBuilder stringBuilder3 = this.a;
        stringBuilder3.append(charSequence);
        int value4 = this.b;
        int value5 = (value4 + 1);
        this.b = value5;
    }

    public String b() {
        StringBuilder stringBuilder = this.a;
        return stringBuilder.toString();
    }
}
