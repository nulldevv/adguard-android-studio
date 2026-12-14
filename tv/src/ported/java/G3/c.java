package G3;

/** TvDialog.kt */
public final class c implements z3.c {
    public B6.a e;

    public c() {}

    public final void c(B6.a item) {
        this.e = item;
    }

    public void dismiss() {
        B6.a item = this.e;
        if (item == null) {
            this.e = null;
            return;
        }
        item.invoke();
        this.e = null;
    }
}
