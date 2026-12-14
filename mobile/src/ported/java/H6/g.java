package H6;

/** ListItemSpanFactory.java */
public class g implements F6.s {
    public g() {}

    public Object a(F6.g item, F6.q item2) {
        G6.b$a item3 = G6.b$a.BULLET;
        F6.o item4 = G6.b.a;
        Object object = item4.c(item2);
        if (item3 != object) {
            StringBuilder stringBuilder = new StringBuilder();
            F6.o item5 = G6.b.c;
            Object object2 = item5.c(item2);
            String text = String.valueOf(object2);
            stringBuilder.append(text);
            stringBuilder.append(".");
            stringBuilder.append((char) 160);
            String text2 = stringBuilder.toString();
            G6.c item6 = item.e();
            I6.h item7 = new I6.h(item6, text2);
            return item7;
        }
        G6.c item8 = item.e();
        F6.o item9 = G6.b.b;
        Object object3 = item9.c(item2);
        Integer integer = (Integer) object3;
        int value = integer.intValue();
        I6.b item10 = new I6.b(item8, value);
        return item10;
    }
}
