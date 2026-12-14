package P5;

/** ListItemSpanFactory.java */
public class g implements N5.s {
    public g() {}

    public Object a(N5.g item, N5.q item2) {
        O5.b$a item3 = O5.b$a.BULLET;
        N5.o item4 = O5.b.a;
        Object object = item4.c(item2);
        if (item3 != object) {
            StringBuilder stringBuilder = new StringBuilder();
            N5.o item5 = O5.b.c;
            Object object2 = item5.c(item2);
            String text = String.valueOf(object2);
            stringBuilder.append(text);
            stringBuilder.append(".");
            stringBuilder.append((char) 160);
            String text2 = stringBuilder.toString();
            O5.c item6 = item.e();
            Q5.h item7 = new Q5.h(item6, text2);
            return item7;
        }
        O5.c item8 = item.e();
        N5.o item9 = O5.b.b;
        Object object3 = item9.c(item2);
        Integer integer = (Integer) object3;
        int value = integer.intValue();
        Q5.b item10 = new Q5.b(item8, value);
        return item10;
    }
}
