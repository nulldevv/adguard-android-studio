package a8;

/** AbstractSignatureParts.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final a8.q e;
    public final a8.e[] i;

    public a$b(a8.q item, a8.e[] array) {
        super(1);
        this.e = item;
        this.i = array;
    }

    public final a8.e a(int value) {
        a8.q item = this.e;
        if (item == null) {
            a8.e[] array = this.i;
            if (value < 0) {
                a8.e$a item2 = a8.e.e;
                return item2.a();
            }
            int value2 = f7.i.M((Object[]) array);
            if (value > value2) {
                a8.e$a item3 = a8.e.e;
                return item3.a();
            }
            a8.e item4 = array[value];
            return item4;
        }
        java.util.Map map = item.a();
        if (map == null) {
            a8.e[] array2 = this.i;
            if (value < 0) {
                a8.e$a item5 = a8.e.e;
                return item5.a();
            }
            int value3 = f7.i.M((Object[]) array2);
            if (value > value3) {
                a8.e$a item6 = a8.e.e;
                return item6.a();
            }
            a8.e item7 = array2[value];
            return item7;
        }
        Integer integer = Integer.valueOf(value);
        Object object = map.get((Object) integer);
        a8.e item8 = (a8.e) object;
        if (item8 != null) {
            return item8;
        }
        a8.e[] array3 = this.i;
        if (value < 0) {
            a8.e$a item9 = a8.e.e;
            return item9.a();
        }
        int value4 = f7.i.M((Object[]) array3);
        if (value > value4) {
            a8.e$a item10 = a8.e.e;
            return item10.a();
        }
        a8.e item11 = array3[value];
        return item11;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        a8.e item = this.a(value);
        return item;
    }
}
