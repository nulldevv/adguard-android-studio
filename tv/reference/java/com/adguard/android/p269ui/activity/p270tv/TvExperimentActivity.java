package com.adguard.android.p269ui.activity.p270tv;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.navigation.Activity;
import androidx.navigation.NavController;
import androidx.p516lifecycle.Lifecycle;
import com.adguard.android.p269ui.activity.p270tv.TvExperimentActivity;
import com.adguard.mobile.multikit.common.p274ui.view.p277tv.TvNavigationTabView;
import p058G3.TvDialog3;
import p148Q3.SymbioticActivity;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: TvExperimentActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003¨\u0006\n"}, m19802d2 = {"Lcom/adguard/android/ui/activity/tv/TvExperimentActivity;", "LQ3/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lm6/E;", "k", "(Landroid/os/Bundle;)V", "C", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvExperimentActivity extends SymbioticActivity {
    /* JADX INFO: renamed from: B */
    public static final void m11025B(TvExperimentActivity this$0) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.m11026C();
    }

    /* JADX INFO: renamed from: C */
    public final void m11026C() {
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        TvDialog3.m1731c("test", this, lifecycle, C5312g.f12473C, C5310e.f12274N1, null, null);
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: k */
    public void mo5421k(Bundle savedInstanceState) {
        super.mo5421k(savedInstanceState);
        setContentView(C5311f.f12426d0);
        TvNavigationTabView tvNavigationTabView = (TvNavigationTabView) findViewById(C5310e.f12241C1);
        NavController navControllerFindNavController = Activity.findNavController(this, C5310e.f12303X0);
        navControllerFindNavController.setGraph(C5312g.f12473C);
        tvNavigationTabView.m12457x(navControllerFindNavController);
        tvNavigationTabView.requestFocus();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: E1.a
            @Override // java.lang.Runnable
            public final void run() {
                TvExperimentActivity.m11025B(this.f950e);
            }
        }, 3000L);
    }
}
