package p424r4;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: renamed from: r4.a, reason: use source file name */
/* JADX INFO: compiled from: TvTabMenu.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\rJ1\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0011J/\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\t\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0016J1\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0017J/\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u0018Jg\u0010!\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0010\u0010\u001d\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u001c\u0018\u00010\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001f\u001a\u00020\u000b2\u0010\u0010 \u001a\f\u0012\u0006\b\u0001\u0012\u00020\b\u0018\u00010\u001bH\u0016¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020$2\u0006\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020$H\u0016¢\u0006\u0004\b(\u0010)J'\u0010.\u001a\u00020$2\u0006\u0010*\u001a\u00020\u000b2\u0006\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020+H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020$2\u0006\u0010*\u001a\u00020\u000b2\u0006\u00100\u001a\u00020+H\u0016¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020$2\u0006\u0010*\u001a\u00020\u000b2\u0006\u00103\u001a\u00020+H\u0016¢\u0006\u0004\b4\u00102J\u000f\u00105\u001a\u00020+H\u0016¢\u0006\u0004\b5\u00106J\u0019\u00107\u001a\u0004\u0018\u00010\b2\u0006\u0010#\u001a\u00020\u000bH\u0016¢\u0006\u0004\b7\u0010\rJ\u000f\u00108\u001a\u00020\u000bH\u0016¢\u0006\u0004\b8\u00109J\u0019\u0010;\u001a\u0004\u0018\u00010\b2\u0006\u0010:\u001a\u00020\u000bH\u0016¢\u0006\u0004\b;\u0010\rJ\u000f\u0010<\u001a\u00020$H\u0016¢\u0006\u0004\b<\u0010)J)\u0010@\u001a\u00020+2\u0006\u0010=\u001a\u00020\u000b2\b\u0010?\u001a\u0004\u0018\u00010>2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b@\u0010AJ!\u0010B\u001a\u00020+2\u0006\u0010=\u001a\u00020\u000b2\b\u0010?\u001a\u0004\u0018\u00010>H\u0016¢\u0006\u0004\bB\u0010CJ\u001f\u0010D\u001a\u00020+2\u0006\u0010#\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\bD\u0010EJ\u0017\u0010G\u001a\u00020$2\u0006\u0010F\u001a\u00020+H\u0016¢\u0006\u0004\bG\u0010HR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR'\u0010Q\u001a\u0012\u0012\u0004\u0012\u00020L0Kj\b\u0012\u0004\u0012\u00020L`M8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bI\u0010P¨\u0006R"}, m19802d2 = {"Lr4/a;", "Landroid/view/Menu;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Landroid/content/Context;)V", "", "title", "Landroid/view/MenuItem;", "add", "(Ljava/lang/CharSequence;)Landroid/view/MenuItem;", "", "titleRes", "(I)Landroid/view/MenuItem;", "groupId", "itemId", "order", "(IIILjava/lang/CharSequence;)Landroid/view/MenuItem;", "(IIII)Landroid/view/MenuItem;", "Landroid/view/SubMenu;", "addSubMenu", "(Ljava/lang/CharSequence;)Landroid/view/SubMenu;", "(I)Landroid/view/SubMenu;", "(IIILjava/lang/CharSequence;)Landroid/view/SubMenu;", "(IIII)Landroid/view/SubMenu;", "Landroid/content/ComponentName;", "caller", "", "Landroid/content/Intent;", "specifics", "intent", "flags", "outSpecificItems", "addIntentOptions", "(IIILandroid/content/ComponentName;[Landroid/content/Intent;Landroid/content/Intent;I[Landroid/view/MenuItem;)I", "id", "Lm6/E;", "removeItem", "(I)V", "removeGroup", "clear", "()V", "group", "", "checkable", "exclusive", "setGroupCheckable", "(IZZ)V", "visible", "setGroupVisible", "(IZ)V", "enabled", "setGroupEnabled", "hasVisibleItems", "()Z", "findItem", "size", "()I", "index", "getItem", "close", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "performShortcut", "(ILandroid/view/KeyEvent;I)Z", "isShortcutKey", "(ILandroid/view/KeyEvent;)Z", "performIdentifierAction", "(II)Z", "isQwerty", "setQwertyMode", "(Z)V", "a", "Landroid/content/Context;", "Ljava/util/ArrayList;", "Lr4/b;", "Lkotlin/collections/ArrayList;", "b", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "menuItems", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class TvTabMenu implements Menu {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final ArrayList<TvTabMenuItem> menuItems;

    public TvTabMenu(Context context) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
        this.menuItems = new ArrayList<>();
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList<TvTabMenuItem> m23732a() {
        return this.menuItems;
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence title) {
        TvTabMenuItem tvTabMenuItem = new TvTabMenuItem(this.context, 0, 0, 0, title);
        this.menuItems.add(tvTabMenuItem);
        return tvTabMenuItem;
    }

    @Override // android.view.Menu
    public int addIntentOptions(int groupId, int itemId, int order, ComponentName caller, Intent[] specifics, Intent intent, int flags, MenuItem[] outSpecificItems) {
        return 0;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence title) {
        return new TvTabSubMenu(new TvTabMenuItem(this.context, 0, 0, 0, title), this.context);
    }

    @Override // android.view.Menu
    public void clear() {
        this.menuItems.clear();
    }

    @Override // android.view.Menu
    public MenuItem findItem(int id) {
        Object next;
        Iterator<T> it = this.menuItems.iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((TvTabMenuItem) next).getItemId() == id) {
                return (MenuItem) next;
            }
        }
        next = null;
        return (MenuItem) next;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int index) {
        return (MenuItem) _Collections.m21926p0(this.menuItems, index);
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        ArrayList<TvTabMenuItem> arrayList = this.menuItems;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return false;
        }
        Iterator<T> it = arrayList.iterator();
        while (it.hasNext()) {
            if (((TvTabMenuItem) it.next()).getVisible()) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int keyCode, KeyEvent event) {
        return false;
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int id, int flags) {
        return false;
    }

    @Override // android.view.Menu
    public boolean performShortcut(int keyCode, KeyEvent event, int flags) {
        return false;
    }

    @Override // android.view.Menu
    public void removeGroup(int groupId) {
        ArrayList<TvTabMenuItem> arrayList = this.menuItems;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((TvTabMenuItem) obj).getGroupId() == groupId) {
                arrayList2.add(obj);
            }
        }
        this.menuItems.removeAll(arrayList2);
    }

    @Override // android.view.Menu
    public void removeItem(int id) {
        for (Object obj : this.menuItems) {
            if (((TvTabMenuItem) obj).getItemId() == id) {
                TypeIntrinsics.m19822a(this.menuItems).remove((TvTabMenuItem) obj);
            }
        }
        obj = null;
        TypeIntrinsics.m19822a(this.menuItems).remove((TvTabMenuItem) obj);
    }

    @Override // android.view.Menu
    public int size() {
        return this.menuItems.size();
    }

    @Override // android.view.Menu
    public MenuItem add(int titleRes) {
        Context context = this.context;
        TvTabMenuItem tvTabMenuItem = new TvTabMenuItem(context, 0, 0, 0, context.getString(titleRes));
        this.menuItems.add(tvTabMenuItem);
        return tvTabMenuItem;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int titleRes) {
        Context context = this.context;
        return new TvTabSubMenu(new TvTabMenuItem(context, 0, 0, 0, context.getString(titleRes)), this.context);
    }

    @Override // android.view.Menu
    public MenuItem add(int groupId, int itemId, int order, CharSequence title) {
        TvTabMenuItem tvTabMenuItem = new TvTabMenuItem(this.context, itemId, groupId, order, title);
        this.menuItems.add(tvTabMenuItem);
        return tvTabMenuItem;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int groupId, int itemId, int order, CharSequence title) {
        return new TvTabSubMenu(new TvTabMenuItem(this.context, itemId, groupId, order, title), this.context);
    }

    @Override // android.view.Menu
    public MenuItem add(int groupId, int itemId, int order, int titleRes) {
        Context context = this.context;
        TvTabMenuItem tvTabMenuItem = new TvTabMenuItem(context, itemId, groupId, order, context.getString(titleRes));
        this.menuItems.add(tvTabMenuItem);
        return tvTabMenuItem;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int groupId, int itemId, int order, int titleRes) {
        Context context = this.context;
        return new TvTabSubMenu(new TvTabMenuItem(context, itemId, groupId, order, context.getString(titleRes)), this.context);
    }

    @Override // android.view.Menu
    public void close() {
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean isQwerty) {
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int group, boolean enabled) {
    }

    @Override // android.view.Menu
    public void setGroupVisible(int group, boolean visible) {
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int group, boolean checkable, boolean exclusive) {
    }
}
