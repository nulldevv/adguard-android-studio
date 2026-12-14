package W3;

/** R8$$SyntheticClass */
public final class d implements android.view.View.OnClickListener {
    public final B6.a e;
    public final W3.e i;
    public final int j;
    public final int k;
    public final kotlin.jvm.functions.Function1 l;

    public d(B6.a item, W3.e item2, int value, int value2, kotlin.jvm.functions.Function1 function1) {
        this.e = item;
        this.i = item2;
        this.j = value;
        this.k = value2;
        this.l = function1;
    }

    public final void onClick(android.view.View view) {
        B6.a item = this.e;
        W3.e item2 = this.i;
        int value = this.j;
        int value2 = this.k;
        kotlin.jvm.functions.Function1 function1 = this.l;
        W3.e.c(item, item2, value, value2, function1, view);
    }
}
