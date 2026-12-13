package com.adguard.android.p298ui.activity;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.text.HtmlCompat;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.p561activity.ComponentActivity;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelLazy;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.p298ui.activity.LicenseOrTrialExpiredActivity;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import com.google.android.material.card.MaterialCardView;
import java.io.Serializable;
import java.util.Arrays;
import p026C5.OptionalHolder;
import p056F5.Localization;
import p094J3.EventRefPage;
import p126M5.TelemetryViewModel;
import p131N0.CheckLicenseActivationState;
import p131N0.LicenseActivationState;
import p171R0.PromotionCampaign;
import p195T4.SymbioticActivity;
import p253Z2.DataConverters;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p337g.ActivityExtensions2;
import p337g.TupleDoubleDataUnitExtensions;
import p343g5.Navigation2;
import p354h5.Animation;
import p407m3.Bus;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p516w2.ActivationStrategy;
import p516w2.RelatedToLicense;
import p516w2.RelatedToLicenseExtensions;
import p527x2.PromotionBanner;
import p538y3.ColorExtensions;
import p540y5.DataConverter;
import p544z.EventName2;
import p544z.EventRefererPage;
import p550z5.InformationQuantityConverter;
import p554I2.LicenseOrTrialExpiredViewModel;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: LicenseOrTrialExpiredActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u0000 72\u00020\u00012\u00020\u00022\u00020\u0003:\u000389:B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\u0005J\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0005J\u000f\u0010\u0010\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0019\u0010\u0013\u001a\u00020\b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001b\u0010'\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010 \u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010 \u001a\u0004\b*\u0010+R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u001a\u00106\u001a\u0002018\u0014X\u0094D¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105¨\u0006;"}, m34209d2 = {"Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;", "LT4/d;", "Lw2/d;", "Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "r", "(Landroid/os/Bundle;)V", "onStart", "Lz/e;", "T", "()Lz/e;", "finish", "U", "LI2/M$b;", "promotion", "X", "(LI2/M$b;)V", "Landroid/widget/Button;", "positiveButton", "S", "(Landroid/widget/Button;LI2/M$b;)V", "LI2/M$a$a;", "configuration", "alreadyPurchasedButton", "Y", "(LI2/M$a$a;Landroid/widget/Button;Landroid/widget/Button;)V", "Lm3/e;", "q", "Le7/g;", "B", "()Lm3/e;", "bus", "LF5/f;", "V", "()LF5/f;", "localization", "LI2/M;", "s", "W", "()LI2/M;", "vm", "Lx2/b;", "t", "Lx2/b;", "promotionBanner", "", "u", "Z", "D", "()Z", "shouldConfigureEdgeToEdge", "v", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LicenseOrTrialExpiredActivity extends SymbioticActivity implements RelatedToLicense, TelemetryTrackingAssistant {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public PromotionBanner promotionBanner;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final boolean shouldConfigureEdgeToEdge;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$b */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredActivity.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$b;", "", "<init>", "(Ljava/lang/String;I)V", "License", "Trial", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC4554b {
        License,
        Trial;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC4554b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$c */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredActivity.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0011R\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0011¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity$c;", "", "Lcom/google/android/material/card/MaterialCardView;", "view", "", "nameStatistic", "", "valueStatistic", TypedValues.Custom.S_COLOR, "drawable", "<init>", "(Lcom/adguard/android/ui/activity/LicenseOrTrialExpiredActivity;Lcom/google/android/material/card/MaterialCardView;ILjava/lang/String;II)V", "Le7/E;", "a", "()V", "Lcom/google/android/material/card/MaterialCardView;", "b", "I", "c", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4555c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final MaterialCardView view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int nameStatistic;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String valueStatistic;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final int color;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final int drawable;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ LicenseOrTrialExpiredActivity f16178f;

        public C4555c(LicenseOrTrialExpiredActivity licenseOrTrialExpiredActivity, @StringRes MaterialCardView view, int i10, @AttrRes String valueStatistic, @DrawableRes int i11, int i12) {
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(valueStatistic, "valueStatistic");
            this.f16178f = licenseOrTrialExpiredActivity;
            this.view = view;
            this.nameStatistic = i10;
            this.valueStatistic = valueStatistic;
            this.color = i11;
            this.drawable = i12;
        }

        /* JADX INFO: renamed from: a */
        public final void m17246a() {
            TextView textView = (TextView) this.view.findViewById(C7990f.f27578B6);
            textView.setText(this.valueStatistic);
            textView.setTextColor(ColorExtensions.m40365a(this.f16178f, this.color));
            this.view.setClickable(false);
            ((TextView) this.view.findViewById(C7990f.f27990m9)).setText(this.f16178f.getString(this.nameStatistic));
            ((ImageView) this.view.findViewById(C7990f.f27819X5)).setImageDrawable(ContextCompat.getDrawable(this.view.getContext(), this.drawable));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$d */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredActivity.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4556d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16179a;

        static {
            int[] iArr = new int[EnumC4554b.values().length];
            try {
                iArr[EnumC4554b.License.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4554b.Trial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f16179a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$e */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4557e extends Lambda implements InterfaceC10177a<Unit> {
        public C4557e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LicenseOrTrialExpiredActivity.this.m17243W().m5101m();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$f */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/M$a;", "configuration", "Le7/E;", "a", "(LI2/M$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4558f extends Lambda implements Function1<LicenseOrTrialExpiredViewModel.a, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Button f16182i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Button f16183j;

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$f$a */
        /* JADX INFO: compiled from: LicenseOrTrialExpiredActivity.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"LN0/c;", "a", "()LN0/c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<CheckLicenseActivationState> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LicenseOrTrialExpiredActivity f16184e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LicenseOrTrialExpiredActivity licenseOrTrialExpiredActivity) {
                super(0);
                this.f16184e = licenseOrTrialExpiredActivity;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CheckLicenseActivationState invoke() {
                return this.f16184e.m17243W().m5100l(ActivationStrategy.License);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4558f(Button button, Button button2) {
            super(1);
            this.f16182i = button;
            this.f16183j = button2;
        }

        /* JADX INFO: renamed from: a */
        public final void m17247a(LicenseOrTrialExpiredViewModel.a configuration) {
            Intrinsics3.m34267g(configuration, "configuration");
            if (!(configuration instanceof LicenseOrTrialExpiredViewModel.a.Config)) {
                if (configuration instanceof LicenseOrTrialExpiredViewModel.a.b) {
                    LicenseOrTrialExpiredActivity licenseOrTrialExpiredActivity = LicenseOrTrialExpiredActivity.this;
                    RelatedToLicenseExtensions.m39466b(licenseOrTrialExpiredActivity, licenseOrTrialExpiredActivity, licenseOrTrialExpiredActivity.mo9433c(), new a(LicenseOrTrialExpiredActivity.this));
                    return;
                }
                return;
            }
            Button positiveButton = this.f16182i;
            Intrinsics3.m34266f(positiveButton, "$positiveButton");
            Button alreadyPurchasedButton = this.f16183j;
            Intrinsics3.m34266f(alreadyPurchasedButton, "$alreadyPurchasedButton");
            LicenseOrTrialExpiredActivity.this.m17245Y((LicenseOrTrialExpiredViewModel.a.Config) configuration, positiveButton, alreadyPurchasedButton);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LicenseOrTrialExpiredViewModel.a aVar) {
            m17247a(aVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$g */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/M$b;", "holder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4559g extends Lambda implements Function1<OptionalHolder<LicenseOrTrialExpiredViewModel.PromotionConfig>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Button f16186i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4559g(Button button) {
            super(1);
            this.f16186i = button;
        }

        /* JADX INFO: renamed from: a */
        public final void m17249a(OptionalHolder<LicenseOrTrialExpiredViewModel.PromotionConfig> holder) {
            Intrinsics3.m34267g(holder, "holder");
            LicenseOrTrialExpiredViewModel.PromotionConfig promotionConfigM1363a = holder.m1363a();
            LicenseOrTrialExpiredActivity.this.m17244X(promotionConfigM1363a);
            LicenseOrTrialExpiredActivity licenseOrTrialExpiredActivity = LicenseOrTrialExpiredActivity.this;
            Button positiveButton = this.f16186i;
            Intrinsics3.m34266f(positiveButton, "$positiveButton");
            licenseOrTrialExpiredActivity.m17240S(positiveButton, promotionConfigM1363a);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<LicenseOrTrialExpiredViewModel.PromotionConfig> optionalHolder) {
            m17249a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$h */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredActivity.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4560h implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f16187a;

        public C4560h(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f16187a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f16187a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f16187a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$i */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4561i extends Lambda implements InterfaceC10177a<Unit> {
        public C4561i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LicenseOrTrialExpiredActivity.this.m17243W().m5108t();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$j */
    /* JADX INFO: compiled from: LicenseOrTrialExpiredActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "LN0/f;", "a", "(Ljava/lang/String;)LN0/f;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4562j extends Lambda implements Function1<String, LicenseActivationState> {
        public C4562j() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LicenseActivationState invoke(String it) {
            Intrinsics3.m34267g(it, "it");
            return LicenseOrTrialExpiredActivity.this.m17243W().m5099k(it);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4563k extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16190e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4563k(String str) {
            super(0);
            this.f16190e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f16190e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$l */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4564l extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16191e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4564l(String str) {
            super(0);
            this.f16191e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f16191e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$m */
    /* JADX INFO: compiled from: ActivityExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/c", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4565m extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16192e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4565m(String str) {
            super(0);
            this.f16192e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f16192e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$n */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/a", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4566n extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ComponentActivity f16193e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4566n(ComponentActivity componentActivity) {
            super(0);
            this.f16193e = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return this.f16193e.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.LicenseOrTrialExpiredActivity$o */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/b", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4567o extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16194e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentActivity f16195i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4567o(InterfaceC10177a interfaceC10177a, ComponentActivity componentActivity) {
            super(0);
            this.f16194e = interfaceC10177a;
            this.f16195i = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f16194e;
            return (interfaceC10177a == null || (creationExtras = (CreationExtras) interfaceC10177a.invoke()) == null) ? this.f16195i.getDefaultViewModelCreationExtras() : creationExtras;
        }
    }

    public LicenseOrTrialExpiredActivity() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C4563k(null));
        this.localization = LazyJVM.m27662b(new C4564l(null));
        this.vm = new ViewModelLazy(Reflection.m34216b(LicenseOrTrialExpiredViewModel.class), new C4566n(this), new C4565m(null), new C4567o(null, this));
    }

    /* JADX INFO: renamed from: B */
    private final Bus m17226B() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: M */
    public static final WindowInsetsCompat m17231M(View view, WindowInsetsCompat insets) {
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics3.m34266f(insets2, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: renamed from: N */
    public static final void m17232N(LicenseOrTrialExpiredActivity this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m17243W().m7880a(EventName2.CloseTrialExpiredScreen, this$0.mo9433c());
        this$0.getOnBackPressedDispatcher().onBackPressed();
    }

    /* JADX INFO: renamed from: V */
    private final Localization m17237V() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: renamed from: Z */
    public static final void m17238Z(LicenseOrTrialExpiredActivity this$0, LicenseOrTrialExpiredViewModel.a.Config configuration, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(configuration, "$configuration");
        this$0.m17243W().m7880a(EventName2.AlreadyPurchasedClick, this$0.mo9433c());
        String licenseUrl = configuration.getLicenseUrl();
        String activateLicenseUrl = configuration.getActivateLicenseUrl();
        String adBlockerUrl = configuration.getAdBlockerUrl();
        LicenseOrTrialExpiredViewModel licenseOrTrialExpiredViewModelM17243W = this$0.m17243W();
        EventRefererPage eventRefererPageMo9433c = this$0.mo9433c();
        Intrinsics3.m34264d(view);
        RelatedToLicenseExtensions.m39465a(this$0, this$0, licenseUrl, adBlockerUrl, activateLicenseUrl, licenseOrTrialExpiredViewModelM17243W, eventRefererPageMo9433c, view, this$0.new C4561i(), this$0.new C4562j());
    }

    /* JADX INFO: renamed from: a0 */
    public static final void m17239a0(LicenseOrTrialExpiredActivity this$0, Button positiveButton, LicenseOrTrialExpiredViewModel.a.Config configuration, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(positiveButton, "$positiveButton");
        Intrinsics3.m34267g(configuration, "$configuration");
        this$0.m17243W().m7880a(EventName2.PurchaseClick, this$0.mo9433c());
        this$0.m17243W().m5108t();
        Object tag = positiveButton.getTag();
        String buyLicenseUrl = tag instanceof String ? (String) tag : null;
        if (buyLicenseUrl == null) {
            buyLicenseUrl = configuration.getBuyLicenseUrl();
        }
        Navigation2 navigation2 = Navigation2.f32346a;
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Navigation2.m29027F(navigation2, context, buyLicenseUrl, positiveButton, false, 8, null);
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: D, reason: from getter */
    public boolean getShouldConfigureEdgeToEdge() {
        return this.shouldConfigureEdgeToEdge;
    }

    /* JADX INFO: renamed from: S */
    public final void m17240S(Button positiveButton, LicenseOrTrialExpiredViewModel.PromotionConfig promotion) {
        PromotionCampaign campaign;
        String buttonText;
        if (promotion == null || (campaign = promotion.getCampaign()) == null) {
            return;
        }
        if (this.promotionBanner == null) {
            campaign = null;
        }
        if (campaign == null || (buttonText = campaign.getButtonText()) == null) {
            return;
        }
        positiveButton.setText(buttonText);
        positiveButton.setTag(campaign.getButtonUrl());
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return m17242U();
    }

    /* JADX INFO: renamed from: U */
    public final EventRefererPage m17242U() {
        Serializable serializableExtra = getIntent().getSerializableExtra("expired_type_key");
        EnumC4554b enumC4554b = serializableExtra instanceof EnumC4554b ? (EnumC4554b) serializableExtra : null;
        int i10 = enumC4554b == null ? -1 : C4556d.f16179a[enumC4554b.ordinal()];
        if (i10 == -1) {
            return EventRefererPage.OtherActivityScreen;
        }
        if (i10 == 1) {
            return EventRefererPage.LicenseExpiredScreen;
        }
        if (i10 == 2) {
            return EventRefererPage.TrialExpiredScreen;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: W */
    public final LicenseOrTrialExpiredViewModel m17243W() {
        return (LicenseOrTrialExpiredViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: X */
    public final void m17244X(LicenseOrTrialExpiredViewModel.PromotionConfig promotion) {
        PromotionCampaign campaign;
        PromotionBanner promotionBanner = this.promotionBanner;
        if (promotionBanner != null) {
            PromotionCampaign promotionCampaign = null;
            if (promotion != null && (campaign = promotion.getCampaign()) != null && !promotion.getBannerClosed()) {
                promotionCampaign = campaign;
            }
            promotionBanner.m39790c(promotionCampaign);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m17245Y(final LicenseOrTrialExpiredViewModel.a.Config configuration, final Button positiveButton, Button alreadyPurchasedButton) {
        if (configuration.getPaid()) {
            finish();
            overridePendingTransition(0, R.anim.fade_out);
            return;
        }
        View viewFindViewById = findViewById(C7990f.f27640H2);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        MaterialCardView materialCardView = (MaterialCardView) viewFindViewById;
        View viewFindViewById2 = findViewById(C7990f.f27715O0);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        MaterialCardView materialCardView2 = (MaterialCardView) viewFindViewById2;
        View viewFindViewById3 = findViewById(C7990f.f28109x7);
        Intrinsics3.m34266f(viewFindViewById3, "findViewById(...)");
        C4555c c4555c = new C4555c(this, materialCardView, C7996l.f29738cc, TupleDoubleDataUnitExtensions.m28760d(DataConverter.m40422b(new InformationQuantityConverter(), configuration.getSavedDataUsage(), 0, 2, null), this), C7986b.f27275I, C7989e.f27315A2);
        C4555c c4555c2 = new C4555c(this, materialCardView2, C7996l.f29781dc, TupleDoubleDataUnitExtensions.m28758b(DataConverter.m40422b(DataConverters.f12628a.m13957a(m17237V(), DataConverters.a.SinceMillions), configuration.getTotalBlocked(), 0, 2, null), this), C7986b.f27273G, C7989e.f27421X2);
        c4555c.m17246a();
        c4555c2.m17246a();
        alreadyPurchasedButton.setOnClickListener(new View.OnClickListener() { // from class: N1.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LicenseOrTrialExpiredActivity.m17238Z(this.f7302e, configuration, view);
            }
        });
        positiveButton.setOnClickListener(new View.OnClickListener() { // from class: N1.j
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LicenseOrTrialExpiredActivity.m17239a0(this.f7304e, positiveButton, configuration, view);
            }
        });
        Animation.m29565r(Animation.f32811a, new View[]{(AnimationView) viewFindViewById3}, false, new View[]{materialCardView, materialCardView2, positiveButton, alreadyPurchasedButton}, false, null, 26, null);
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: b */
    public void mo9432b(LifecycleOwner lifecycleOwner, Bus bus, EventRefPage eventRefPage) {
        TelemetryTrackingAssistant.DefaultImpls.m23793d(this, lifecycleOwner, bus, eventRefPage);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.fade_out);
    }

    @Override // com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: i */
    public void mo9434i(TelemetryViewModel telemetryViewModel, EventRefPage eventRefPage) {
        TelemetryTrackingAssistant.DefaultImpls.m23791b(this, telemetryViewModel, eventRefPage);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        m17243W().m5106r();
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        int i10;
        super.mo11517r(savedInstanceState);
        ActivityExtensions2.m28725a(this);
        setContentView(C7991g.f28308c);
        Serializable serializableExtra = getIntent().getSerializableExtra("expired_type_key");
        EnumC4554b enumC4554b = serializableExtra instanceof EnumC4554b ? (EnumC4554b) serializableExtra : null;
        if (enumC4554b == null) {
            return;
        }
        TelemetryTrackingAssistant.DefaultImpls.m23794e(this, this, m17226B(), null, 2, null);
        int[] iArr = C4556d.f16179a;
        if (iArr[enumC4554b.ordinal()] == 2) {
            TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m17243W(), null, 1, null);
            View viewFindViewById = findViewById(C7990f.f28131z7);
            Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
            this.promotionBanner = new PromotionBanner(viewFindViewById, new C4557e());
            m17243W().m5107s();
        }
        int i11 = iArr[enumC4554b.ordinal()];
        if (i11 == 1) {
            i10 = C7996l.f28983Kf;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = C7996l.f30678yD;
        }
        Button button = (Button) findViewById(C7990f.f28065t7);
        Button button2 = (Button) findViewById(C7990f.f27748R0);
        ((TextView) findViewById(C7990f.f28133z9)).setText(i10 != 0 ? HtmlCompat.fromHtml(getString(i10, Arrays.copyOf(new Object[]{ColorExtensions.m40367c(ColorExtensions.m40365a(this, C7986b.f27271E), false)}, 1)), 63) : null);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.content), new OnApplyWindowInsetsListener() { // from class: N1.g
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                return LicenseOrTrialExpiredActivity.m17231M(view, windowInsetsCompat);
            }
        });
        ((ImageView) findViewById(C7990f.f27939i2)).setOnClickListener(new View.OnClickListener() { // from class: N1.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LicenseOrTrialExpiredActivity.m17232N(this.f7301e, view);
            }
        });
        m17243W().m5102n().observe(this, new C4560h(new C4558f(button, button2)));
        m17243W().m5103o().observe(this, new C4560h(new C4559g(button)));
        m17243W().m5104p();
    }
}
