package T8;

/** SafeCollector.common.kt */
public final class r$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final T8.p e;

    public r$a(T8.p item) {
        super(2);
        this.e = item;
    }

    public final Integer a(int value, j7.g$b item) {
        j7.g$c item2 = item.getKey();
        T8.p item3 = this.e;
        j7.g item4 = item3.i;
        j7.g$b item5 = item4.get(item2);
        P8.n0$b item6 = P8.n0.d;
        if (item2 == item6) {
            P8.n0 item7 = (P8.n0) item5;
            kotlin.jvm.internal.p.e((Object) item, "null cannot be cast to non-null type kotlinx.coroutines.Job");
            P8.n0 item8 = (P8.n0) item;
            P8.n0 item9 = T8.r.b(item8, item7);
            if (item9 != item7) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of ");
                stringBuilder.append((Object) item9);
                stringBuilder.append(", expected child of ");
                stringBuilder.append((Object) item7);
                stringBuilder.append(".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use \'channelFlow\' builder instead of \'flow\'");
                String text = stringBuilder.toString();
                String text2 = text.toString();
                IllegalStateException illegalStateException = new IllegalStateException(text2);
                throw illegalStateException;
            }
            if (item7 != null) {
                int value2 = (value + 1);
                return Integer.valueOf(value2);
            }
            return Integer.valueOf(value);
        }
        if (item == item5) {
            int value3 = (value + 1);
            return Integer.valueOf(value3);
        }
        return Integer.valueOf(-2147483648);
    }

    public Object invoke(Object object, Object object2) {
        Number number = (Number) object;
        int value = number.intValue();
        j7.g$b item = (j7.g$b) object2;
        Integer integer = this.a(value, item);
        return integer;
    }
}
