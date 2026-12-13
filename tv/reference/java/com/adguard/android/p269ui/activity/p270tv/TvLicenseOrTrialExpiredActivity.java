package com.adguard.android.p269ui.activity.p270tv;

import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.p515activity.ComponentActivity;
import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelLazy;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p269ui.activity.p270tv.TvLicenseOrTrialExpiredActivity;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import java.io.Serializable;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p056G1.RelatedToTvLicense;
import p056G1.RelatedToTvLicenseExtensions;
import p148Q3.SymbioticActivity;
import p209X1.TvLicenseOrTrialExpiredViewModel;
import p263c4.Navigation2;
import p284d4.Animation;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5315j;
import p292e2.DataConverters;
import p292e2.PixelConverter;
import p309g.TupleDoubleDataUnitExtensions;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p454u4.DataConverter;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p464v4.InformationQuantityConverter;
import p492y2.DI;
import p492y2.ViewModelFactory;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvLicenseOrTrialExpiredActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00192\u00020\u00012\u00020\u0002:\u0002\u001a\u001bB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001c"}, m19802d2 = {"Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity;", "LQ3/d;", "LG1/a;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lm6/E;", "k", "(Landroid/os/Bundle;)V", "LX1/b$b;", "configuration", "H", "(LX1/b$b;)V", "LX1/b;", "q", "Lm6/g;", "G", "()LX1/b;", "vm", "LB4/f;", "r", "F", "()LB4/f;", "localization", "s", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvLicenseOrTrialExpiredActivity extends SymbioticActivity implements RelatedToTvLicense {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 vm = new ViewModelLazy(Reflection.m19809b(TvLicenseOrTrialExpiredViewModel.class), new C3718i(this), new C3717h(null), new C3719j(null, this));

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$b */
    /* JADX INFO: compiled from: TvLicenseOrTrialExpiredActivity.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m19802d2 = {"Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;", "", "<init>", "(Ljava/lang/String;I)V", "License", "Trial", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum EnumC3711b {
        License,
        Trial;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<EnumC3711b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$c */
    /* JADX INFO: compiled from: TvLicenseOrTrialExpiredActivity.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C3712c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9677a;

        static {
            int[] iArr = new int[EnumC3711b.values().length];
            try {
                iArr[EnumC3711b.License.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC3711b.Trial.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9677a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$d */
    /* JADX INFO: compiled from: TvLicenseOrTrialExpiredActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LX1/b$b;", "it", "Lm6/E;", "a", "(LX1/b$b;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3713d extends Lambda implements Function1<TvLicenseOrTrialExpiredViewModel.StatisticsConfiguration, Unit> {
        public C3713d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11035a(TvLicenseOrTrialExpiredViewModel.StatisticsConfiguration it) {
            Intrinsics.m19859f(it, "it");
            TvLicenseOrTrialExpiredActivity.this.m11034H(it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvLicenseOrTrialExpiredViewModel.StatisticsConfiguration statisticsConfiguration) {
            m11035a(statisticsConfiguration);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$e */
    /* JADX INFO: compiled from: TvLicenseOrTrialExpiredActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "fullFunctionalityAvailable", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3714e extends Lambda implements Function1<Boolean, Unit> {
        public C3714e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11036a(boolean z9) {
            if (z9) {
                Navigation2.m10261j(Navigation2.f8517a, TvLicenseOrTrialExpiredActivity.this, TvMainActivity.class, true, null, 8, null);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m11036a(bool.booleanValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$f */
    /* JADX INFO: compiled from: TvLicenseOrTrialExpiredActivity.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3715f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f9680a;

        public C3715f(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f9680a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f9680a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f9680a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3716g extends Lambda implements InterfaceC0107a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9681e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3716g(String str) {
            super(0);
            this.f9681e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [B4.f, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final Localization invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Localization.class), this.f9681e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$h */
    /* JADX INFO: compiled from: ActivityExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "y2/c", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3717h extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9682e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3717h(String str) {
            super(0);
            this.f9682e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f9682e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$i */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "y2/a", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3718i extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ComponentActivity f9683e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3718i(ComponentActivity componentActivity) {
            super(0);
            this.f9683e = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return this.f9683e.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvLicenseOrTrialExpiredActivity$j */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "y2/b", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3719j extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f9684e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentActivity f9685i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3719j(InterfaceC0107a interfaceC0107a, ComponentActivity componentActivity) {
            super(0);
            this.f9684e = interfaceC0107a;
            this.f9685i = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f9684e;
            return (interfaceC0107a == null || (creationExtras = (CreationExtras) interfaceC0107a.invoke()) == null) ? this.f9685i.getDefaultViewModelCreationExtras() : creationExtras;
        }
    }

    public TvLicenseOrTrialExpiredActivity() {
        DI di = DI.f21784a;
        this.localization = LazyJVM.m21605a(new C3716g(null));
    }

    /* JADX INFO: renamed from: C */
    public static final void m11029C(EnumC3711b expiredType, TvLicenseOrTrialExpiredActivity this$0, View view) {
        Intrinsics.m19859f(expiredType, "$expiredType");
        Intrinsics.m19859f(this$0, "this$0");
        int i9 = C3712c.f9677a[expiredType.ordinal()];
        if (i9 == 1) {
            Lifecycle lifecycle = this$0.getLifecycle();
            Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
            Intrinsics.m19856c(view);
            RelatedToTvLicenseExtensions.m1678e(this$0, this$0, lifecycle, view);
            return;
        }
        if (i9 != 2) {
            return;
        }
        Lifecycle lifecycle2 = this$0.getLifecycle();
        Intrinsics.m19858e(lifecycle2, "<get-lifecycle>(...)");
        Intrinsics.m19856c(view);
        RelatedToTvLicenseExtensions.m1677d(this$0, this$0, lifecycle2, view);
    }

    /* JADX INFO: renamed from: D */
    public static final void m11030D(TvLicenseOrTrialExpiredActivity this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.m11033G().m7474i();
        Navigation2.m10260i(Navigation2.f8517a, this$0, TvAuthActivity.class, null, null, null, 0, 60, null);
        this$0.finish();
    }

    /* JADX INFO: renamed from: F */
    public final Localization m11032F() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: renamed from: G */
    public final TvLicenseOrTrialExpiredViewModel m11033G() {
        return (TvLicenseOrTrialExpiredViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: H */
    public final void m11034H(TvLicenseOrTrialExpiredViewModel.StatisticsConfiguration configuration) {
        View viewFindViewById = findViewById(C5310e.f12326e1);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        AnimationView animationView = (AnimationView) viewFindViewById;
        TextView textView = (TextView) findViewById(C5310e.f12389z1);
        if (textView == null) {
            return;
        }
        DataConverters dataConverters = DataConverters.f12864a;
        Localization localizationM11032F = m11032F();
        DataConverters.a aVar = DataConverters.a.SinceMillions;
        String strM15004b = TupleDoubleDataUnitExtensions.m15004b(DataConverter.m25125b(dataConverters.m14483a(localizationM11032F, aVar), configuration.getBlockedAds(), 0, 2, null), this);
        String strM15004b2 = TupleDoubleDataUnitExtensions.m15004b(DataConverter.m25125b(dataConverters.m14483a(m11032F(), aVar), configuration.getBlockedTrackers(), 0, 2, null), this);
        String strM15006d = TupleDoubleDataUnitExtensions.m15006d(DataConverter.m25125b(new InformationQuantityConverter(), configuration.getSavedDataUsage(), 0, 2, null), this);
        String string = getString(C5315j.f12524B3);
        Intrinsics.m19858e(string, "getString(...)");
        String string2 = getString(C5315j.f12809y3, strM15004b);
        Intrinsics.m19858e(string2, "getString(...)");
        String string3 = getString(C5315j.f12542E3, strM15004b2);
        Intrinsics.m19858e(string3, "getString(...)");
        String string4 = getString(C5315j.f12518A3, strM15006d);
        Intrinsics.m19858e(string4, "getString(...)");
        int length = strM15004b.length();
        int length2 = strM15004b2.length();
        int length3 = strM15006d.length();
        int iM14484a = PixelConverter.f12869a.m14484a(this, 32.0f);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) string);
        spannableStringBuilder.append((CharSequence) "\n\n");
        spannableStringBuilder.append((CharSequence) string2);
        spannableStringBuilder.append((CharSequence) "\n\n");
        int length4 = string.length() + 2;
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iM14484a, false), length4, length + length4, 33);
        spannableStringBuilder.append((CharSequence) string3);
        spannableStringBuilder.append((CharSequence) "\n\n");
        int length5 = length4 + string2.length() + 2;
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iM14484a, false), length5, length2 + length5, 33);
        spannableStringBuilder.append((CharSequence) string4);
        int length6 = length5 + string3.length() + 2;
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan(iM14484a, false), length6, length3 + length6, 33);
        textView.setText(spannableStringBuilder);
        Animation.m14340p(Animation.f12118a, new View[]{animationView}, false, new View[]{textView}, false, null, 26, null);
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: k */
    public void mo5421k(Bundle savedInstanceState) {
        int i9;
        int i10;
        super.mo5421k(savedInstanceState);
        setContentView(C5311f.f12421b);
        Serializable serializableExtra = getIntent().getSerializableExtra("expired_type_key");
        final EnumC3711b enumC3711b = serializableExtra instanceof EnumC3711b ? (EnumC3711b) serializableExtra : null;
        if (enumC3711b == null) {
            return;
        }
        int[] iArr = C3712c.f9677a;
        int i11 = iArr[enumC3711b.ordinal()];
        if (i11 == 1) {
            i9 = C5315j.f12530C3;
        } else {
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i9 = C5315j.f12548F3;
        }
        int i12 = iArr[enumC3711b.ordinal()];
        if (i12 == 1) {
            i10 = C5315j.f12536D3;
        } else {
            if (i12 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            i10 = C5315j.f12815z3;
        }
        Button button = (Button) findViewById(C5310e.f12278P);
        ((TextView) findViewById(C5310e.f12250F1)).setText(getString(i9));
        button.setText(getString(i10));
        button.setOnClickListener(new View.OnClickListener() { // from class: E1.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TvLicenseOrTrialExpiredActivity.m11029C(enumC3711b, this, view);
            }
        });
        ((Button) findViewById(C5310e.f12288S0)).setOnClickListener(new View.OnClickListener() { // from class: E1.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TvLicenseOrTrialExpiredActivity.m11030D(this.f953e, view);
            }
        });
        m11033G().m7476k();
        m11033G().m7473h().observe(this, new C3715f(new C3713d()));
        m11033G().m7472g().observe(this, new C3715f(new C3714e()));
    }
}
