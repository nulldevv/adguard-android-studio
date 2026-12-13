package androidx.window.layout;

import android.graphics.Point;
import android.view.Display;
import androidx.annotation.RequiresApi;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.window.layout.DisplayCompatHelperApi17, reason: use source file name */
/* JADX INFO: compiled from: DisplayCompatHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(17)
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Landroidx/window/layout/DisplayCompatHelperApi17;", "", "<init>", "()V", "Landroid/view/Display;", "display", "Landroid/graphics/Point;", "point", "Le7/E;", "getRealSize", "(Landroid/view/Display;Landroid/graphics/Point;)V", "window_release"}, m34210k = 1, m34211mv = {1, 6, 0})
public final class DisplayCompatHelper {
    public static final DisplayCompatHelper INSTANCE = new DisplayCompatHelper();

    private DisplayCompatHelper() {
    }

    public final void getRealSize(Display display, Point point) {
        Intrinsics3.m34267g(display, "display");
        Intrinsics3.m34267g(point, "point");
        display.getRealSize(point);
    }
}
