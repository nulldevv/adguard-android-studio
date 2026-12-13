package p025C4;

import android.app.Activity;
import android.view.View;
import ch.qos.logback.core.joran.action.Action;
import p323e7.Unit;
import p407m3.Bus;
import p506v3.DI;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.DialogLaunchGuard;
import p539y4.DialogThemeStrategy;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C4.c, reason: use source file name */
/* JADX INFO: compiled from: DefaultDialogPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aK\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Landroid/app/Activity;", "activity", "", Action.NAME_ATTRIBUTE, "Ly4/f;", "themeStrategy", "Landroid/view/View;", "sourceView", "Lkotlin/Function1;", "LC4/b;", "Le7/E;", "block", "Ly4/d;", "Ly4/b;", "a", "(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;)Ly4/d;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DefaultDialogPackager2 {
    /* JADX INFO: renamed from: a */
    public static final DialogInterface<Dialog> m1301a(Activity activity, String name, DialogThemeStrategy themeStrategy, View view, Function1<? super DefaultDialogPackager, Unit> block) {
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(themeStrategy, "themeStrategy");
        Intrinsics3.m34267g(block, "block");
        DI di = DI.f41138a;
        DefaultDialogPackager defaultDialogPackager = new DefaultDialogPackager(activity, name, themeStrategy, (Bus) di.m39276f(Reflection.m34216b(Bus.class), null), (DialogLaunchGuard) di.m39276f(Reflection.m34216b(DialogLaunchGuard.class), null), view != null ? Integer.valueOf(System.identityHashCode(view)) : null);
        block.invoke(defaultDialogPackager);
        return defaultDialogPackager.m1291y();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ DialogInterface m1302b(Activity activity, String str, DialogThemeStrategy dialogThemeStrategy, View view, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            dialogThemeStrategy = DialogThemeStrategy.Default;
        }
        return m1301a(activity, str, dialogThemeStrategy, view, function1);
    }
}
