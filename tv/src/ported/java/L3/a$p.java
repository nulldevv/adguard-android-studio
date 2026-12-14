package L3;

/** AbstractRecyclerPackager.kt */
public final class a$p extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final L3.a e;

    public a$p(L3.a item) {
        super(2);
        this.e = item;
    }

    public final Boolean a(L3.p item, int value) {
        kotlin.jvm.internal.p.f((Object) item, "$this$$receiver");
        L3.a item2 = this.e;
        L3.f item3 = L3.a.b(item2);
        if (item3 == null) {
            return Boolean.valueOf(false);
        }
        kotlin.jvm.functions.Function2 function2 = item3.f();
        if (function2 == null) {
            return Boolean.valueOf(false);
        }
        L3.a item4 = this.e;
        L3.e item5 = L3.a.a(item4);
        boolean flag = ((L3.i) item5).a();
        if (!flag) {
            Integer integer = Integer.valueOf(value);
            Object object = function2.invoke((Object) item, (Object) integer);
            Boolean item6 = (Boolean) object;
            boolean flag2 = item6.booleanValue();
            return Boolean.valueOf(flag2);
        }
        int value2 = (value + -1);
        Integer integer2 = Integer.valueOf(value2);
        Object object2 = function2.invoke((Object) item, (Object) integer2);
        Boolean item7 = (Boolean) object2;
        boolean flag3 = item7.booleanValue();
        return Boolean.valueOf(flag3);
    }

    public Object invoke(Object object, Object object2) {
        L3.p item = (L3.p) object;
        Number number = (Number) object2;
        int value = number.intValue();
        Boolean item2 = this.a(item, value);
        return item2;
    }
}
