package o4;

/** PreferencesAdapter.kt */
public final class b$a$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.internal.G e;
    public final kotlin.jvm.functions.Function1 i;

    public b$a$c(kotlin.jvm.internal.G item, kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = item;
        this.i = function1;
    }

    public final x5.e a(int value) {
        kotlin.jvm.internal.G item = this.e;
        Integer integer = Integer.valueOf(value);
        item.e = integer;
        kotlin.jvm.functions.Function1 function1 = this.i;
        Integer integer2 = Integer.valueOf(value);
        Object object = function1.invoke((Object) integer2);
        return (x5.e) object;
    }

    public Object invoke(Object object) {
        Number number = (Number) object;
        int value = number.intValue();
        x5.e item = this.a(value);
        return item;
    }
}
