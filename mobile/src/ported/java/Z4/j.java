package Z4;

/** R8$$SyntheticClass */
public final class j implements android.view.View.OnClickListener {
    public final t7.a e;
    public final Z4.k i;
    public final int j;
    public final int k;
    public final kotlin.jvm.functions.Function1 l;

    public j(t7.a item, Z4.k item2, int value, int value2, kotlin.jvm.functions.Function1 function1) {
        this.e = item;
        this.i = item2;
        this.j = value;
        this.k = value2;
        this.l = function1;
    }

    public final void onClick(android.view.View view) {
        t7.a item = this.e;
        Z4.k item2 = this.i;
        int value = this.j;
        int value2 = this.k;
        kotlin.jvm.functions.Function1 function1 = this.l;
        Z4.k.j(item, item2, value, value2, function1, view);
    }
}
