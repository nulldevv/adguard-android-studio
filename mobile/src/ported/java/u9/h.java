package u9;

/** CERTRecord.java */
public class h extends u9.v0 {
    public int m;
    public int n;
    public int o;
    public byte[] p;

    public h() {
        super();
    }

    public void A(u9.u item, u9.n item2, boolean flag) {
        int value = this.m;
        item.i(value);
        int value2 = this.n;
        item.i(value2);
        int value3 = this.o;
        item.l(value3);
        byte[] array = this.p;
        item.f(array);
    }

    public u9.v0 o() {
        u9.h item = new u9.h();
        return item;
    }

    public void y(u9.s item) {
        int value = item.h();
        this.m = value;
        int value2 = item.h();
        this.n = value2;
        int value3 = item.j();
        this.o = value3;
        byte[] array = item.e();
        this.p = array;
    }

    public String z() {
        StringBuffer stringBuffer = new StringBuffer();
        int value = this.m;
        stringBuffer.append(value);
        stringBuffer.append(" ");
        int value2 = this.n;
        stringBuffer.append(value2);
        stringBuffer.append(" ");
        int value3 = this.o;
        stringBuffer.append(value3);
        byte[] array = this.p;
        if (array == null) {
            return stringBuffer.toString();
        }
        boolean flag = u9.n0.a("multiline");
        if (!flag) {
            stringBuffer.append(" ");
            byte[] array2 = this.p;
            String text = w9.c.b(array2);
            stringBuffer.append(text);
            return stringBuffer.toString();
        }
        stringBuffer.append(" (\n");
        byte[] array3 = this.p;
        String text2 = w9.c.a(array3, 64, "\t", true);
        stringBuffer.append(text2);
        return stringBuffer.toString();
    }
}
