package r3;

/** PreferencesAdapter.kt */
public final class b$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.F e;
    public final kotlin.jvm.functions.Function1 i;

    public b$a$c(kotlin.jvm.internal.F item, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = function1;
    }

    public final t4.e a(int value) {
        kotlin.jvm.internal.F item = this.e;
        Integer integer = Integer.valueOf(value);
        item.e = integer;
        kotlin.jvm.functions.Function1 function1 = this.i;
        Integer integer2 = Integer.valueOf(value);
        Object object = function1.invoke((Object) integer2);
        return (t4.e) object;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        t4.e item = this.a(value);
        return item;
    }
}
