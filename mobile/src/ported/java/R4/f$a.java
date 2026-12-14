package R4;

/** SwipeBackground.kt */
public final class f$a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final R4.f a(android.graphics.drawable.Drawable drawable, R4.h item, boolean flag, android.view.View itemView) {
        kotlin.jvm.internal.p.g((Object) itemView, "itemView");
        if (drawable == null) {
            if (item == null) {
                int value = itemView.getLeft();
                int value2 = itemView.getTop();
                int value3 = itemView.getRight();
                int value4 = itemView.getBottom();
                android.graphics.Rect rect = new android.graphics.Rect(value, value2, value3, value4);
                return new R4.f((android.graphics.drawable.Drawable) null, (R4.h) null, flag, rect);
            }
            R4.h item2 = item.b();
            int value5 = itemView.getLeft();
            int value6 = itemView.getTop();
            int value7 = itemView.getRight();
            int value8 = itemView.getBottom();
            android.graphics.Rect rect2 = new android.graphics.Rect(value5, value6, value7, value8);
            return new R4.f((android.graphics.drawable.Drawable) null, item2, flag, rect2);
        }
        android.graphics.drawable.Drawable drawable2 = com.adguard.mobile.multikit.common.ui.extension.g.a(drawable);
        if (item == null) {
            int value9 = itemView.getLeft();
            int value10 = itemView.getTop();
            int value11 = itemView.getRight();
            int value12 = itemView.getBottom();
            android.graphics.Rect rect3 = new android.graphics.Rect(value9, value10, value11, value12);
            return new R4.f(drawable2, (R4.h) null, flag, rect3);
        }
        R4.h item3 = item.b();
        int value13 = itemView.getLeft();
        int value14 = itemView.getTop();
        int value15 = itemView.getRight();
        int value16 = itemView.getBottom();
        android.graphics.Rect rect4 = new android.graphics.Rect(value13, value14, value15, value16);
        return new R4.f(drawable2, item3, flag, rect4);
    }
}
