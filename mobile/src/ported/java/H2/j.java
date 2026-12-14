package H2;

/** R8$$SyntheticClass */
public final class j implements android.view.View.OnClickListener {
    public final H2.l e;
    public final kotlin.jvm.functions.Function1 i;

    public j(H2.l item, kotlin.jvm.functions.Function1 function1) {
        this.e = item;
        this.i = function1;
    }

    public final void onClick(android.view.View view) {
        H2.l item = this.e;
        kotlin.jvm.functions.Function1 function1 = this.i;
        H2.l.b(item, function1, view);
    }
}
