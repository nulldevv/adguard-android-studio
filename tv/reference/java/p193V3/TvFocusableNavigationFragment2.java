package p193V3;

import android.view.View;
import p175T3.ListenerExtensions;
import p202W3.NavigationFragment;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: V3.a, reason: use source file name */
/* JADX INFO: compiled from: TvFocusableNavigationFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"LV3/a;", "LW3/e;", "", "<init>", "()V", "Lm6/E;", "onStart", "Landroid/view/View;", "m", "()Landroid/view/View;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class TvFocusableNavigationFragment2 extends NavigationFragment {

    /* JADX INFO: renamed from: V3.a$a */
    /* JADX INFO: compiled from: TvFocusableNavigationFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f5919e = new a();

        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m6950a(View it) {
            Intrinsics.m19859f(it, "it");
            it.requestFocus();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m6950a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: m */
    public abstract View getLogin();

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        View viewMo6949m = getLogin();
        if (viewMo6949m != null) {
            ListenerExtensions.m6314b(viewMo6949m, a.f5919e);
        }
    }
}
