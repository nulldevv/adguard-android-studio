package u9;

/** Cache.java */
public class j$b extends u9.s0 implements u9.j$c {
    public int k;
    public int l;

    public j$b(u9.s0 item, int value, long value2) {
        super(item);
        this.k = value;
        long value3 = item.g();
        int value4 = u9.j.a(value3, value2);
        this.l = value4;
    }

    public final int a(int value) {
        int value2 = this.k;
        return (value2 - value);
    }

    public final boolean b() {
        long value = System.currentTimeMillis();
        long value2 = (value / 1000L);
        int value3 = (int) value2;
        int value4 = this.l;
        if (value3 < value4) {
            return false;
        }
        return true;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        String text = super.toString();
        stringBuffer.append(text);
        stringBuffer.append(" cl = ");
        int value = this.k;
        stringBuffer.append(value);
        return stringBuffer.toString();
    }
}
