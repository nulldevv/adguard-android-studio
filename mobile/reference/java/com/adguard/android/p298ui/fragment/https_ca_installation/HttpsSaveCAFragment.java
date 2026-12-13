package com.adguard.android.p298ui.fragment.https_ca_installation;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import androidx.core.app.NotificationCompat;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p298ui.activity.HttpsCaInstallationActivity;
import com.adguard.android.p298ui.fragment.https_ca_installation.HttpsSaveCAFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.extension.NavControllerExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructButton;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p090J.HttpsFilteringManager;
import p090J.SecurityCertificateType;
import p172R1.HttpsInstallTaskFragment;
import p266a5.Snack;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p343g5.FileManagerWrapper;
import p343g5.Navigation2;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p544z.EventName2;
import p544z.EventRefererPage;
import p554I2.HttpsSaveCaViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: HttpsSaveCAFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 C2\u00020\u0001:\u0001DB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J-\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001d\u0010\u0003J)\u0010!\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0016¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u000eH\u0002¢\u0006\u0004\b#\u0010\u0003J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020(H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010-R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R$\u0010B\u001a\u0012\u0012\u0004\u0012\u00020>0=j\b\u0012\u0004\u0012\u00020>`?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006E"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/https_ca_installation/HttpsSaveCAFragment;", "LR1/e;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "K", "()Lz/e;", "", "requestCode", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "onDestroyView", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "M", "LJ/i$c$b;", NotificationCompat.CATEGORY_EVENT, "N", "(LJ/i$c$b;)V", "LJ/i$c$a;", "O", "(LJ/i$c$a;)V", "sourceView", "S", "(Landroid/view/View;)V", "Lm3/e;", "o", "Le7/g;", "A", "()Lm3/e;", "bus", "LI2/J;", "p", "L", "()LI2/J;", "vm", "LJ/q;", "q", "LJ/q;", "certType", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "r", "Ljava/util/ArrayList;", "subscriptions", "s", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsSaveCAFragment extends HttpsInstallTaskFragment {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public SecurityCertificateType certType;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$b */
    /* JADX INFO: compiled from: HttpsSaveCAFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4840b extends Lambda implements InterfaceC10177a<String> {
        public C4840b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return HttpsSaveCAFragment.this.m18182L().m5022d(HttpsSaveCAFragment.this.certType);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$c */
    /* JADX INFO: compiled from: HttpsSaveCAFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4841c extends Lambda implements Function1<View, Unit> {
        public C4841c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18187a(View it) {
            Intrinsics3.m34267g(it, "it");
            HttpsSaveCAFragment.this.m18183M();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m18187a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$d */
    /* JADX INFO: compiled from: HttpsSaveCAFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4842d extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public C4842d(Object obj) {
            super(0, obj, HttpsSaveCAFragment.class, "nextButtonAction", "nextButtonAction()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((HttpsSaveCAFragment) this.receiver).m18183M();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$e */
    /* JADX INFO: compiled from: HttpsSaveCAFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4843e extends FunctionReferenceImpl implements Function1<HttpsFilteringManager.c.b, Unit> {
        public C4843e(Object obj) {
            super(1, obj, HttpsSaveCAFragment.class, "onCertificateExported", "onCertificateExported(Lcom/adguard/android/management/https/HttpsFilteringManager$ExportCertificateEvent$Success;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m18188b(HttpsFilteringManager.c.b p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((HttpsSaveCAFragment) this.receiver).m18184N(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpsFilteringManager.c.b bVar) {
            m18188b(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$f */
    /* JADX INFO: compiled from: HttpsSaveCAFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4844f extends FunctionReferenceImpl implements Function1<HttpsFilteringManager.c.a, Unit> {
        public C4844f(Object obj) {
            super(1, obj, HttpsSaveCAFragment.class, "onFailure", "onFailure(Lcom/adguard/android/management/https/HttpsFilteringManager$ExportCertificateEvent$Error;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m18189b(HttpsFilteringManager.c.a p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((HttpsSaveCAFragment) this.receiver).m18185O(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpsFilteringManager.c.a aVar) {
            m18189b(aVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g */
    /* JADX INFO: compiled from: HttpsSaveCAFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4845g extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FragmentActivity f17132i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$a */
        /* JADX INFO: compiled from: HttpsSaveCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public static final a f17133e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f29148Oc;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
                return spannedFromHtml == null ? "" : spannedFromHtml;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$b */
        /* JADX INFO: compiled from: HttpsSaveCAFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsSaveCAFragment f17134e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FragmentActivity f17135i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$b$a */
            /* JADX INFO: compiled from: HttpsSaveCAFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f17136e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m18194c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m18195b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29106Nc);
                    positive.m1757e(new DialogInterface.b() { // from class: R1.i
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            HttpsSaveCAFragment.C4845g.b.a.m18194c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m18195b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$g$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsSaveCAFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11147b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsSaveCAFragment f17137e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FragmentActivity f17138i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11147b(HttpsSaveCAFragment httpsSaveCAFragment, FragmentActivity fragmentActivity) {
                    super(1);
                    this.f17137e = httpsSaveCAFragment;
                    this.f17138i = fragmentActivity;
                }

                /* JADX INFO: renamed from: c */
                public static final void m18197c(HttpsSaveCAFragment this$0, FragmentActivity activity, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m18182L().m7880a(EventName2.NextFilteringIsSafeClick, EventRefererPage.HttpsFilteringIsSafeScreen);
                    this$0.m18182L().m5024f();
                    dialog.dismiss();
                    activity.finish();
                }

                /* JADX INFO: renamed from: b */
                public final void m18198b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f29064Mc);
                    final HttpsSaveCAFragment httpsSaveCAFragment = this.f17137e;
                    final FragmentActivity fragmentActivity = this.f17138i;
                    neutral.m1757e(new DialogInterface.b() { // from class: R1.j
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            HttpsSaveCAFragment.C4845g.b.C11147b.m18197c(httpsSaveCAFragment, fragmentActivity, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m18198b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(HttpsSaveCAFragment httpsSaveCAFragment, FragmentActivity fragmentActivity) {
                super(1);
                this.f17134e = httpsSaveCAFragment;
                this.f17135i = fragmentActivity;
            }

            /* JADX INFO: renamed from: a */
            public final void m18192a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(a.f17136e);
                buttons.m1770o(new C11147b(this.f17134e, this.f17135i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m18192a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4845g(FragmentActivity fragmentActivity) {
            super(1);
            this.f17132i = fragmentActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m18190a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29190Pc);
            defaultDialog.m1281o().m1317i(a.f17133e);
            defaultDialog.m1296A(new b(HttpsSaveCAFragment.this, this.f17132i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m18190a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4846h extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17139e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4846h(String str) {
            super(0);
            this.f17139e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f17139e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$i */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4847i extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17140e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4847i(String str) {
            super(0);
            this.f17140e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f17140e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4848j extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f17141e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4848j(Fragment fragment) {
            super(0);
            this.f17141e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f17141e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4849k extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17142e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4849k(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f17142e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f17142e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$l */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4850l extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f17143e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4850l(Lazy5 lazy5) {
            super(0);
            this.f17143e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f17143e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.https_ca_installation.HttpsSaveCAFragment$m */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4851m extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17144e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f17145i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4851m(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f17144e = interfaceC10177a;
            this.f17145i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f17144e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f17145i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public HttpsSaveCAFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C4846h(null));
        C4847i c4847i = new C4847i(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C4849k(new C4848j(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(HttpsSaveCaViewModel.class), new C4850l(lazy5M27661a), new C4851m(null, lazy5M27661a), c4847i);
        this.certType = SecurityCertificateType.Personal;
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: renamed from: A */
    private final Bus m18169A() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: P */
    public static final void m18178P(HttpsSaveCAFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m18183M();
    }

    /* JADX INFO: renamed from: Q */
    public static final void m18179Q(HttpsSaveCAFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34264d(view);
        this$0.m18186S(view);
    }

    /* JADX INFO: renamed from: R */
    public static final void m18180R(View view, HttpsSaveCAFragment this$0, View view2) {
        Intrinsics3.m34267g(view, "$view");
        Intrinsics3.m34267g(this$0, "this$0");
        Navigation2 navigation2 = Navigation2.f32346a;
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Navigation2.m29027F(navigation2, context, this$0.m18182L().m5023e(), null, false, 12, null);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.AdGuardCertificateScreen;
    }

    /* JADX INFO: renamed from: L */
    public final HttpsSaveCaViewModel m18182L() {
        return (HttpsSaveCaViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: M */
    public final void m18183M() {
        m18182L().m7880a(EventName2.SaveCertificateClick, mo9433c());
        if (!AndroidVersion.f36465a.m33750g()) {
            m10277B(true);
            FragmentActivity activity = getActivity();
            if (activity != null) {
                Navigation2.m29032x(Navigation2.f32346a, activity, HttpsCaInstallationActivity.class, null, null, null, 0, 60, null);
                return;
            }
            return;
        }
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("cert_type") : null;
        SecurityCertificateType securityCertificateType = serializable instanceof SecurityCertificateType ? (SecurityCertificateType) serializable : null;
        if (securityCertificateType == null) {
            securityCertificateType = SecurityCertificateType.Personal;
        }
        this.certType = securityCertificateType;
        FileManagerWrapper.f32338a.m29011j(this, 42, new C4840b(), "application/x-x509-ca-cert");
    }

    /* JADX INFO: renamed from: N */
    public final void m18184N(HttpsFilteringManager.c.b event) {
        int i10 = C7990f.f27769T;
        Bundle bundle = new Bundle();
        bundle.putSerializable("cert_type", this.certType);
        bundle.putString("cert_file_name", event.getFileName());
        BundleExtensions.m39803i(bundle, mo9433c());
        Unit unit = Unit.f31232a;
        m14045o(i10, bundle);
        m18169A().mo35004d(Reflection.m34216b(HttpsFilteringManager.c.b.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    public final void m18185O(HttpsFilteringManager.c.a event) {
        View view = getView();
        if (view != null) {
            ((Snack) new Snack(view).m14362r(C7996l.f28980Kc)).m14378D(C7996l.f29022Lc, new C4841c()).m14369y();
        }
        m18169A().mo35004d(Reflection.m34216b(event.getClass()));
    }

    /* JADX INFO: renamed from: S */
    public final void m18186S(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Ignore HTTPS filtering dialog", null, sourceView, new C4845g(activity), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 42 || resultCode != -1 || data == null || (data2 = data.getData()) == null) {
            return;
        }
        m18182L().m5021c(data2, this.certType);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28311c2, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Bus.a.m35008c(m18169A(), this.subscriptions, false, 2, null);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics3.m34267g(permissions, "permissions");
        Intrinsics3.m34267g(grantResults, "grantResults");
        FragmentExtensions.m23998g(this, grantResults, new C4842d(this), C7996l.f28980Kc, requestCode, FileManagerWrapper.a.WRITE);
    }

    @Override // p172R1.HttpsInstallTaskFragment, p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        NavGraph navGraphM24002a;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c != null && (navGraphM24002a = NavControllerExtensions.m24002a(navControllerM23994c)) != null && navGraphM24002a.getStartDestId() == C7990f.f27775T5) {
            view.findViewById(C7990f.f27993n1).setVisibility(8);
        }
        Button button = (Button) view.findViewById(C7990f.f27809W6);
        button.setText(AndroidVersion.f36465a.m33750g() ? getString(C7996l.f28896Ic) : getString(C7996l.f28938Jc));
        button.setOnClickListener(new View.OnClickListener() { // from class: R1.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HttpsSaveCAFragment.m18178P(this.f8753e, view2);
            }
        });
        ((ConstructButton) view.findViewById(C7990f.f27765S6)).setOnClickListener(new View.OnClickListener() { // from class: R1.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HttpsSaveCAFragment.m18179Q(this.f8754e, view2);
            }
        });
        ((ImageView) view.findViewById(C7990f.f27608E3)).setOnClickListener(new View.OnClickListener() { // from class: R1.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HttpsSaveCAFragment.m18180R(view, this, view2);
            }
        });
        this.subscriptions.add(m18169A().mo35002b(Reflection.m34216b(HttpsFilteringManager.c.b.class), true, true, true, new C4843e(this)));
        this.subscriptions.add(m18169A().mo35002b(Reflection.m34216b(HttpsFilteringManager.c.a.class), true, true, true, new C4844f(this)));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m18182L(), null, 1, null);
    }
}
