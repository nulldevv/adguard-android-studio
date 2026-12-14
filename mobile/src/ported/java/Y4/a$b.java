package Y4;

/** LiveData.kt */
public final class a$b extends kotlin.jvm.internal.r implements t7.a {
    public final B3.b e;
    public final kotlin.jvm.functions.Function1 i;
    public final Object j;

    public a$b(B3.b item, kotlin.jvm.functions.Function1 function1, Object object) {
        super(0);
        this.e = item;
        this.i = function1;
        this.j = object;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        B3.b item = this.e;
        B3.c item2 = item.b();
        B3.d item3 = (B3.d) item2;
        B3.d item4 = B3.d.Destroyed;
        if (item3 == item4) {
            return;
        }
        B3.d item5 = B3.d.Paused;
        if (item3 != item5) {
            kotlin.jvm.functions.Function1 function1 = this.i;
            Object object = this.j;
            function1.invoke(object);
            return;
        }
    }
}
