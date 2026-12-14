package G4;

/** TvDialog.kt */
public final class a implements y4.d {
    public t7.a e;

    public a() {}

    public void dismiss() {
        t7.a item = this.e;
        if (item == null) {
            this.e = null;
            return;
        }
        item.invoke();
        this.e = null;
    }
}
