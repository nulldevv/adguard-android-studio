package x8;

/** GenericEDNSOption.java */
public class C extends x8.w {
    public byte[] b;

    public C(int value) {
        super(value);
    }

    public void c(x8.s item) {
        byte[] array = item.e();
        this.b = array;
    }

    public String d() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<");
        byte[] array = this.b;
        String text = z8.a.a(array);
        stringBuffer.append(text);
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public void e(x8.u item) {
        byte[] array = this.b;
        item.f(array);
    }
}
