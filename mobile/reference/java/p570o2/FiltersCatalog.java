package p570o2;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.model.filter.FilterGroup;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p056F5.Localization;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p264a3.DateFormatter;
import p315e.C7986b;
import p315e.C7990f;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MutableCollections;
import p334f7.Sets2;
import p334f7._Collections;
import p411m7.EnumEntries;
import p437p0.LocalizationManager;
import p438p1.Filter2;
import p438p1.FilterMeta;
import p438p1.FilterWithMeta;
import p483t2.FilterExtensions;
import p483t2.FilterGroupExtensions;
import p488t7.InterfaceC10177a;
import p524x.DistributionManager;
import p528x3.StringExtensions3;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o2.t, reason: use source file name */
/* JADX INFO: compiled from: FiltersCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u0001:\u0001\u0010B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ'\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001f\u0010 J!\u0010!\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010\"J)\u0010#\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010%\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b%\u0010&J)\u0010'\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b'\u0010(J\u001b\u0010*\u001a\u0004\u0018\u00010\u00122\b\u0010)\u001a\u0004\u0018\u00010\u0014H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020,2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020,2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020\u0014*\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\b1\u00102R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010;R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020=0<8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u0010>¨\u0006@"}, m34209d2 = {"Lo2/t;", "Lo2/G0;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lp0/a;", "localizationManager", "LF5/f;", "localization", "LK0/a;", "plusManager", "Lx/a;", "distributionManager", "<init>", "(Lcom/adguard/android/management/filtering/a;Lp0/a;LF5/f;LK0/a;Lx/a;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "", "filterId", "", "available", "Lo2/t0;", "s", "(IZLcom/adguard/android/management/filtering/a;)Lo2/t0;", "Lcom/adguard/android/model/filter/FilterGroup;", "group", "Lo2/F0;", "q", "(Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;Z)Lo2/F0;", "LX4/a;", "n", "(Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;Z)LX4/a;", "o", "(Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;)Lo2/F0;", "t", "(Lcom/adguard/android/management/filtering/a;ILF5/f;)Lo2/F0;", "l", "(Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;)LX4/a;", "r", "(Lcom/adguard/android/management/filtering/a;ILcom/adguard/android/model/filter/FilterGroup;)Lo2/F0;", "recommended", "v", "(Ljava/lang/Boolean;)Ljava/lang/Integer;", "Lo2/B0;", "p", "(Lcom/adguard/android/model/filter/FilterGroup;)Lo2/B0;", "m", "(I)Lo2/B0;", "u", "(Lcom/adguard/android/model/filter/FilterGroup;)Z", "e", "Lcom/adguard/android/management/filtering/a;", IntegerTokenConverter.CONVERTER_KEY, "Lp0/a;", "j", "LF5/f;", "k", "LK0/a;", "Lx/a;", "", "Lz1/p;", "Ljava/util/Set;", "filtersRowStorageKeys", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FiltersCatalog implements SettingsCatalog {

    /* JADX INFO: renamed from: o */
    public static final AsyncLoggerDecorator f38511o = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(FiltersCatalog.class)));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final LocalizationManager localizationManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final DistributionManager distributionManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Set<StorageKey2> filtersRowStorageKeys;

    /* JADX INFO: renamed from: o2.t$b */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38518a;

        static {
            int[] iArr = new int[FilterGroup.values().length];
            try {
                iArr[FilterGroup.Ads.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FilterGroup.Other.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FilterGroup.Social.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FilterGroup.Annoyances.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FilterGroup.Custom.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FilterGroup.Privacy.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FilterGroup.Language.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FilterGroup.Security.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f38518a = iArr;
        }
    }

    /* JADX INFO: renamed from: o2.t$c */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Bundle, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f38519e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i10) {
            super(1);
            this.f38519e = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m36117a(Bundle $receiver) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            $receiver.putInt("filter_id", this.f38519e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m36117a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.t$d */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Bundle, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilterGroup f38520e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(FilterGroup filterGroup) {
            super(1);
            this.f38520e = filterGroup;
        }

        /* JADX INFO: renamed from: a */
        public final void m36118a(Bundle $receiver) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            $receiver.putInt("filter_group", this.f38520e.getCode());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m36118a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.t$e */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager f38521e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f38522i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(FilteringManager filteringManager, int i10) {
            super(0);
            this.f38521e = filteringManager;
            this.f38522i = i10;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            FilterMeta meta;
            FilterWithMeta filterWithMetaMo16488L3 = this.f38521e.mo16488L3(this.f38522i);
            boolean z9 = false;
            if (filterWithMetaMo16488L3 != null && (meta = filterWithMetaMo16488L3.getMeta()) != null && meta.getEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: o2.t$f */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "enabled", "Lo2/z0;", "<anonymous parameter 1>", "Lo2/N0;", "a", "(ZLo2/z0;)Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function2<Boolean, SettingHost, ToggleOutcome> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FilteringManager f38523e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f38524i;

        /* JADX INFO: renamed from: o2.t$f$a */
        /* JADX INFO: compiled from: FiltersCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/N0;", "a", "()Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<ToggleOutcome> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilteringManager f38525e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f38526i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f38527j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilteringManager filteringManager, int i10, boolean z9) {
                super(0);
                this.f38525e = filteringManager;
                this.f38526i = i10;
                this.f38527j = z9;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ToggleOutcome invoke() {
                FilterWithMeta filterWithMetaMo16488L3 = this.f38525e.mo16488L3(this.f38526i);
                if (filterWithMetaMo16488L3 != null) {
                    if (FilterExtensions.m38036b(this.f38525e, filterWithMetaMo16488L3, this.f38527j)) {
                        return new ToggleOutcome.ConfirmationRequired(new SettingConfirmationRequest.AnnoyanceFilterConsent(this.f38526i));
                    }
                    this.f38525e.mo16513Y9(filterWithMetaMo16488L3, this.f38527j);
                    return ToggleOutcome.a.f37822a;
                }
                ToggleOutcome.a aVar = ToggleOutcome.a.f37822a;
                int i10 = this.f38526i;
                FiltersCatalog.f38511o.warn("The filter " + i10 + " is gone, nothing to switch");
                return aVar;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(FilteringManager filteringManager, int i10) {
            super(2);
            this.f38523e = filteringManager;
            this.f38524i = i10;
        }

        /* JADX INFO: renamed from: a */
        public final ToggleOutcome m36119a(boolean z9, SettingHost settingHost) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 1>");
            return C12032c0.m35907d(new a(this.f38523e, this.f38524i, z9));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ ToggleOutcome mo40893invoke(Boolean bool, SettingHost settingHost) {
            return m36119a(bool.booleanValue(), settingHost);
        }
    }

    /* JADX INFO: renamed from: o2.t$g */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class g extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public static final g f38528e = new g();

        public g() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* JADX INFO: renamed from: o2.t$h */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "<anonymous parameter 0>", "Lo2/z0;", "<anonymous parameter 1>", "Lo2/N0;", "a", "(ZLo2/z0;)Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function2<Boolean, SettingHost, ToggleOutcome> {

        /* JADX INFO: renamed from: e */
        public static final h f38529e = new h();

        public h() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final ToggleOutcome m36121a(boolean z9, SettingHost settingHost) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 1>");
            return new ToggleOutcome.ConfirmationRequired(SettingConfirmationRequest.f.f38630a);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ ToggleOutcome mo40893invoke(Boolean bool, SettingHost settingHost) {
            return m36121a(bool.booleanValue(), settingHost);
        }
    }

    /* JADX INFO: renamed from: o2.t$i */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "<anonymous parameter 1>", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: e */
        public static final i f38530e = new i();

        public i() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m36122a(SettingHost host, View view) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(view, "<anonymous parameter 1>");
            SettingConfirmationRequest.f.f38630a.m36201a(host);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m36122a(settingHost, view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.t$j */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<SettingText> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterWithMeta f38532i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(FilterWithMeta filterWithMeta) {
            super(0);
            this.f38532i = filterWithMeta;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            FiltersCatalog filtersCatalog = FiltersCatalog.this;
            return filtersCatalog.m36114t(filtersCatalog.filteringManager, this.f38532i.m37226b(), FiltersCatalog.this.localization);
        }
    }

    /* JADX INFO: renamed from: o2.t$k */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<SettingText> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f38533e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FiltersCatalog f38534i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FilterWithMeta f38535j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ FilterGroup f38536k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z9, FiltersCatalog filtersCatalog, FilterWithMeta filterWithMeta, FilterGroup filterGroup) {
            super(0);
            this.f38533e = z9;
            this.f38534i = filtersCatalog;
            this.f38535j = filterWithMeta;
            this.f38536k = filterGroup;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            if (!this.f38533e) {
                return SettingText.e.f37728a;
            }
            FiltersCatalog filtersCatalog = this.f38534i;
            return filtersCatalog.m36112r(filtersCatalog.filteringManager, this.f38535j.m37226b(), this.f38536k);
        }
    }

    /* JADX INFO: renamed from: o2.t$l */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements Function1<Boolean, ColorStrategy> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterGroup f38538i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(FilterGroup filterGroup) {
            super(1);
            this.f38538i = filterGroup;
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m36125a(boolean z9) {
            FiltersCatalog filtersCatalog = FiltersCatalog.this;
            return filtersCatalog.m36106l(filtersCatalog.filteringManager, this.f38538i);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m36125a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.t$m */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10177a<SettingText> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterGroup f38540i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f38541j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(FilterGroup filterGroup, boolean z9) {
            super(0);
            this.f38540i = filterGroup;
            this.f38541j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            FiltersCatalog filtersCatalog = FiltersCatalog.this;
            return filtersCatalog.m36111q(filtersCatalog.filteringManager, this.f38540i, this.f38541j);
        }
    }

    /* JADX INFO: renamed from: o2.t$n */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements InterfaceC10177a<SettingText> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f38542e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FiltersCatalog f38543i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FilterGroup f38544j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(boolean z9, FiltersCatalog filtersCatalog, FilterGroup filterGroup) {
            super(0);
            this.f38542e = z9;
            this.f38543i = filtersCatalog;
            this.f38544j = filterGroup;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            if (!this.f38542e) {
                return SettingText.e.f37728a;
            }
            FiltersCatalog filtersCatalog = this.f38543i;
            return filtersCatalog.m36109o(filtersCatalog.filteringManager, this.f38544j);
        }
    }

    /* JADX INFO: renamed from: o2.t$o */
    /* JADX INFO: compiled from: FiltersCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements Function1<Boolean, ColorStrategy> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterGroup f38546i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f38547j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(FilterGroup filterGroup, boolean z9) {
            super(1);
            this.f38546i = filterGroup;
            this.f38547j = z9;
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m36128a(boolean z9) {
            FiltersCatalog filtersCatalog = FiltersCatalog.this;
            return filtersCatalog.m36108n(filtersCatalog.filteringManager, this.f38546i, this.f38547j);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m36128a(bool.booleanValue());
        }
    }

    public FiltersCatalog(FilteringManager filteringManager, LocalizationManager localizationManager, Localization localization, PlusManager plusManager, DistributionManager distributionManager) {
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(localizationManager, "localizationManager");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(distributionManager, "distributionManager");
        this.filteringManager = filteringManager;
        this.localizationManager = localizationManager;
        this.localization = localization;
        this.plusManager = plusManager;
        this.distributionManager = distributionManager;
        this.filtersRowStorageKeys = Sets2.m28326i(StorageKey2.FiltersMeta, StorageKey2.AdBlockingEnabled, StorageKey2.AnnoyancesEnabled, StorageKey2.StealthModeEnabled, StorageKey2.LanguageSpecificAdBlockingEnabled);
    }

    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.util.List, kotlin.jvm.internal.h] */
    /* JADX WARN: Type inference failed for: r10v3 */
    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        int i10;
        ?? r10;
        boolean zM7806a = PlusStateExtensions.m7806a(this.plusManager.mo7015cb());
        EnumEntries<FilterGroup> entries = FilterGroup.getEntries();
        ArrayList<FilterGroup> arrayList = new ArrayList();
        for (FilterGroup filterGroup : entries) {
            if (filterGroup != FilterGroup.Security || !this.distributionManager.mo39725a()) {
                arrayList.add(filterGroup);
            }
        }
        ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (true) {
            i10 = 2;
            r10 = 0;
            if (!it.hasNext()) {
                break;
            }
            FilterGroup filterGroup2 = (FilterGroup) it.next();
            boolean z9 = zM7806a || !m36115u(filterGroup2);
            arrayList2.add(new SettingDescriptor(new SettingKey.FilterGroup(filterGroup2.getCode()), SettingCategories.f38571a.m36159f(), new SettingText.Resource(FilterGroupExtensions.m38041c(filterGroup2), null, 2, null), null, null, Integer.valueOf(FilterGroupExtensions.m38039a(filterGroup2)), null, new SettingBehavior.Navigation(m36110p(filterGroup2)), new RowDynamic(new m(filterGroup2, z9), new n(z9, this, filterGroup2), new o(filterGroup2, z9), null, null, null, this.filtersRowStorageKeys, null, SyslogConstants.LOG_LOCAL7, null), false, TypedValues.Motion.TYPE_STAGGER, null));
        }
        ArrayList arrayList3 = new ArrayList();
        for (FilterGroup filterGroup3 : arrayList) {
            boolean z10 = zM7806a || !m36115u(filterGroup3);
            SettingCategory settingCategory = new SettingCategory("filters_group_" + filterGroup3.getCode(), new SettingText.Resource(FilterGroupExtensions.m38041c(filterGroup3), r10, i10, r10), m36110p(filterGroup3), new SettingKey.FilterGroup(filterGroup3.getCode()), null, 16, null);
            List<FilterWithMeta> listMo16512X5 = this.filteringManager.mo16512X5(filterGroup3);
            char c10 = '\n';
            ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(listMo16512X5, 10));
            for (FilterWithMeta filterWithMeta : listMo16512X5) {
                ArrayList arrayList5 = arrayList4;
                arrayList5.add(new SettingDescriptor(new SettingKey.Filter(filterWithMeta.m37226b()), settingCategory, new SettingText.Raw(FilterExtensions.m38038d(this.localizationManager, filterWithMeta), filterWithMeta.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String()), null, null, null, null, m36113s(filterWithMeta.m37226b(), z10, this.filteringManager), new RowDynamic(new j(filterWithMeta), new k(z10, this, filterWithMeta, filterGroup3), new l(filterGroup3), null, null, null, this.filtersRowStorageKeys, null, SyslogConstants.LOG_LOCAL7, null), false, 632, null));
                arrayList4 = arrayList5;
                c10 = c10;
            }
            MutableCollections.m28640C(arrayList3, arrayList4);
            i10 = 2;
            r10 = 0;
        }
        return _Collections.m28174H0(arrayList2, arrayList3);
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }

    /* JADX INFO: renamed from: l */
    public final ColorStrategy m36106l(FilteringManager filteringManager, FilterGroup group) {
        switch (b.f38518a[group.ordinal()]) {
            case 1:
            case 2:
            case 5:
                return ViewColorStrategyExtensions.m13529j(filteringManager.mo16565p0());
            case 3:
            case 4:
                return ViewColorStrategyExtensions.m13529j(filteringManager.mo16583u());
            case 6:
                return ViewColorStrategyExtensions.m13529j(filteringManager.mo16485I2());
            case 7:
                return ViewColorStrategyExtensions.m13529j(filteringManager.mo16506T0() && filteringManager.mo16565p0());
            default:
                return ColorStrategy.Normal;
        }
    }

    /* JADX INFO: renamed from: m */
    public final SettingRoute m36107m(int filterId) {
        return new SettingRoute(C7990f.f27631G4, new c(filterId));
    }

    /* JADX INFO: renamed from: n */
    public final ColorStrategy m36108n(FilteringManager filteringManager, FilterGroup group, boolean available) {
        boolean z9 = false;
        switch (b.f38518a[group.ordinal()]) {
            case 1:
            case 2:
                return ViewColorStrategyExtensions.m13529j(filteringManager.mo16565p0());
            case 3:
            case 4:
                return ViewColorStrategyExtensions.m13529j(filteringManager.mo16583u());
            case 5:
                if (filteringManager.mo16565p0() && available) {
                    z9 = true;
                }
                return ViewColorStrategyExtensions.m13529j(z9);
            case 6:
                if (filteringManager.mo16485I2() && available) {
                    z9 = true;
                }
                return ViewColorStrategyExtensions.m13529j(z9);
            case 7:
                if (filteringManager.mo16506T0() && filteringManager.mo16565p0()) {
                    z9 = true;
                }
                return ViewColorStrategyExtensions.m13529j(z9);
            case 8:
                return ColorStrategy.Normal;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: o */
    public final SettingText m36109o(FilteringManager filteringManager, FilterGroup group) {
        Integer numValueOf;
        boolean zMo16565p0 = filteringManager.mo16565p0();
        boolean zMo16506T0 = filteringManager.mo16506T0();
        boolean zMo16583u = filteringManager.mo16583u();
        boolean zMo16485I2 = filteringManager.mo16485I2();
        switch (b.f38518a[group.ordinal()]) {
            case 1:
            case 2:
            case 5:
                numValueOf = !zMo16565p0 ? Integer.valueOf(C7996l.f28887I8) : null;
                break;
            case 3:
            case 4:
                numValueOf = !zMo16583u ? Integer.valueOf(C7996l.f28929J8) : null;
                break;
            case 6:
                numValueOf = !zMo16485I2 ? Integer.valueOf(C7996l.f29013L8) : null;
                break;
            case 7:
                if (!zMo16506T0) {
                    numValueOf = Integer.valueOf(C7996l.f28971K8);
                } else if (!zMo16565p0) {
                    numValueOf = Integer.valueOf(C7996l.f28887I8);
                } else {
                    numValueOf = null;
                }
                break;
            default:
                numValueOf = null;
                break;
        }
        if (numValueOf != null) {
            return new SettingText.Resource(numValueOf.intValue(), null, 2, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final SettingRoute m36110p(FilterGroup group) {
        return new SettingRoute(C7990f.f27664J4, new d(group));
    }

    /* JADX INFO: renamed from: q */
    public final SettingText m36111q(FilteringManager filteringManager, FilterGroup group, boolean available) {
        Tuples<Integer, Integer> tuplesMo16486I8 = filteringManager.mo16486I8(group);
        int iIntValue = tuplesMo16486I8.m27664a().intValue();
        int iIntValue2 = tuplesMo16486I8.m27665b().intValue();
        int i10 = C7996l.f30329q8;
        if (!available) {
            iIntValue = 0;
        }
        return new SettingText.Resource(i10, Collections4.m28627p(Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2)));
    }

    /* JADX INFO: renamed from: r */
    public final SettingText m36112r(FilteringManager filteringManager, int filterId, FilterGroup group) {
        Integer numValueOf;
        Filter2 filter;
        boolean zMo16565p0 = filteringManager.mo16565p0();
        boolean zMo16506T0 = filteringManager.mo16506T0();
        boolean zMo16583u = filteringManager.mo16583u();
        boolean zMo16485I2 = filteringManager.mo16485I2();
        FilterWithMeta filterWithMetaMo16488L3 = filteringManager.mo16488L3(filterId);
        Boolean boolValueOf = (filterWithMetaMo16488L3 == null || (filter = filterWithMetaMo16488L3.getFilter()) == null) ? null : Boolean.valueOf(filter.m37206j());
        switch (b.f38518a[group.ordinal()]) {
            case 1:
            case 2:
            case 5:
                numValueOf = !zMo16565p0 ? Integer.valueOf(C7996l.f28716E8) : m36116v(boolValueOf);
                break;
            case 3:
            case 4:
                numValueOf = !zMo16583u ? Integer.valueOf(C7996l.f28759F8) : m36116v(boolValueOf);
                break;
            case 6:
                numValueOf = !zMo16485I2 ? Integer.valueOf(C7996l.f28845H8) : m36116v(boolValueOf);
                break;
            case 7:
                if (!zMo16506T0) {
                    numValueOf = Integer.valueOf(C7996l.f28802G8);
                } else if (!zMo16565p0) {
                    numValueOf = Integer.valueOf(C7996l.f28716E8);
                } else {
                    numValueOf = m36116v(boolValueOf);
                }
                break;
            case 8:
                numValueOf = m36116v(boolValueOf);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (numValueOf == null) {
            return null;
        }
        int iIntValue = numValueOf.intValue();
        return new SettingText.Colored(iIntValue == C7996l.f28587B8 ? C7986b.f27275I : C7986b.f27271E, new SettingText.Resource(iIntValue, null, 2, null));
    }

    /* JADX INFO: renamed from: s */
    public final SettingBehavior m36113s(int filterId, boolean available, FilteringManager filteringManager) {
        return available ? new SettingBehavior.NavigationWithToggle(m36107m(filterId), new SettingBehavior.Switch(new e(filteringManager, filterId), new f(filteringManager, filterId))) : new SettingBehavior.ActionWithToggle(new SettingBehavior.Switch(g.f38528e, h.f38529e), new SettingBehavior.BodyAction(i.f38530e));
    }

    /* JADX INFO: renamed from: t */
    public final SettingText m36114t(FilteringManager filteringManager, int filterId, Localization localization) {
        Filter2 filter;
        String strM14341c;
        FilterWithMeta filterWithMetaMo16488L3 = filteringManager.mo16488L3(filterId);
        if (filterWithMetaMo16488L3 == null || (filter = filterWithMetaMo16488L3.getFilter()) == null) {
            return null;
        }
        List listM28614c = CollectionsJVM.m28614c();
        String str = (String) StringExtensions3.m39841e(filter.getVersion());
        if (str != null) {
            listM28614c.add(new SettingText.Resource(C7996l.f28673D8, CollectionsJVM.m28616e(str)));
        }
        Date lastTimeDownloaded = filter.getLastTimeDownloaded();
        if (lastTimeDownloaded != null && (strM14341c = DateFormatter.m14341c(DateFormatter.f12866a, lastTimeDownloaded, f38511o, localization, null, 4, null)) != null) {
            listM28614c.add(new SettingText.Resource(C7996l.f28630C8, CollectionsJVM.m28616e(strM14341c)));
        }
        List listM28612a = CollectionsJVM.m28612a(listM28614c);
        if (listM28612a.isEmpty()) {
            return null;
        }
        return new SettingText.Joined(listM28612a, "");
    }

    /* JADX INFO: renamed from: u */
    public final boolean m36115u(FilterGroup filterGroup) {
        return filterGroup == FilterGroup.Custom || filterGroup == FilterGroup.Privacy;
    }

    /* JADX INFO: renamed from: v */
    public final Integer m36116v(Boolean recommended) {
        if (Intrinsics3.m34262b(recommended, Boolean.TRUE)) {
            return Integer.valueOf(C7996l.f28587B8);
        }
        return null;
    }
}
