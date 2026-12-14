package i7;

/** AbstractSignatureParts.kt */
public final class a$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final i7.q e;
    public final i7.e[] i;

    public a$b(i7.q item, i7.e[] array) {
        super(1);
        this.e = item;
        this.i = array;
    }

    public final i7.e a(int value) {
        i7.q item = this.e;
        if (item == null) {
            i7.e[] array = this.i;
            if (value < 0) {
                i7.e$a item2 = i7.e.e;
                return item2.a();
            }
            int value2 = n6.i.M((Object[]) array);
            if (value > value2) {
                i7.e$a item3 = i7.e.e;
                return item3.a();
            }
            i7.e item4 = array[value];
            return item4;
        }
        java.util.Map map = item.a();
        if (map == null) {
            i7.e[] array2 = this.i;
            if (value < 0) {
                i7.e$a item5 = i7.e.e;
                return item5.a();
            }
            int value3 = n6.i.M((Object[]) array2);
            if (value > value3) {
                i7.e$a item6 = i7.e.e;
                return item6.a();
            }
            i7.e item7 = array2[value];
            return item7;
        }
        Integer integer = Integer.valueOf(value);
        Object object = map.get((Object) integer);
        i7.e item8 = (i7.e) object;
        if (item8 != null) {
            return item8;
        }
        i7.e[] array3 = this.i;
        if (value < 0) {
            i7.e$a item9 = i7.e.e;
            return item9.a();
        }
        int value4 = n6.i.M((Object[]) array3);
        if (value > value4) {
            i7.e$a item10 = i7.e.e;
            return item10.a();
        }
        i7.e item11 = array3[value];
        return item11;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        i7.e item = this.a(value);
        return item;
    }
}
