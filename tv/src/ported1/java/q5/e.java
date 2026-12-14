package q5;

/** SimpleToken.java */
public final class e extends q5.g {
    public final short c;
    public final short d;

    public e(q5.g item, int value, int value2) {
        super(item);
        short value3 = (short) value;
        this.c = value3;
        short value4 = (short) value2;
        this.d = value4;
    }

    public void c(r5.a item, byte[] array) {
        short value = this.c;
        short value2 = this.d;
        item.c((int) value, (int) value2);
    }

    public String toString() {
        short value = this.c;
        short value2 = this.d;
        int value3 = (1 << (int) value2);
        int value4 = (value3 - 1);
        int value5 = ((int) value & value4);
        int value6 = (1 << (int) value2);
        int value7 = (value5 | value6);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((char) 60);
        short value8 = this.d;
        int value9 = (1 << (int) value8);
        int value10 = (value7 | value9);
        String text = Integer.toBinaryString(value10);
        String text2 = text.substring(1);
        stringBuilder.append(text2);
        stringBuilder.append((char) 62);
        return stringBuilder.toString();
    }
}
