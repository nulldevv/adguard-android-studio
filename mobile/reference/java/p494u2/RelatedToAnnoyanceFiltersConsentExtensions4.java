package p494u2;

import android.app.Activity;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.List;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.C0280c;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p437p0.LocalizationManager;
import p438p1.FilterWithMeta;
import p449q1.LocalizationInfo;
import p483t2.FilterExtensions;
import p488t7.InterfaceC10177a;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p557N4.AbstractC1350S;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.Shadows;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: u2.g, reason: use source file name */
/* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001as\u0010\u0012\u001a\u00020\u000e*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0015\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a!\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"Lu2/f;", "LC5/c;", "Landroid/app/Activity;", "activityHolder", "", "Lp1/d;", "annoyanceFilters", "", "filterPolicyLink", "Lp0/a;", "localizationManager", "Landroid/view/View;", "sourceView", "Lkotlin/Function0;", "Le7/E;", "onDeclined", "onDismiss", "onEnabledButtonTapped", "e", "(Lu2/f;LC5/c;Ljava/util/List;Ljava/lang/String;Lp0/a;Landroid/view/View;Lt7/a;Lt7/a;Lt7/a;)V", "filterWithMeta", DateTokenConverter.CONVERTER_KEY, "(Lp0/a;Lp1/d;)Ljava/lang/String;", "c", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RelatedToAnnoyanceFiltersConsentExtensions4 {

    /* JADX INFO: renamed from: u2.g$a */
    /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f40148e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: u2.g$b */
    /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final b f40149e = new b();

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: u2.g$c */
    /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<FilterWithMeta> f40150e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f40151i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ LocalizationManager f40152j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Ref f40153k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC10177a<Unit> f40154l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ InterfaceC10177a<Unit> f40155m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ InterfaceC10177a<Unit> f40156n;

        /* JADX INFO: renamed from: u2.g$c$a */
        /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<FilterWithMeta> f40157e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f40158i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ LocalizationManager f40159j;

            /* JADX INFO: renamed from: u2.g$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11692a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ List<FilterWithMeta> f40160e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f40161i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ LocalizationManager f40162j;

                /* JADX INFO: renamed from: u2.g$c$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11693a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ List<FilterWithMeta> f40163e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ String f40164i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ LocalizationManager f40165j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11693a(List<? extends FilterWithMeta> list, String str, LocalizationManager localizationManager) {
                        super(1);
                        this.f40163e = list;
                        this.f40164i = str;
                        this.f40165j = localizationManager;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                        invoke2(list);
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(List<AbstractC1350S<?>> entities) {
                        Intrinsics3.m34267g(entities, "$this$entities");
                        entities.add(new RelatedToAnnoyanceFiltersConsentExtensions2(this.f40163e.size()));
                        List<FilterWithMeta> list = this.f40163e;
                        LocalizationManager localizationManager = this.f40165j;
                        ArrayList arrayList = new ArrayList();
                        for (FilterWithMeta filterWithMeta : list) {
                            arrayList.add(new RelatedToAnnoyanceFiltersConsentExtensions3(RelatedToAnnoyanceFiltersConsentExtensions4.m38292d(localizationManager, filterWithMeta), RelatedToAnnoyanceFiltersConsentExtensions4.m38291c(localizationManager, filterWithMeta), filterWithMeta.getFilter().getHomepage()));
                        }
                        entities.addAll(arrayList);
                        entities.add(new RelatedToAnnoyanceFiltersConsentExtensions(this.f40164i));
                    }
                }

                /* JADX INFO: renamed from: u2.g$c$a$a$b */
                /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final b f40166e = new b();

                    public b() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m38302a(DividerHandlers divider) {
                        Intrinsics3.m34267g(divider, "$this$divider");
                        divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(RelatedToAnnoyanceFiltersConsentExtensions2.class)));
                        divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(RelatedToAnnoyanceFiltersConsentExtensions.class)));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                        m38302a(dividerHandlers);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: u2.g$c$a$a$c, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/W;", "Le7/E;", "a", "(LN4/W;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11694c extends Lambda implements Function1<Shadows, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11694c f40167e = new C11694c();

                    public C11694c() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m38303a(Shadows shadows) {
                        Intrinsics3.m34267g(shadows, "$this$shadows");
                        shadows.m8681c(true);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Shadows shadows) {
                        m38303a(shadows);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11692a(List<? extends FilterWithMeta> list, String str, LocalizationManager localizationManager) {
                    super(1);
                    this.f40160e = list;
                    this.f40161i = str;
                    this.f40162j = localizationManager;
                }

                /* JADX INFO: renamed from: a */
                public final void m38301a(LinearRecyclerPackager linearRecycler) {
                    Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                    linearRecycler.m8719r(new C11693a(this.f40160e, this.f40161i, this.f40162j));
                    linearRecycler.m8718q(b.f40166e);
                    linearRecycler.m8708N(C11694c.f40167e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                    m38301a(linearRecyclerPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(List<? extends FilterWithMeta> list, String str, LocalizationManager localizationManager) {
                super(1);
                this.f40157e = list;
                this.f40158i = str;
                this.f40159j = localizationManager;
            }

            /* JADX INFO: renamed from: c */
            public static final void m38299c(List annoyanceFilters, String filterPolicyLink, LocalizationManager localizationManager, View view, Dialog dialog) {
                Intrinsics3.m34267g(annoyanceFilters, "$annoyanceFilters");
                Intrinsics3.m34267g(filterPolicyLink, "$filterPolicyLink");
                Intrinsics3.m34267g(localizationManager, "$localizationManager");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
                if (recyclerView == null) {
                    return;
                }
                LinearRecyclerPackager2.m8586d(recyclerView, null, new C11692a(annoyanceFilters, filterPolicyLink, localizationManager), 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m38300b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                customView.m1808c(true);
                final List<FilterWithMeta> list = this.f40157e;
                final String str = this.f40158i;
                final LocalizationManager localizationManager = this.f40159j;
                customView.m1806a(new ViewConfiguration() { // from class: u2.i
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        RelatedToAnnoyanceFiltersConsentExtensions4.c.a.m38299c(list, str, localizationManager, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m38300b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: u2.g$c$b */
        /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref f40168e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC10177a<Unit> f40169i;

            /* JADX INFO: renamed from: u2.g$c$b$a */
            /* JADX INFO: compiled from: RelatedToAnnoyanceFiltersConsentExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref f40170e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ InterfaceC10177a<Unit> f40171i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref ref, InterfaceC10177a<Unit> interfaceC10177a) {
                    super(1);
                    this.f40170e = ref;
                    this.f40171i = interfaceC10177a;
                }

                /* JADX INFO: renamed from: c */
                public static final void m38306c(Ref approved, InterfaceC10177a onEnabledButtonTapped, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(approved, "$approved");
                    Intrinsics3.m34267g(onEnabledButtonTapped, "$onEnabledButtonTapped");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    approved.f36704e = true;
                    onEnabledButtonTapped.invoke();
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m38307b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f28580B1);
                    final Ref ref = this.f40170e;
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f40171i;
                    positive.m1757e(new DialogInterface.b() { // from class: u2.j
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToAnnoyanceFiltersConsentExtensions4.c.b.a.m38306c(ref, interfaceC10177a, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m38307b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref ref, InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f40168e = ref;
                this.f40169i = interfaceC10177a;
            }

            /* JADX INFO: renamed from: a */
            public final void m38304a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f40168e, this.f40169i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m38304a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends FilterWithMeta> list, String str, LocalizationManager localizationManager, Ref ref, InterfaceC10177a<Unit> interfaceC10177a, InterfaceC10177a<Unit> interfaceC10177a2, InterfaceC10177a<Unit> interfaceC10177a3) {
            super(1);
            this.f40150e = list;
            this.f40151i = str;
            this.f40152j = localizationManager;
            this.f40153k = ref;
            this.f40154l = interfaceC10177a;
            this.f40155m = interfaceC10177a2;
            this.f40156n = interfaceC10177a3;
        }

        /* JADX INFO: renamed from: c */
        public static final void m38296c(Ref approved, InterfaceC10177a onDeclined, InterfaceC10177a onDismiss, Dialog it) {
            Intrinsics3.m34267g(approved, "$approved");
            Intrinsics3.m34267g(onDeclined, "$onDeclined");
            Intrinsics3.m34267g(onDismiss, "$onDismiss");
            Intrinsics3.m34267g(it, "it");
            if (!approved.f36704e) {
                onDeclined.invoke();
            }
            onDismiss.invoke();
        }

        /* JADX INFO: renamed from: b */
        public final void m38297b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28752F1);
            defaultDialog.m1298C(C7991g.f28399p, new a(this.f40150e, this.f40151i, this.f40152j));
            defaultDialog.m1296A(new b(this.f40153k, this.f40154l));
            final Ref ref = this.f40153k;
            final InterfaceC10177a<Unit> interfaceC10177a = this.f40155m;
            final InterfaceC10177a<Unit> interfaceC10177a2 = this.f40156n;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: u2.h
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    RelatedToAnnoyanceFiltersConsentExtensions4.c.m38296c(ref, interfaceC10177a, interfaceC10177a2, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m38297b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m38291c(LocalizationManager localizationManager, FilterWithMeta filterWithMeta) {
        String description;
        LocalizationInfo localizationInfoMo37175P0 = localizationManager.mo37175P0(filterWithMeta.m37226b());
        return (localizationInfoMo37175P0 == null || (description = localizationInfoMo37175P0.getDescription()) == null) ? filterWithMeta.getFilter().getDescription() : description;
    }

    /* JADX INFO: renamed from: d */
    public static final String m38292d(LocalizationManager localizationManager, FilterWithMeta filterWithMeta) {
        return FilterExtensions.m38038d(localizationManager, filterWithMeta);
    }

    /* JADX INFO: renamed from: e */
    public static final void m38293e(RelatedToAnnoyanceFiltersConsent relatedToAnnoyanceFiltersConsent, C0280c<Activity> activityHolder, List<? extends FilterWithMeta> annoyanceFilters, String filterPolicyLink, LocalizationManager localizationManager, View sourceView, InterfaceC10177a<Unit> onDeclined, InterfaceC10177a<Unit> onDismiss, InterfaceC10177a<Unit> onEnabledButtonTapped) {
        Intrinsics3.m34267g(relatedToAnnoyanceFiltersConsent, "<this>");
        Intrinsics3.m34267g(activityHolder, "activityHolder");
        Intrinsics3.m34267g(annoyanceFilters, "annoyanceFilters");
        Intrinsics3.m34267g(filterPolicyLink, "filterPolicyLink");
        Intrinsics3.m34267g(localizationManager, "localizationManager");
        Intrinsics3.m34267g(sourceView, "sourceView");
        Intrinsics3.m34267g(onDeclined, "onDeclined");
        Intrinsics3.m34267g(onDismiss, "onDismiss");
        Intrinsics3.m34267g(onEnabledButtonTapped, "onEnabledButtonTapped");
        Activity activityM1369a = activityHolder.m1369a();
        if (activityM1369a == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activityM1369a, "annoyance_filters_consent", null, sourceView, new c(annoyanceFilters, filterPolicyLink, localizationManager, new Ref(), onEnabledButtonTapped, onDeclined, onDismiss), 4, null);
    }
}
