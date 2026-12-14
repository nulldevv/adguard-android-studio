package u9;

/** GenericEDNSOption.java */
public class C extends u9.w {
    public byte[] b;

    public C(int value) {
        super(value);
    }

    public void c(u9.s item) {
        byte[] array = item.e();
        this.b = array;
    }

    public String d() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("<");
        byte[] array = this.b;
        String text = w9.a.a(array);
        stringBuffer.append(text);
        stringBuffer.append(">");
        return stringBuffer.toString();
    }

    public void e(u9.u item) {
        byte[] array = this.b;
        item.f(array);
    }
}
