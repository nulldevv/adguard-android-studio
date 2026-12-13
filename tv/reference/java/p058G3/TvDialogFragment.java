package p058G3;

import android.os.Bundle;
import androidx.annotation.IdRes;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import p193V3.TvFocusableNavigationFragment2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: G3.b, reason: use source file name */
/* JADX INFO: compiled from: TvDialogFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u0005\u0010\u0003J%\u0010\n\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m19802d2 = {"LG3/b;", "LV3/a;", "<init>", "()V", "Lm6/E;", "dismiss", "", "id", "Landroid/os/Bundle;", "bundle", "p", "(ILandroid/os/Bundle;)V", "n", "LG3/a;", "o", "()LG3/a;", "tvDialog", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class TvDialogFragment extends TvFocusableNavigationFragment2 {
    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m1724q(TvDialogFragment tvDialogFragment, int i9, Bundle bundle, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigateTo");
        }
        if ((i10 & 2) != 0) {
            bundle = null;
        }
        tvDialogFragment.m1727p(i9, bundle);
    }

    public final void dismiss() {
        TvDialog tvDialogM1726o = m1726o();
        if (tvDialogM1726o != null) {
            tvDialogM1726o.dismiss();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m1725n() {
        TvDialog tvDialogM1726o = m1726o();
        if (tvDialogM1726o != null) {
            tvDialogM1726o.mo1722a();
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: renamed from: o */
    public final TvDialog m1726o() {
        KeyEventDispatcher.Component activity = getActivity();
        if (activity instanceof TvDialog) {
            return (TvDialog) activity;
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final void m1727p(@IdRes int id, Bundle bundle) {
        TvDialog tvDialogM1726o = m1726o();
        if (tvDialogM1726o != null) {
            tvDialogM1726o.mo1723b(id, bundle);
            return;
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }
}
