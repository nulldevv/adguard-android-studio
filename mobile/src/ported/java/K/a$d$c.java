package K;

/** IconsProvider.kt */
public final class a$d$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final kotlin.jvm.functions.Function1 e;

    public a$d$c(kotlin.jvm.functions.Function1 function1) {
        super(1);
        this.e = function1;
    }

    public final void a(E5.b item) {
        kotlin.jvm.functions.Function1 function1 = this.e;
        if (item == null) {
            function1.invoke((Object) null);
            return;
        }
        android.graphics.drawable.Drawable drawable = item.a();
        function1.invoke((Object) drawable);
    }

    public Object invoke(Object object) {
        E5.b item = (E5.b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
