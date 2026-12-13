package com.adguard.android.p269ui.activity.p270tv;

import android.os.Bundle;
import androidx.navigation.Activity;
import p148Q3.TvSymbioticActivity;
import p263c4.Navigation2;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p522kotlin.Metadata;

/* JADX INFO: compiled from: TvAuthActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\u0003¨\u0006\n"}, m19802d2 = {"Lcom/adguard/android/ui/activity/tv/TvAuthActivity;", "LQ3/g;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lm6/E;", "k", "(Landroid/os/Bundle;)V", "A", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAuthActivity extends TvSymbioticActivity {
    public TvAuthActivity() {
        super(C5310e.f12265K1);
    }

    @Override // p148Q3.TvSymbioticActivity
    /* JADX INFO: renamed from: A */
    public void mo5441A() {
        Navigation2.m10260i(Navigation2.f8517a, this, TvOnboardingActivity.class, null, null, null, 0, 60, null);
        finish();
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: k */
    public void mo5421k(Bundle savedInstanceState) {
        super.mo5421k(savedInstanceState);
        setContentView(C5311f.f12429f);
        Activity.findNavController(this, C5310e.f12265K1).setGraph(C5312g.f12478a);
    }
}
