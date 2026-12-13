package p115L4;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.MenuRes;
import androidx.appcompat.widget.PopupMenu;
import androidx.core.view.GravityCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.ContextExtensions2;
import java.util.HashMap;
import java.util.Map;
import p323e7.Unit;
import p363i3.C8495b;
import p488t7.InterfaceC10177a;
import p538y3.StyleExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L4.e, reason: use source file name */
/* JADX INFO: compiled from: PopupPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\r\u001a\u00020\u000b2\b\b\u0001\u0010\b\u001a\u00020\u00042\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\u0004*\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017R0\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u0018j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n`\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001aR*\u0010#\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b\u0010\u0010\u001c\u0012\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006$"}, m34209d2 = {"LL4/e;", "", "Landroid/view/View;", "anchor", "", "menuId", "<init>", "(Landroid/view/View;I)V", "id", "Lkotlin/Function1;", "LL4/c;", "Le7/E;", "itemBlock", "c", "(ILkotlin/jvm/functions/Function1;)V", "LL4/b;", DateTokenConverter.CONVERTER_KEY, "()LL4/b;", "Landroid/content/Context;", "b", "(Landroid/content/Context;)I", "a", "Landroid/view/View;", "I", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "items", "Ljava/lang/Integer;", "getPopupGravity", "()Ljava/lang/Integer;", "f", "(Ljava/lang/Integer;)V", "getPopupGravity$annotations", "()V", "popupGravity", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PopupPackager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final View anchor;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int menuId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HashMap<Integer, PopupItem> items;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public Integer popupGravity;

    public PopupPackager(View anchor, @MenuRes int i10) {
        Intrinsics3.m34267g(anchor, "anchor");
        this.anchor = anchor;
        this.menuId = i10;
        this.items = new HashMap<>();
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m7706e(PopupItem item, MenuItem it) {
        Intrinsics3.m34267g(item, "$item");
        Intrinsics3.m34267g(it, "it");
        InterfaceC10177a<Unit> interfaceC10177aM7699c = item.m7699c();
        if (interfaceC10177aM7699c == null) {
            return true;
        }
        interfaceC10177aM7699c.invoke();
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final int m7707b(Context context) {
        int iIntValue;
        Integer num = this.popupGravity;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(C8495b.f33110a1, typedValue, true)) {
                typedValue = null;
            }
            Integer numValueOf = typedValue != null ? Integer.valueOf(typedValue.data) : null;
            iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        }
        return (iIntValue == 0 || iIntValue != 1) ? GravityCompat.END : GravityCompat.START;
    }

    /* JADX INFO: renamed from: c */
    public final void m7708c(@IdRes int id, Function1<? super PopupItem, Unit> itemBlock) {
        Intrinsics3.m34267g(itemBlock, "itemBlock");
        PopupItem popupItem = new PopupItem(id);
        itemBlock.invoke(popupItem);
        this.items.put(Integer.valueOf(id), popupItem);
    }

    /* JADX INFO: renamed from: d */
    public final PopupInterface2 m7709d() {
        Context context = this.anchor.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Context contextM40393a = StyleExtensions.m40393a(context, C8495b.f33092S);
        Context context2 = this.anchor.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        Context contextM23985e = ContextExtensions2.m23985e(contextM40393a, context2, C8495b.f33088Q);
        PopupMenu popupMenu = new PopupMenu(contextM23985e, this.anchor);
        popupMenu.inflate(this.menuId);
        popupMenu.setGravity(m7707b(contextM23985e));
        popupMenu.setForceShowIcon(true);
        for (Map.Entry<Integer, PopupItem> entry : this.items.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            final PopupItem value = entry.getValue();
            MenuItem menuItemFindItem = popupMenu.getMenu().findItem(iIntValue);
            if (menuItemFindItem != null) {
                Intrinsics3.m34264d(menuItemFindItem);
                menuItemFindItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: L4.d
                    @Override // android.view.MenuItem.OnMenuItemClickListener
                    public final boolean onMenuItemClick(MenuItem menuItem) {
                        return PopupPackager.m7706e(value, menuItem);
                    }
                });
                CharSequence title = value.getTitle();
                if (title != null) {
                    menuItemFindItem.setTitle(title);
                }
                Drawable icon = value.getIcon();
                if (icon != null) {
                    menuItemFindItem.setIcon(icon);
                }
                Integer num = value.getAndroidx.constraintlayout.core.motion.utils.TypedValues.Custom.S_COLOR java.lang.String();
                if (num != null) {
                    int iIntValue2 = num.intValue();
                    SpannableString spannableString = new SpannableString(menuItemFindItem.getTitle());
                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(iIntValue2);
                    CharSequence title2 = menuItemFindItem.getTitle();
                    spannableString.setSpan(foregroundColorSpan, 0, title2 != null ? title2.length() : 0, 0);
                    menuItemFindItem.setTitle(spannableString);
                }
                menuItemFindItem.setVisible(value.getShow());
            }
        }
        return new PopupInterface(popupMenu);
    }

    /* JADX INFO: renamed from: f */
    public final void m7710f(Integer num) {
        this.popupGravity = num;
    }
}
