package com.adguard.android.p298ui.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.SeekBar;
import android.widget.TextView;
import com.adguard.android.p298ui.activity.WidgetSettingsActivity;
import java.util.Arrays;
import java.util.Locale;
import p195T4.SymbioticActivity;
import p315e.C7986b;
import p315e.C7990f;
import p315e.C7991g;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p405m1.WidgetManager;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p510v7.MathJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.PrimitiveCompanionObjects;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: WidgetSettingsActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/ui/activity/WidgetSettingsActivity;", "LT4/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "r", "(Landroid/os/Bundle;)V", "", "widgetId", "Lkotlin/Function0;", "alpha", "M", "(ILt7/a;)V", "", "L", "()Z", "Lm1/b;", "q", "Le7/g;", "K", "()Lm1/b;", "widgetManager", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class WidgetSettingsActivity extends SymbioticActivity {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 widgetManager;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.WidgetSettingsActivity$b */
    /* JADX INFO: compiled from: WidgetSettingsActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4615b extends Lambda implements InterfaceC10177a<Integer> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C4614a f16295e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4615b(C4614a c4614a) {
            super(0);
            this.f16295e = c4614a;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(this.f16295e.getAlpha());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.WidgetSettingsActivity$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4616c extends Lambda implements InterfaceC10177a<WidgetManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16296e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4616c(String str) {
            super(0);
            this.f16296e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m1.b] */
        @Override // p488t7.InterfaceC10177a
        public final WidgetManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(WidgetManager.class), this.f16296e);
        }
    }

    public WidgetSettingsActivity() {
        DI di = DI.f41138a;
        this.widgetManager = LazyJVM.m27662b(new C4616c(null));
    }

    /* JADX INFO: renamed from: J */
    public static final void m17377J(WidgetSettingsActivity this$0, int i10, C4614a watcher, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(watcher, "$watcher");
        this$0.m17380M(i10, new C4615b(watcher));
    }

    /* JADX INFO: renamed from: K */
    public final WidgetManager m17378K() {
        return (WidgetManager) this.widgetManager.getValue();
    }

    /* JADX INFO: renamed from: L */
    public final boolean m17379L() {
        TypedValue typedValue = new TypedValue();
        if (!getApplicationContext().getTheme().resolveAttribute(C7986b.f27281b, typedValue, true)) {
            return false;
        }
        setTheme(typedValue.data);
        return true;
    }

    /* JADX INFO: renamed from: M */
    public final void m17380M(int widgetId, InterfaceC10177a<Integer> alpha) {
        m17378K().m34893m(widgetId, alpha.invoke().intValue());
        m17378K().m34902v();
        setResult(-1, new Intent().putExtra("appWidgetId", widgetId));
        finish();
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        super.mo11517r(savedInstanceState);
        setResult(0);
        if (!m17379L()) {
            finish();
        }
        setContentView(C7991g.f28350i);
        Intent intent = getIntent();
        if (intent != null) {
            Integer numValueOf = Integer.valueOf(intent.getIntExtra("appWidgetId", 0));
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                final int iIntValue = numValueOf.intValue();
                View viewFindViewById = findViewById(C7990f.f27602D8);
                Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
                final C4614a c4614a = new C4614a((TextView) viewFindViewById);
                ((SeekBar) findViewById(C7990f.f27591C8)).setOnSeekBarChangeListener(c4614a);
                ((Button) findViewById(C7990f.f27854a7)).setOnClickListener(new View.OnClickListener() { // from class: N1.u
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        WidgetSettingsActivity.m17377J(this.f7320e, iIntValue, c4614a, view);
                    }
                });
                return;
            }
        }
        finish();
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.WidgetSettingsActivity$a */
    /* JADX INFO: compiled from: WidgetSettingsActivity.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J)\u0010\r\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u000f\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/ui/activity/WidgetSettingsActivity$a;", "Landroid/widget/SeekBar$OnSeekBarChangeListener;", "Landroid/widget/TextView;", "percents", "<init>", "(Landroid/widget/TextView;)V", "Landroid/widget/SeekBar;", "seekBar", "", "progress", "", "fromUser", "Le7/E;", "onProgressChanged", "(Landroid/widget/SeekBar;IZ)V", "onStartTrackingTouch", "(Landroid/widget/SeekBar;)V", "onStopTrackingTouch", "a", "Landroid/widget/TextView;", "<set-?>", "b", "I", "()I", "alpha", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C4614a implements SeekBar.OnSeekBarChangeListener {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final TextView percents;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public int alpha;

        public C4614a(TextView percents) {
            Intrinsics3.m34267g(percents, "percents");
            this.percents = percents;
            this.alpha = 255;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getAlpha() {
            return this.alpha;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
            this.alpha = 255 - MathJVM.m39427d((progress / 100) * 255);
            TextView textView = this.percents;
            PrimitiveCompanionObjects primitiveCompanionObjects = PrimitiveCompanionObjects.f36711a;
            String str = String.format(Locale.US, "%d%%", Arrays.copyOf(new Object[]{Integer.valueOf(progress)}, 1));
            Intrinsics3.m34266f(str, "format(...)");
            textView.setText(str);
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
        }
    }
}
