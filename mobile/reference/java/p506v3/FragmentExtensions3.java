package p506v3;

import android.view.View;
import androidx.fragment.app.Fragment;
import kotlin.Logger2;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: v3.s, reason: use source file name */
/* JADX INFO: compiled from: FragmentExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Landroidx/fragment/app/Fragment;", "LC3/n;", "logger", "Lkotlin/Function1;", "Landroid/view/View;", "Le7/E;", "block", "a", "(Landroidx/fragment/app/Fragment;LC3/n;Lkotlin/jvm/functions/Function1;)V", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class FragmentExtensions3 {
    /* JADX INFO: renamed from: a */
    public static final void m39304a(Fragment fragment, Logger2 logger, Function1<? super View, Unit> block) {
        View view;
        Intrinsics3.m34267g(fragment, "<this>");
        Intrinsics3.m34267g(logger, "logger");
        Intrinsics3.m34267g(block, "block");
        try {
            if (!fragment.isAdded() || (view = fragment.getView()) == null) {
                return;
            }
            block.invoke(view);
        } catch (Exception e10) {
            logger.error("The error occurred while performing operation with view of fragment " + Reflection.m34216b(fragment.getClass()), e10);
        }
    }
}
