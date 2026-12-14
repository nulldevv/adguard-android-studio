package N4;

/** SearchHandlers.kt */
public final class i extends N4.U {
    public final android.widget.EditText f;

    public i(android.widget.EditText searchView) {
        super();
        kotlin.jvm.internal.p.g((Object) searchView, "searchView");
        this.f = searchView;
    }

    public final void j(kotlin.jvm.functions.Function1 filterAction) {
        kotlin.jvm.internal.p.g((Object) filterAction, "filterAction");
        android.widget.EditText editText = this.f;
        N4.i$a item = new N4.i$a(filterAction);
        ((android.widget.TextView) editText).addTextChangedListener((android.text.TextWatcher) item);
    }

    public final kotlin.jvm.functions.Function1 k() {
        return this.c();
    }

    public final String l() {
        android.widget.EditText editText = this.f;
        android.text.Editable editable = editText.getText();
        if (editable == null) {
            return null;
        }
        String text = editable.toString();
        return text;
    }

    public final kotlin.jvm.functions.Function2 m() {
        return this.d();
    }

    public final N4.h n() {
        return this.e();
    }

    public final kotlin.jvm.functions.Function1 o() {
        return this.f();
    }

    public final N4.j p() {
        return this.g();
    }
}
