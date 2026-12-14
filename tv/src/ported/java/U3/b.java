package U3;

/** ViewColorStrategyExtensions.kt */
public final class b {
    private b() {}

    public static final void a(android.widget.ImageView imageView, U3.a item) {
        kotlin.jvm.internal.p.f((Object) imageView, "<this>");
        U3.a item2 = U3.a.GrayedOut;
        if (item != item2) {
            imageView.setImageTintList((android.content.res.ColorStateList) null);
            return;
        }
        android.content.Context context = ((android.view.View) imageView).getContext();
        kotlin.jvm.internal.p.e((Object) context, "getContext(...)");
        int value = l2.b.M;
        int value2 = B2.c.a(context, value);
        android.content.res.ColorStateList colorStateList = android.content.res.ColorStateList.valueOf(value2);
        imageView.setImageTintList(colorStateList);
    }

    public static final void b(com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS, U3.a colorStrategy) {
        kotlin.jvm.internal.p.f((Object) tvConstructITS, "<this>");
        kotlin.jvm.internal.p.f((Object) colorStrategy, "colorStrategy");
        int[] array = U3.b$a.a;
        int value = ((Enum) colorStrategy).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            tvConstructITS.setTrackTintListColorByAttribute(0);
            tvConstructITS.setThumbTintListColorByAttribute(0);
            return;
        }
        if (value2 == 2) {
            int value3 = l2.b.e0;
            tvConstructITS.setTrackTintListColorByAttribute(value3);
            int value4 = l2.b.d0;
            tvConstructITS.setThumbTintListColorByAttribute(value4);
            return;
        }
    }

    public static final void c(com.adguard.mobile.multikit.common.ui.view.construct.tv.TvConstructITS tvConstructITS, boolean flag, boolean flag2, kotlin.jvm.functions.Function1 onCheckedChange) {
        kotlin.jvm.internal.p.f((Object) tvConstructITS, "<this>");
        kotlin.jvm.internal.p.f((Object) onCheckedChange, "onCheckedChange");
        U3.a item = U3.b.d(flag2);
        U3.b.b(tvConstructITS, item);
        tvConstructITS.k(flag, onCheckedChange);
    }

    public static final U3.a d(boolean flag) {
        if (!flag) {
            return U3.a.GrayedOut;
        }
        U3.a item = U3.a.Normal;
        return item;
    }
}
