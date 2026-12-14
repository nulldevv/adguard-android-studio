package r4;

/** TvTabSubMenu.kt */
public final class c extends r4.a implements android.view.SubMenu {
    public final android.view.MenuItem c;

    public c(android.view.MenuItem item, android.content.Context context) {
        super(context);
        kotlin.jvm.internal.p.f((Object) item, "item");
        kotlin.jvm.internal.p.f((Object) context, "context");
        this.c = item;
    }

    public void clearHeader() {

    }

    public android.view.MenuItem getItem() {
        return this.c;
    }

    public android.view.SubMenu setHeaderIcon(int value) {
        return this;
    }

    public android.view.SubMenu setHeaderIcon(android.graphics.drawable.Drawable drawable) {
        return this;
    }

    public android.view.SubMenu setHeaderTitle(int value) {
        return this;
    }

    public android.view.SubMenu setHeaderTitle(CharSequence charSequence) {
        return this;
    }

    public android.view.SubMenu setHeaderView(android.view.View view) {
        return this;
    }

    public android.view.SubMenu setIcon(int value) {
        return this;
    }

    public android.view.SubMenu setIcon(android.graphics.drawable.Drawable drawable) {
        return this;
    }
}
