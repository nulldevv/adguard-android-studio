package androidx.fragment.app;

import android.os.Bundle;
import androidx.annotation.IdRes;
import ch.qos.logback.core.pattern.parser.Parser;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.fragment.app.FragmentTransactionKt, reason: use source file name */
/* JADX INFO: compiled from: FragmentTransaction.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a;\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0086\b\u001a-\u0010\u0000\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0086\b\u001a;\u0010\n\u001a\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003*\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0086\b¨\u0006\u000b"}, m19802d2 = {"add", "Landroidx/fragment/app/FragmentTransaction;", "F", "Landroidx/fragment/app/Fragment;", "containerViewId", "", "tag", "", "args", "Landroid/os/Bundle;", Parser.REPLACE_CONVERTER_WORD, "fragment-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0}, m19806xi = 48)
public final class FragmentTransaction2 {
    public static final /* synthetic */ <F extends Fragment> FragmentTransaction add(FragmentTransaction fragmentTransaction, @IdRes int i9, String str, Bundle bundle) {
        Intrinsics.m19859f(fragmentTransaction, "<this>");
        Intrinsics.m19865l(4, "F");
        FragmentTransaction fragmentTransactionAdd = fragmentTransaction.add(i9, Fragment.class, bundle, str);
        Intrinsics.m19858e(fragmentTransactionAdd, "add(containerViewId, F::class.java, args, tag)");
        return fragmentTransactionAdd;
    }

    public static /* synthetic */ FragmentTransaction add$default(FragmentTransaction fragmentTransaction, int i9, String str, Bundle bundle, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            bundle = null;
        }
        Intrinsics.m19859f(fragmentTransaction, "<this>");
        Intrinsics.m19865l(4, "F");
        FragmentTransaction fragmentTransactionAdd = fragmentTransaction.add(i9, Fragment.class, bundle, str);
        Intrinsics.m19858e(fragmentTransactionAdd, "add(containerViewId, F::class.java, args, tag)");
        return fragmentTransactionAdd;
    }

    public static final /* synthetic */ <F extends Fragment> FragmentTransaction replace(FragmentTransaction fragmentTransaction, @IdRes int i9, String str, Bundle bundle) {
        Intrinsics.m19859f(fragmentTransaction, "<this>");
        Intrinsics.m19865l(4, "F");
        FragmentTransaction fragmentTransactionReplace = fragmentTransaction.replace(i9, Fragment.class, bundle, str);
        Intrinsics.m19858e(fragmentTransactionReplace, "replace(containerViewId, F::class.java, args, tag)");
        return fragmentTransactionReplace;
    }

    public static /* synthetic */ FragmentTransaction replace$default(FragmentTransaction fragmentTransaction, int i9, String str, Bundle bundle, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            bundle = null;
        }
        Intrinsics.m19859f(fragmentTransaction, "<this>");
        Intrinsics.m19865l(4, "F");
        FragmentTransaction fragmentTransactionReplace = fragmentTransaction.replace(i9, Fragment.class, bundle, str);
        Intrinsics.m19858e(fragmentTransactionReplace, "replace(containerViewId, F::class.java, args, tag)");
        return fragmentTransactionReplace;
    }

    public static final /* synthetic */ <F extends Fragment> FragmentTransaction add(FragmentTransaction fragmentTransaction, String tag, Bundle bundle) {
        Intrinsics.m19859f(fragmentTransaction, "<this>");
        Intrinsics.m19859f(tag, "tag");
        Intrinsics.m19865l(4, "F");
        FragmentTransaction fragmentTransactionAdd = fragmentTransaction.add(Fragment.class, bundle, tag);
        Intrinsics.m19858e(fragmentTransactionAdd, "add(F::class.java, args, tag)");
        return fragmentTransactionAdd;
    }

    public static /* synthetic */ FragmentTransaction add$default(FragmentTransaction fragmentTransaction, String tag, Bundle bundle, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            bundle = null;
        }
        Intrinsics.m19859f(fragmentTransaction, "<this>");
        Intrinsics.m19859f(tag, "tag");
        Intrinsics.m19865l(4, "F");
        FragmentTransaction fragmentTransactionAdd = fragmentTransaction.add(Fragment.class, bundle, tag);
        Intrinsics.m19858e(fragmentTransactionAdd, "add(F::class.java, args, tag)");
        return fragmentTransactionAdd;
    }
}
