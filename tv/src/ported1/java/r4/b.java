package r4;

/** TvTabMenuItem.kt */
public final class b implements android.view.MenuItem {
    public final android.content.Context a;
    public final int b;
    public final int c;
    public final int d;
    public CharSequence e;
    public CharSequence f;
    public android.graphics.drawable.Drawable g;
    public android.content.Intent h;
    public char i;
    public char j;
    public boolean k;
    public boolean l;

    public b(android.content.Context context, int value, int value2, int value3, CharSequence charSequence) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        this.a = context;
        this.b = value;
        this.c = value2;
        this.d = value3;
        this.e = charSequence;
    }

    public boolean collapseActionView() {
        return false;
    }

    public boolean expandActionView() {
        return false;
    }

    public android.view.ActionProvider getActionProvider() {
        return null;
    }

    public android.view.View getActionView() {
        return null;
    }

    public char getAlphabeticShortcut() {
        return this.j;
    }

    public int getGroupId() {
        return this.c;
    }

    public android.graphics.drawable.Drawable getIcon() {
        return this.g;
    }

    public android.content.Intent getIntent() {
        return this.h;
    }

    public int getItemId() {
        return this.b;
    }

    public android.view.ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    public char getNumericShortcut() {
        return this.i;
    }

    public int getOrder() {
        return this.d;
    }

    public android.view.SubMenu getSubMenu() {
        return null;
    }

    public CharSequence getTitle() {
        return this.e;
    }

    public CharSequence getTitleCondensed() {
        return this.f;
    }

    public boolean hasSubMenu() {
        return false;
    }

    public boolean isActionViewExpanded() {
        return false;
    }

    public boolean isCheckable() {
        return false;
    }

    public boolean isChecked() {
        return false;
    }

    public boolean isEnabled() {
        return this.l;
    }

    public boolean isVisible() {
        return this.k;
    }

    public android.view.MenuItem setActionProvider(android.view.ActionProvider actionProvider) {
        return this;
    }

    public android.view.MenuItem setActionView(int value) {
        return this;
    }

    public android.view.MenuItem setActionView(android.view.View view) {
        return this;
    }

    public android.view.MenuItem setAlphabeticShortcut(char value) {
        this.j = value;
        return this;
    }

    public android.view.MenuItem setCheckable(boolean flag) {
        return this;
    }

    public android.view.MenuItem setChecked(boolean flag) {
        return this;
    }

    public android.view.MenuItem setEnabled(boolean flag) {
        this.l = flag;
        return this;
    }

    public android.view.MenuItem setIcon(int value) {
        if (value != 0) {
            android.content.Context context = this.a;
            android.graphics.drawable.Drawable drawable = androidx.appcompat.content.res.AppCompatResources.getDrawable(context, value);
            this.g = drawable;
            return this;
        }
        return this;
    }

    public android.view.MenuItem setIcon(android.graphics.drawable.Drawable drawable) {
        this.g = drawable;
        return this;
    }

    public android.view.MenuItem setIntent(android.content.Intent intent) {
        this.h = intent;
        return this;
    }

    public android.view.MenuItem setNumericShortcut(char value) {
        this.i = value;
        return this;
    }

    public android.view.MenuItem setOnActionExpandListener(android.view.MenuItem.OnActionExpandListener onActionExpandListener) {
        return this;
    }

    public android.view.MenuItem setOnMenuItemClickListener(android.view.MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        return this;
    }

    public android.view.MenuItem setShortcut(char value, char value2) {
        this.i = value;
        this.j = value2;
        return this;
    }

    public void setShowAsAction(int value) {

    }

    public android.view.MenuItem setShowAsActionFlags(int value) {
        return this;
    }

    public android.view.MenuItem setTitle(int value) {
        android.content.Context context = this.a;
        String text = context.getString(value);
        this.e = text;
        return this;
    }

    public android.view.MenuItem setTitle(CharSequence charSequence) {
        this.e = charSequence;
        return this;
    }

    public android.view.MenuItem setTitleCondensed(CharSequence charSequence) {
        this.f = charSequence;
        return this;
    }

    public android.view.MenuItem setVisible(boolean flag) {
        this.k = flag;
        return this;
    }
}
