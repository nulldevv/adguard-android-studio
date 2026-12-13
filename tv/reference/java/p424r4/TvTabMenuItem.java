package p424r4;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.view.ActionProvider;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.content.res.AppCompatResources;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: r4.b, reason: use source file name */
/* JADX INFO: compiled from: TvTabMenuItem.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\f\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\rJ\u0019\u0010\u0010\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0010\u001a\u00020\u00012\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0012J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00012\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0011J\u0011\u0010\u0016\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0014J\u0019\u0010\u0019\u001a\u00020\u00012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u0019\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\u0012J\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u0017H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u00012\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020\u00012\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00012\u0006\u0010%\u001a\u00020$H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020$H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\u00012\u0006\u0010&\u001a\u00020$H\u0016¢\u0006\u0004\b-\u0010*J\u000f\u0010.\u001a\u00020$H\u0016¢\u0006\u0004\b.\u0010,J\u0017\u00101\u001a\u00020\u00012\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020/H\u0016¢\u0006\u0004\b3\u00104J\u0017\u00106\u001a\u00020\u00012\u0006\u00105\u001a\u00020/H\u0016¢\u0006\u0004\b6\u00102J\u000f\u00107\u001a\u00020/H\u0016¢\u0006\u0004\b7\u00104J\u0017\u00109\u001a\u00020\u00012\u0006\u00108\u001a\u00020/H\u0016¢\u0006\u0004\b9\u00102J\u000f\u0010:\u001a\u00020/H\u0016¢\u0006\u0004\b:\u00104J\u0017\u0010<\u001a\u00020\u00012\u0006\u0010;\u001a\u00020/H\u0016¢\u0006\u0004\b<\u00102J\u000f\u0010=\u001a\u00020/H\u0016¢\u0006\u0004\b=\u00104J\u000f\u0010>\u001a\u00020/H\u0016¢\u0006\u0004\b>\u00104J\u0011\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\b@\u0010AJ\u0019\u0010D\u001a\u00020\u00012\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ\u0011\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010K\u001a\u00020J2\u0006\u0010I\u001a\u00020\u0004H\u0016¢\u0006\u0004\bK\u0010LJ\u0017\u0010M\u001a\u00020\u00012\u0006\u0010I\u001a\u00020\u0004H\u0016¢\u0006\u0004\bM\u0010\u0012J\u0019\u0010P\u001a\u00020\u00012\b\u0010O\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bP\u0010QJ\u0017\u0010P\u001a\u00020\u00012\u0006\u0010R\u001a\u00020\u0004H\u0016¢\u0006\u0004\bP\u0010\u0012J\u0011\u0010S\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bS\u0010TJ\u0019\u0010W\u001a\u00020\u00012\b\u0010V\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bW\u0010XJ\u0011\u0010Y\u001a\u0004\u0018\u00010UH\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020/H\u0016¢\u0006\u0004\b[\u00104J\u000f\u0010\\\u001a\u00020/H\u0016¢\u0006\u0004\b\\\u00104J\u000f\u0010]\u001a\u00020/H\u0016¢\u0006\u0004\b]\u00104J\u0019\u0010`\u001a\u00020\u00012\b\u0010_\u001a\u0004\u0018\u00010^H\u0016¢\u0006\u0004\b`\u0010aR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bb\u0010cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010eR\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010eR\u0018\u0010\t\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010k\u001a\u0004\u0018\u00010\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010iR\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0016\u0010&\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010qR\u0016\u00108\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010;\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010t¨\u0006v"}, m19802d2 = {"Lr4/b;", "Landroid/view/MenuItem;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "itemId", "groupId", "order", "", "title", "<init>", "(Landroid/content/Context;IIILjava/lang/CharSequence;)V", "getItemId", "()I", "getGroupId", "getOrder", "setTitle", "(Ljava/lang/CharSequence;)Landroid/view/MenuItem;", "(I)Landroid/view/MenuItem;", "getTitle", "()Ljava/lang/CharSequence;", "setTitleCondensed", "getTitleCondensed", "Landroid/graphics/drawable/Drawable;", "icon", "setIcon", "(Landroid/graphics/drawable/Drawable;)Landroid/view/MenuItem;", "iconRes", "getIcon", "()Landroid/graphics/drawable/Drawable;", "Landroid/content/Intent;", "intent", "setIntent", "(Landroid/content/Intent;)Landroid/view/MenuItem;", "getIntent", "()Landroid/content/Intent;", "", "numericChar", "alphaChar", "setShortcut", "(CC)Landroid/view/MenuItem;", "setNumericShortcut", "(C)Landroid/view/MenuItem;", "getNumericShortcut", "()C", "setAlphabeticShortcut", "getAlphabeticShortcut", "", "checkable", "setCheckable", "(Z)Landroid/view/MenuItem;", "isCheckable", "()Z", "checked", "setChecked", "isChecked", "visible", "setVisible", "isVisible", "enabled", "setEnabled", "isEnabled", "hasSubMenu", "Landroid/view/SubMenu;", "getSubMenu", "()Landroid/view/SubMenu;", "Landroid/view/MenuItem$OnMenuItemClickListener;", "menuItemClickListener", "setOnMenuItemClickListener", "(Landroid/view/MenuItem$OnMenuItemClickListener;)Landroid/view/MenuItem;", "Landroid/view/ContextMenu$ContextMenuInfo;", "getMenuInfo", "()Landroid/view/ContextMenu$ContextMenuInfo;", "actionEnum", "Lm6/E;", "setShowAsAction", "(I)V", "setShowAsActionFlags", "Landroid/view/View;", "view", "setActionView", "(Landroid/view/View;)Landroid/view/MenuItem;", "resId", "getActionView", "()Landroid/view/View;", "Landroid/view/ActionProvider;", "actionProvider", "setActionProvider", "(Landroid/view/ActionProvider;)Landroid/view/MenuItem;", "getActionProvider", "()Landroid/view/ActionProvider;", "expandActionView", "collapseActionView", "isActionViewExpanded", "Landroid/view/MenuItem$OnActionExpandListener;", "listener", "setOnActionExpandListener", "(Landroid/view/MenuItem$OnActionExpandListener;)Landroid/view/MenuItem;", "a", "Landroid/content/Context;", "b", "I", "c", DateTokenConverter.CONVERTER_KEY, "e", "Ljava/lang/CharSequence;", "f", "titleCondensed", "g", "Landroid/graphics/drawable/Drawable;", "h", "Landroid/content/Intent;", IntegerTokenConverter.CONVERTER_KEY, "C", "j", "k", "Z", "l", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvTabMenuItem implements MenuItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int itemId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int groupId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int order;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public CharSequence title;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public CharSequence titleCondensed;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Drawable icon;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Intent intent;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public char numericChar;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public char alphaChar;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean visible;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean enabled;

    public TvTabMenuItem(Context context, int i9, int i10, int i11, CharSequence charSequence) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
        this.itemId = i9;
        this.groupId = i10;
        this.order = i11;
        this.title = charSequence;
    }

    @Override // android.view.MenuItem
    public boolean collapseActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean expandActionView() {
        return false;
    }

    @Override // android.view.MenuItem
    public ActionProvider getActionProvider() {
        return null;
    }

    @Override // android.view.MenuItem
    public View getActionView() {
        return null;
    }

    @Override // android.view.MenuItem
    public char getAlphabeticShortcut() {
        return this.alphaChar;
    }

    @Override // android.view.MenuItem
    public int getGroupId() {
        return this.groupId;
    }

    @Override // android.view.MenuItem
    public Drawable getIcon() {
        return this.icon;
    }

    @Override // android.view.MenuItem
    public Intent getIntent() {
        return this.intent;
    }

    @Override // android.view.MenuItem
    public int getItemId() {
        return this.itemId;
    }

    @Override // android.view.MenuItem
    public ContextMenu.ContextMenuInfo getMenuInfo() {
        return null;
    }

    @Override // android.view.MenuItem
    public char getNumericShortcut() {
        return this.numericChar;
    }

    @Override // android.view.MenuItem
    public int getOrder() {
        return this.order;
    }

    @Override // android.view.MenuItem
    public SubMenu getSubMenu() {
        return null;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitle() {
        return this.title;
    }

    @Override // android.view.MenuItem
    public CharSequence getTitleCondensed() {
        return this.titleCondensed;
    }

    @Override // android.view.MenuItem
    public boolean hasSubMenu() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isActionViewExpanded() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isCheckable() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isChecked() {
        return false;
    }

    @Override // android.view.MenuItem
    public boolean isEnabled() {
        return this.enabled;
    }

    @Override // android.view.MenuItem
    public boolean isVisible() {
        return this.visible;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(View view) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setAlphabeticShortcut(char alphaChar) {
        this.alphaChar = alphaChar;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setEnabled(boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(Drawable icon) {
        this.icon = icon;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIntent(Intent intent) {
        this.intent = intent;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setNumericShortcut(char numericChar) {
        this.numericChar = numericChar;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setShortcut(char numericChar, char alphaChar) {
        this.numericChar = numericChar;
        this.alphaChar = alphaChar;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(CharSequence title) {
        this.title = title;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitleCondensed(CharSequence title) {
        this.titleCondensed = title;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setVisible(boolean visible) {
        this.visible = visible;
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionView(int resId) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setIcon(int iconRes) {
        if (iconRes == 0) {
            return this;
        }
        this.icon = AppCompatResources.getDrawable(this.context, iconRes);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setTitle(int title) {
        this.title = this.context.getString(title);
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setActionProvider(ActionProvider actionProvider) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setCheckable(boolean checkable) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setChecked(boolean checked) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnActionExpandListener(MenuItem.OnActionExpandListener listener) {
        return this;
    }

    @Override // android.view.MenuItem
    public MenuItem setOnMenuItemClickListener(MenuItem.OnMenuItemClickListener menuItemClickListener) {
        return this;
    }

    @Override // android.view.MenuItem
    public void setShowAsAction(int actionEnum) {
    }

    @Override // android.view.MenuItem
    public MenuItem setShowAsActionFlags(int actionEnum) {
        return this;
    }
}
