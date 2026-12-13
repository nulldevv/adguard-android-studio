package p115L4;

import androidx.appcompat.widget.PopupMenu;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L4.a, reason: use source file name */
/* JADX INFO: compiled from: PopupInterface.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LL4/a;", "LL4/b;", "Landroidx/appcompat/widget/PopupMenu;", "menu", "<init>", "(Landroidx/appcompat/widget/PopupMenu;)V", "Le7/E;", "show", "()V", "a", "Landroidx/appcompat/widget/PopupMenu;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PopupInterface implements PopupInterface2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final PopupMenu menu;

    public PopupInterface(PopupMenu menu) {
        Intrinsics3.m34267g(menu, "menu");
        this.menu = menu;
    }

    @Override // p115L4.PopupInterface2
    public void show() {
        this.menu.show();
    }
}
