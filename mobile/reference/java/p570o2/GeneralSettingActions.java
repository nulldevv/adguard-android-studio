package p570o2;

import android.app.Activity;
import android.view.View;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.Theme;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import com.google.android.material.color.DynamicColors;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p025C4.SingleChoiceDialogPackager;
import p025C4.SingleChoiceDialogPackager2;
import p033D2.MobileThemeChange;
import p035D4.Recycler3;
import p132N1.ChangeThemeSupportActivity2;
import p315e.C7986b;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7.Sets2;
import p334f7._Collections;
import p343g5.Navigation2;
import p407m3.Bus;
import p488t7.InterfaceC10177a;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: o2.v, reason: use source file name */
/* JADX INFO: compiled from: GeneralSettingActions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001a*\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, m34209d2 = {"Lo2/v;", "", "<init>", "()V", "Lo2/z0;", "host", "Lcom/adguard/android/storage/Theme;", "currentTheme", "", "currentHighContrast", "Lm3/e;", "bus", "Landroid/view/View;", "sourceView", "Lkotlin/Function1;", "Le7/E;", "onThemeApplied", "h", "(Lo2/z0;Lcom/adguard/android/storage/Theme;ZLm3/e;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "theme", "previousHighContrast", "highContrast", "g", "(Lo2/z0;Lm3/e;Lcom/adguard/android/storage/Theme;ZZ)V", "f", "(Lo2/z0;)V", "", "e", "(Lcom/adguard/android/storage/Theme;)I", DateTokenConverter.CONVERTER_KEY, "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class GeneralSettingActions {

    /* JADX INFO: renamed from: a */
    public static final GeneralSettingActions f38594a = new GeneralSettingActions();

    /* JADX INFO: renamed from: o2.v$a */
    /* JADX INFO: compiled from: GeneralSettingActions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f38595a;

        static {
            int[] iArr = new int[Theme.values().length];
            try {
                iArr[Theme.Light.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Theme.Dark.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Theme.System.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Theme.SystemDynamic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f38595a = iArr;
        }
    }

    /* JADX INFO: renamed from: o2.v$b */
    /* JADX INFO: compiled from: GeneralSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SettingHost f38596e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SettingHost settingHost) {
            super(0);
            this.f38596e = settingHost;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f38596e.mo36143e(new RowSnack.Message(C7996l.f30381rb));
        }
    }

    /* JADX INFO: renamed from: o2.v$c */
    /* JADX INFO: compiled from: GeneralSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/storage/Theme;", "Le7/E;", "c", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<SingleChoiceDialogPackager<Theme>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Theme f38597e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Ref4<Theme> f38598i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<Theme, Unit> f38599j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f38600k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ SettingHost f38601l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Activity f38602m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ boolean f38603n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Bus f38604o;

        /* JADX INFO: renamed from: o2.v$c$a */
        /* JADX INFO: compiled from: GeneralSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/storage/Theme;", "Le7/E;", "b", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<Theme>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Theme f38605e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<Theme> f38606i;

            /* JADX INFO: renamed from: o2.v$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: GeneralSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/storage/Theme;", "kotlin.jvm.PlatformType", "lhs", "rhs", "", "a", "(Lcom/adguard/android/storage/Theme;Lcom/adguard/android/storage/Theme;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11654a extends Lambda implements Function2<Theme, Theme, Integer> {

                /* JADX INFO: renamed from: e */
                public static final C11654a f38607e = new C11654a();

                public C11654a() {
                    super(2);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer mo40893invoke(Theme theme, Theme theme2) {
                    GeneralSettingActions generalSettingActions = GeneralSettingActions.f38594a;
                    Intrinsics3.m34264d(theme);
                    int iM36177c = generalSettingActions.m36177c(theme);
                    Intrinsics3.m34264d(theme2);
                    return Integer.valueOf(Intrinsics3.m34269i(iM36177c, generalSettingActions.m36177c(theme2)));
                }
            }

            /* JADX INFO: renamed from: o2.v$c$a$b */
            /* JADX INFO: compiled from: GeneralSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "Lcom/adguard/android/storage/Theme;", "theme", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/storage/Theme;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<ConstructRTI, Theme, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f38608e = new b();

                public b() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final void m36192a(ConstructRTI view, Theme theme) {
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(theme, "theme");
                    GeneralSettingActions generalSettingActions = GeneralSettingActions.f38594a;
                    int iM36179e = generalSettingActions.m36179e(theme);
                    int iM36178d = generalSettingActions.m36178d(theme);
                    view.setMiddleTitle(iM36179e);
                    view.setMiddleNote(iM36178d);
                    view.setMiddleNoteColorByAttr(C7986b.f27299t);
                    view.setCompoundButtonTalkback(iM36179e);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(ConstructRTI constructRTI, Theme theme) {
                    m36192a(constructRTI, theme);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: o2.v$c$a$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: GeneralSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/storage/Theme;", "theme", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/storage/Theme;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11655c extends Lambda implements Function2<Theme, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<Theme> f38609e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11655c(Ref4<Theme> ref4) {
                    super(2);
                    this.f38609e = ref4;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: a */
                public final void m36193a(Theme theme, Dialog dialog) {
                    Intrinsics3.m34267g(theme, "theme");
                    Intrinsics3.m34267g(dialog, "dialog");
                    this.f38609e.f36707e = theme;
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(Theme theme, Dialog dialog) {
                    m36193a(theme, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Theme theme, Ref4<Theme> ref4) {
                super(1);
                this.f38605e = theme;
                this.f38606i = ref4;
            }

            /* JADX INFO: renamed from: c */
            public static final int m36189c(Function2 tmp0, Object obj, Object obj2) {
                Intrinsics3.m34267g(tmp0, "$tmp0");
                return ((Number) tmp0.mo40893invoke(obj, obj2)).intValue();
            }

            /* JADX INFO: renamed from: b */
            public final void m36190b(Recycler3<Theme> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                List listM28194Z0 = _Collections.m28194Z0(Theme.getEntries());
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM28194Z0) {
                    if (((Theme) obj) != Theme.SystemDynamic || DynamicColors.isDynamicColorAvailable()) {
                        arrayList.add(obj);
                    }
                }
                final C11654a c11654a = C11654a.f38607e;
                recycler.m1801f(_Collections.m28185S0(arrayList, new Comparator() { // from class: o2.y
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        return GeneralSettingActions.c.a.m36189c(c11654a, obj2, obj3);
                    }
                }));
                recycler.m1800e(this.f38605e);
                recycler.m1798c(b.f38608e);
                recycler.m1799d(new C11655c(this.f38606i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<Theme> recycler3) {
                m36190b(recycler3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(Theme theme, Ref4<Theme> ref4, Function1<? super Theme, Unit> function1, View view, SettingHost settingHost, Activity activity, boolean z9, Bus bus) {
            super(1);
            this.f38597e = theme;
            this.f38598i = ref4;
            this.f38599j = function1;
            this.f38600k = view;
            this.f38601l = settingHost;
            this.f38602m = activity;
            this.f38603n = z9;
            this.f38604o = bus;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: d */
        public static final void m36185d(Ref4 newTheme, Function1 onThemeApplied, View sourceView, final SettingHost host, final Activity activity, final boolean z9, final Theme currentTheme, final Bus bus, Dialog it) {
            Intrinsics3.m34267g(newTheme, "$newTheme");
            Intrinsics3.m34267g(onThemeApplied, "$onThemeApplied");
            Intrinsics3.m34267g(sourceView, "$sourceView");
            Intrinsics3.m34267g(host, "$host");
            Intrinsics3.m34267g(activity, "$activity");
            Intrinsics3.m34267g(currentTheme, "$currentTheme");
            Intrinsics3.m34267g(bus, "$bus");
            Intrinsics3.m34267g(it, "it");
            final Theme theme = (Theme) newTheme.f36707e;
            if (theme != null) {
                onThemeApplied.invoke(theme);
                sourceView.postDelayed(new Runnable() { // from class: o2.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        GeneralSettingActions.c.m36186e(host, activity, theme, z9, currentTheme, bus);
                    }
                }, 300L);
            }
        }

        /* JADX INFO: renamed from: e */
        public static final void m36186e(SettingHost host, Activity activity, Theme it, boolean z9, Theme currentTheme, Bus bus) {
            Intrinsics3.m34267g(host, "$host");
            Intrinsics3.m34267g(activity, "$activity");
            Intrinsics3.m34267g(it, "$it");
            Intrinsics3.m34267g(currentTheme, "$currentTheme");
            Intrinsics3.m34267g(bus, "$bus");
            if (host.mo36147i() == null) {
                return;
            }
            MobileThemeChange.m1678b(activity, it, z9, currentTheme, z9, bus, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? null : null);
        }

        /* JADX INFO: renamed from: c */
        public final void m36187c(SingleChoiceDialogPackager<Theme> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f30626x4);
            singleChoiceDialog.m1356A(new a(this.f38597e, this.f38598i));
            final Ref4<Theme> ref4 = this.f38598i;
            final Function1<Theme, Unit> function1 = this.f38599j;
            final View view = this.f38600k;
            final SettingHost settingHost = this.f38601l;
            final Activity activity = this.f38602m;
            final boolean z9 = this.f38603n;
            final Theme theme = this.f38597e;
            final Bus bus = this.f38604o;
            singleChoiceDialog.m1289w(new DialogInterface.c() { // from class: o2.w
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    GeneralSettingActions.c.m36185d(ref4, function1, view, settingHost, activity, z9, theme, bus, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<Theme> singleChoiceDialogPackager) {
            m36187c(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m36177c(Theme theme) {
        int i10 = a.f38595a[theme.ordinal()];
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 3;
        }
        if (i10 == 3) {
            return 0;
        }
        if (i10 == 4) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d */
    public final int m36178d(Theme theme) {
        int i10 = a.f38595a[theme.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return 0;
        }
        if (i10 == 3) {
            return C7996l.f30497u4;
        }
        if (i10 == 4) {
            return C7996l.f30583w4;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: e */
    public final int m36179e(Theme theme) {
        Intrinsics3.m34267g(theme, "theme");
        int i10 = a.f38595a[theme.ordinal()];
        if (i10 == 1) {
            return C7996l.f30411s4;
        }
        if (i10 == 2) {
            return C7996l.f30368r4;
        }
        if (i10 == 3) {
            return C7996l.f30454t4;
        }
        if (i10 == 4) {
            return C7996l.f30540v4;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: f */
    public final void m36180f(SettingHost host) {
        Intrinsics3.m34267g(host, "host");
        Activity activityMo36149k = host.mo36149k();
        if (activityMo36149k == null) {
            return;
        }
        Navigation2.f32346a.m29048o(activityMo36149k, new Tuples[0], new b(host));
    }

    /* JADX INFO: renamed from: g */
    public final void m36181g(SettingHost host, Bus bus, Theme theme, boolean previousHighContrast, boolean highContrast) {
        Intrinsics3.m34267g(host, "host");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(theme, "theme");
        Activity activityMo36149k = host.mo36149k();
        if (activityMo36149k != null) {
            MobileThemeChange.m1678b(activityMo36149k, theme, highContrast, theme, previousHighContrast, bus, (96 & 32) != 0 ? null : Sets2.m28322e(ChangeThemeSupportActivity2.SlideWithLine), (96 & 64) != 0 ? null : null);
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m36182h(SettingHost host, Theme currentTheme, boolean currentHighContrast, Bus bus, View sourceView, Function1<? super Theme, Unit> onThemeApplied) {
        Intrinsics3.m34267g(host, "host");
        Intrinsics3.m34267g(currentTheme, "currentTheme");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(sourceView, "sourceView");
        Intrinsics3.m34267g(onThemeApplied, "onThemeApplied");
        Activity activityMo36149k = host.mo36149k();
        if (activityMo36149k == null) {
            return;
        }
        SingleChoiceDialogPackager2.m1359b(activityMo36149k, "Choose a color theme", null, sourceView, new c(currentTheme, new Ref4(), onThemeApplied, sourceView, host, activityMo36149k, currentHighContrast, bus), 4, null);
    }
}
