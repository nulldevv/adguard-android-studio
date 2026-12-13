package com.adguard.android.p269ui.activity.p270tv;

import android.os.Bundle;
import androidx.navigation.Activity;
import p148Q3.TvSymbioticActivity;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p522kotlin.Metadata;

/* JADX INFO: compiled from: TvOnboardingActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lcom/adguard/android/ui/activity/tv/TvOnboardingActivity;", "LQ3/g;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lm6/E;", "k", "(Landroid/os/Bundle;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvOnboardingActivity extends TvSymbioticActivity {
    public TvOnboardingActivity() {
        super(C5310e.f12303X0);
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: k */
    public void mo5421k(Bundle savedInstanceState) {
        super.mo5421k(savedInstanceState);
        setContentView(C5311f.f12413U);
        Activity.findNavController(this, C5310e.f12303X0).setGraph(C5312g.f12471A);
    }
}
