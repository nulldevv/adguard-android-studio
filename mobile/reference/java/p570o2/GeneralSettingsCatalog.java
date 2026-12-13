package p570o2;

import android.view.View;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.storage.Theme;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p032D1.Configurations;
import p056F5.Localization;
import p094J3.EventsManager;
import p139N8.StringsJVM;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p262a1.SettingsManager;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.SetsJVM;
import p337g.StringExtenstions;
import p407m3.Bus;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.z, reason: use source file name */
/* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010 R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010!R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006&"}, m34209d2 = {"Lo2/z;", "Lo2/G0;", "La1/a;", "settingsManager", "LJ3/t;", "eventsManager", "Lm3/e;", "bus", "LD1/a;", "configurations", "LF5/f;", "localization", "Lm3/N;", "threading", "<init>", "(La1/a;LJ3/t;Lm3/e;LD1/a;LF5/f;Lm3/N;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "", "k", "(LF5/f;LD1/a;)Ljava/lang/Integer;", "", "languageCode", "Lo2/F0;", "j", "(Ljava/lang/String;LD1/a;LF5/f;)Lo2/F0;", "e", "La1/a;", IntegerTokenConverter.CONVERTER_KEY, "LJ3/t;", "Lm3/e;", "LD1/a;", "l", "LF5/f;", "m", "Lm3/N;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class GeneralSettingsCatalog implements SettingsCatalog {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final EventsManager eventsManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: o2.z$a */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "<anonymous parameter 1>", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f38711e = new a();

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m36241a(SettingHost host, View view) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(view, "<anonymous parameter 1>");
            GeneralSettingActions.f38594a.m36180f(host);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m36241a(settingHost, view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.z$b */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b extends Lambda implements InterfaceC10177a<Boolean> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(GeneralSettingsCatalog.this.settingsManager.mo14255N());
        }
    }

    /* JADX INFO: renamed from: o2.z$c */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<Boolean, Unit> {
        public c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m36242a(boolean z9) {
            GeneralSettingsCatalog.this.settingsManager.mo14290p6(z9);
            if (z9) {
                GeneralSettingsCatalog.this.eventsManager.mo6792a();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m36242a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.z$d */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "state", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<Boolean, ColorStrategy> {

        /* JADX INFO: renamed from: e */
        public static final d f38714e = new d();

        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m36243a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m36243a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.z$e */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements InterfaceC10177a<Boolean> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(GeneralSettingsCatalog.this.settingsManager.mo14274f());
        }
    }

    /* JADX INFO: renamed from: o2.z$f */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<Boolean, Unit> {
        public f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m36244a(boolean z9) {
            GeneralSettingsCatalog.this.settingsManager.mo14277h7(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m36244a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.z$g */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "state", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<Boolean, ColorStrategy> {

        /* JADX INFO: renamed from: e */
        public static final g f38717e = new g();

        public g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m36245a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m36245a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.z$h */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class h extends Lambda implements InterfaceC10177a<Boolean> {
        public h() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(GeneralSettingsCatalog.this.settingsManager.mo14272e3());
        }
    }

    /* JADX INFO: renamed from: o2.z$i */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<Boolean, Unit> {
        public i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m36246a(boolean z9) {
            GeneralSettingsCatalog.this.settingsManager.mo14265Za(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m36246a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.z$j */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "state", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<Boolean, ColorStrategy> {

        /* JADX INFO: renamed from: e */
        public static final j f38720e = new j();

        public j() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m36247a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m36247a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.z$k */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: o2.z$k$a */
        /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GeneralSettingsCatalog f38722e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SettingHost f38723i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f38724j;

            /* JADX INFO: renamed from: o2.z$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11665a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SettingHost f38725e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Theme f38726i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f38727j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ GeneralSettingsCatalog f38728k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ View f38729l;

                /* JADX INFO: renamed from: o2.z$k$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/storage/Theme;", "picked", "Le7/E;", "a", "(Lcom/adguard/android/storage/Theme;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11666a extends Lambda implements Function1<Theme, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ GeneralSettingsCatalog f38730e;

                    /* JADX INFO: renamed from: o2.z$k$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11667a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ GeneralSettingsCatalog f38731e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ Theme f38732i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11667a(GeneralSettingsCatalog generalSettingsCatalog, Theme theme) {
                            super(0);
                            this.f38731e = generalSettingsCatalog;
                            this.f38732i = theme;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f38731e.settingsManager.mo14293r2(this.f38732i);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11666a(GeneralSettingsCatalog generalSettingsCatalog) {
                        super(1);
                        this.f38730e = generalSettingsCatalog;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m36249a(Theme picked) {
                        Intrinsics3.m34267g(picked, "picked");
                        OutcomeDelivery2.f38448a.m36043b().mo34931d(new C11667a(this.f38730e, picked));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Theme theme) {
                        m36249a(theme);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11665a(SettingHost settingHost, Theme theme, boolean z9, GeneralSettingsCatalog generalSettingsCatalog, View view) {
                    super(0);
                    this.f38725e = settingHost;
                    this.f38726i = theme;
                    this.f38727j = z9;
                    this.f38728k = generalSettingsCatalog;
                    this.f38729l = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    GeneralSettingActions.f38594a.m36182h(this.f38725e, this.f38726i, this.f38727j, this.f38728k.bus, this.f38729l, new C11666a(this.f38728k));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(GeneralSettingsCatalog generalSettingsCatalog, SettingHost settingHost, View view) {
                super(0);
                this.f38722e = generalSettingsCatalog;
                this.f38723i = settingHost;
                this.f38724j = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SerialWorkExecutor2.m34952a(this.f38722e.threading.mo34953a(), new C11665a(this.f38723i, this.f38722e.settingsManager.mo14271e(), this.f38722e.settingsManager.mo14249J3(), this.f38722e, this.f38724j));
            }
        }

        public k() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m36248a(SettingHost host, View sourceView) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(sourceView, "sourceView");
            OutcomeDelivery2.f38448a.m36043b().mo34931d(new a(GeneralSettingsCatalog.this, host, sourceView));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m36248a(settingHost, view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.z$l */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10177a<SettingText> {
        public l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return new SettingText.Resource(GeneralSettingActions.f38594a.m36179e(GeneralSettingsCatalog.this.settingsManager.mo14271e()), null, 2, null);
        }
    }

    /* JADX INFO: renamed from: o2.z$m */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class m extends Lambda implements InterfaceC10177a<Boolean> {
        public m() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(GeneralSettingsCatalog.this.settingsManager.mo14249J3());
        }
    }

    /* JADX INFO: renamed from: o2.z$n */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "checked", "Lo2/z0;", "host", "Lo2/N0;", "a", "(ZLo2/z0;)Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class n extends Lambda implements Function2<Boolean, SettingHost, ToggleOutcome> {

        /* JADX INFO: renamed from: o2.z$n$a */
        /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/N0;", "a", "()Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<ToggleOutcome> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ GeneralSettingsCatalog f38736e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f38737i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ SettingHost f38738j;

            /* JADX INFO: renamed from: o2.z$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11668a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SettingHost f38739e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ GeneralSettingsCatalog f38740i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Theme f38741j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f38742k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ boolean f38743l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11668a(SettingHost settingHost, GeneralSettingsCatalog generalSettingsCatalog, Theme theme, boolean z9, boolean z10) {
                    super(0);
                    this.f38739e = settingHost;
                    this.f38740i = generalSettingsCatalog;
                    this.f38741j = theme;
                    this.f38742k = z9;
                    this.f38743l = z10;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    GeneralSettingActions.f38594a.m36181g(this.f38739e, this.f38740i.bus, this.f38741j, this.f38742k, this.f38743l);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(GeneralSettingsCatalog generalSettingsCatalog, boolean z9, SettingHost settingHost) {
                super(0);
                this.f38736e = generalSettingsCatalog;
                this.f38737i = z9;
                this.f38738j = settingHost;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ToggleOutcome invoke() {
                Theme themeMo14271e = this.f38736e.settingsManager.mo14271e();
                boolean zMo14249J3 = this.f38736e.settingsManager.mo14249J3();
                this.f38736e.settingsManager.mo14253M4(this.f38737i);
                SerialWorkExecutor2.m34952a(this.f38736e.threading.mo34953a(), new C11668a(this.f38738j, this.f38736e, themeMo14271e, zMo14249J3, this.f38737i));
                return ToggleOutcome.a.f37822a;
            }
        }

        public n() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final ToggleOutcome m36251a(boolean z9, SettingHost host) {
            Intrinsics3.m34267g(host, "host");
            return C12032c0.m35907d(new a(GeneralSettingsCatalog.this, z9, host));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ ToggleOutcome mo40893invoke(Boolean bool, SettingHost settingHost) {
            return m36251a(bool.booleanValue(), settingHost);
        }
    }

    /* JADX INFO: renamed from: o2.z$o */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "state", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class o extends Lambda implements Function1<Boolean, ColorStrategy> {

        /* JADX INFO: renamed from: e */
        public static final o f38744e = new o();

        public o() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m36253a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m36253a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.z$p */
    /* JADX INFO: compiled from: GeneralSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class p extends Lambda implements InterfaceC10177a<SettingText> {
        public p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            GeneralSettingsCatalog generalSettingsCatalog = GeneralSettingsCatalog.this;
            return generalSettingsCatalog.m36239j(generalSettingsCatalog.settingsManager.mo14239C2(), GeneralSettingsCatalog.this.configurations, GeneralSettingsCatalog.this.localization);
        }
    }

    public GeneralSettingsCatalog(SettingsManager settingsManager, EventsManager eventsManager, Bus bus, Configurations configurations, Localization localization, Threading threading) {
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(configurations, "configurations");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(threading, "threading");
        this.settingsManager = settingsManager;
        this.eventsManager = eventsManager;
        this.bus = bus;
        this.configurations = configurations;
        this.localization = localization;
        this.threading = threading;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        SettingKey.Static r10 = new SettingKey.Static(StaticSettingId.GeneralAutostart);
        SettingCategories settingCategories = SettingCategories.f38571a;
        SettingDescriptor settingDescriptor = new SettingDescriptor(r10, settingCategories.m36160g(), new SettingText.Resource(C7996l.f30037jb, null, 2, null), null, null, Integer.valueOf(C7989e.f27553y2), Integer.valueOf(C7989e.f27548x2), Function0.m35599b(new h(), new i()), new RowDynamic(null, null, j.f38720e, null, null, null, SetsJVM.m28320c(StorageKey2.AutoStart), null, 187, null), false, 536, null);
        SettingDescriptor settingDescriptor2 = new SettingDescriptor(new SettingKey.Static(StaticSettingId.GeneralColorTheme), settingCategories.m36160g(), new SettingText.Resource(C7996l.f30123lb, null, 2, null), null, null, Integer.valueOf(C7989e.f27404T1), null, new SettingBehavior.Action(new SettingBehavior.BodyAction(new k())), new RowDynamic(new l(), null, null, null, null, null, SetsJVM.m28320c(StorageKey2.Theme), null, 190, null), false, TypedValues.Motion.TYPE_STAGGER, null);
        SettingDescriptor settingDescriptor3 = new SettingDescriptor(new SettingKey.Static(StaticSettingId.GeneralHighContrastTheme), settingCategories.m36160g(), new SettingText.Resource(C7996l.f30252ob, null, 2, null), null, null, Integer.valueOf(C7989e.f27477j1), Integer.valueOf(C7989e.f27472i1), new SettingBehavior.Toggle(new SettingBehavior.Switch(new m(), new n())), new RowDynamic(null, null, o.f38744e, null, null, null, SetsJVM.m28320c(StorageKey2.HighContrastTheme), null, 187, null), false, 536, null);
        SettingDescriptor settingDescriptor4 = new SettingDescriptor(new SettingKey.Static(StaticSettingId.GeneralLanguage), settingCategories.m36160g(), new SettingText.Resource(C7996l.f30295pb, null, 2, null), null, null, Integer.valueOf(C7989e.f27557z1), null, new SettingBehavior.Navigation(new SettingRoute(C7990f.f27941i4, null, 2, null)), new RowDynamic(new p(), null, null, null, null, null, SetsJVM.m28320c(StorageKey2.LanguageCode), null, 190, null), false, TypedValues.Motion.TYPE_STAGGER, null);
        SettingKey.Static r11 = new SettingKey.Static(StaticSettingId.GeneralUpdates);
        SettingCategory settingCategoryM36160g = settingCategories.m36160g();
        SettingText.Resource resource = new SettingText.Resource(C7996l.f30510ub, null, 2, null);
        Integer numValueOf = Integer.valueOf(C7989e.f27439b3);
        SettingRoutes settingRoutes = SettingRoutes.f37676a;
        List listM28627p = Collections4.m28627p(settingDescriptor, settingDescriptor2, settingDescriptor3, settingDescriptor4, new SettingDescriptor(r11, settingCategoryM36160g, resource, null, null, numValueOf, null, new SettingBehavior.Navigation(settingRoutes.m35496o()), null, false, 856, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.GeneralNotifications), settingCategories.m36160g(), new SettingText.Resource(C7996l.f30338qb, null, 2, null), null, null, Integer.valueOf(C7989e.f27501o0), null, new SettingBehavior.Action(new SettingBehavior.BodyAction(a.f38711e)), null, false, 856, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.GeneralTechnicalAndInteractionData), settingCategories.m36160g(), new SettingText.Resource(C7996l.f30424sb, null, 2, null), null, null, Integer.valueOf(C7989e.f27369L1), Integer.valueOf(C7989e.f27374M1), Function0.m35598a(new SettingRoute(C7990f.f28019p5, null, 2, null), new b(), new c()), new RowDynamic(null, null, d.f38714e, null, null, null, SetsJVM.m28320c(StorageKey2.TechnicalAndInteractionData), null, 187, null), false, 536, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.GeneralCrashReporting), settingCategories.m36160g(), new SettingText.Resource(C7996l.f30166mb, null, 2, null), null, null, Integer.valueOf(C7989e.f27511q0), Integer.valueOf(C7989e.f27516r0), Function0.m35598a(new SettingRoute(C7990f.f28007o4, null, 2, null), new e(), new f()), new RowDynamic(null, null, g.f38717e, null, null, null, SetsJVM.m28320c(StorageKey2.AutomaticCrashReporting), null, 187, null), false, 536, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.GeneralAdvanced), settingCategories.m36160g(), new SettingText.Resource(C7996l.f30080kb, null, 2, null), null, null, Integer.valueOf(C7989e.f27335E2), null, new SettingBehavior.Navigation(settingRoutes.m35483b()), null, false, 856, null));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM28627p) {
            if (!Intrinsics3.m34262b(((SettingDescriptor) obj).getKey(), new SettingKey.Static(StaticSettingId.GeneralLanguage)) || this.configurations.mo1606q().containsKey(this.settingsManager.mo14239C2())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }

    /* JADX INFO: renamed from: j */
    public final SettingText m36239j(String languageCode, Configurations configurations, Localization localization) {
        Object raw;
        Integer num = configurations.mo1606q().get(languageCode);
        if (num == null) {
            return new SettingText.Raw("", null);
        }
        int iIntValue = num.intValue();
        if (!Intrinsics3.m34262b(languageCode, configurations.getDefaultLanguageCode())) {
            return new SettingText.Resource(C7996l.f30209nb, CollectionsJVM.m28616e(new SettingText.Resource(iIntValue, null, 2, null)));
        }
        Integer numM36240k = m36240k(localization, configurations);
        if (numM36240k != null) {
            raw = new SettingText.Resource(numM36240k.intValue(), null, 2, null);
        } else {
            Locale platformLocale = localization.m3188b().getLocale().getPlatformLocale();
            String displayLanguage = platformLocale.getDisplayLanguage(platformLocale);
            Intrinsics3.m34266f(displayLanguage, "let(...)");
            raw = new SettingText.Raw(StringExtenstions.m28755d(displayLanguage), null);
        }
        return new SettingText.Resource(C7996l.f30209nb, CollectionsJVM.m28616e(new SettingText.Resource(C7996l.f29426V1, CollectionsJVM.m28616e(raw))));
    }

    /* JADX INFO: renamed from: k */
    public final Integer m36240k(Localization localization, Configurations configurations) {
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(configurations, "configurations");
        String language = localization.m3188b().getLanguage();
        String strM3185c = localization.m3188b().m3185c();
        for (String str : configurations.mo1606q().keySet()) {
            if (StringsJVM.m8996x(str, strM3185c, true) || StringsJVM.m8996x(str, language, true)) {
                return configurations.mo1606q().get(str);
            }
        }
        return null;
    }
}
