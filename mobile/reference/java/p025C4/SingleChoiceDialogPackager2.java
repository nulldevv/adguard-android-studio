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

/* JADX INFO: renamed from: C4.l, reason: use source file name */
/* JADX INFO: compiled from: SingleChoiceDialogPackager.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aW\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"T", "Landroid/app/Activity;", "activity", "", Action.NAME_ATTRIBUTE, "Ly4/f;", "themeStrategy", "Landroid/view/View;", "sourceView", "Lkotlin/Function1;", "LC4/k;", "Le7/E;", "block", "Ly4/d;", "Ly4/b;", "a", "(Landroid/app/Activity;Ljava/lang/String;Ly4/f;Landroid/view/View;Lkotlin/jvm/functions/Function1;)Ly4/d;", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class SingleChoiceDialogPackager2 {
    /* JADX INFO: renamed from: a */
    public static final <T> DialogInterface<Dialog> m1358a(Activity activity, String name, DialogThemeStrategy themeStrategy, View view, Function1<? super SingleChoiceDialogPackager<T>, Unit> block) {
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(themeStrategy, "themeStrategy");
        Intrinsics3.m34267g(block, "block");
        DI di = DI.f41138a;
        SingleChoiceDialogPackager singleChoiceDialogPackager = new SingleChoiceDialogPackager(activity, name, themeStrategy, (Bus) di.m39276f(Reflection.m34216b(Bus.class), null), (DialogLaunchGuard) di.m39276f(Reflection.m34216b(DialogLaunchGuard.class), null), view != null ? Integer.valueOf(System.identityHashCode(view)) : null);
        block.invoke(singleChoiceDialogPackager);
        return singleChoiceDialogPackager.m1291y();
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ DialogInterface m1359b(Activity activity, String str, DialogThemeStrategy dialogThemeStrategy, View view, Function1 function1, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            dialogThemeStrategy = DialogThemeStrategy.Default;
        }
        return m1358a(activity, str, dialogThemeStrategy, view, function1);
    }
}
