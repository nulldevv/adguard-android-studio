package p510I3;

import android.animation.Animator;
import android.content.Context;
import android.transition.Scene;
import android.transition.TransitionManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p013B3.SceneInflater;
import p016B6.InterfaceC0107a;
import p022C3.ActInflater;
import p022C3.CustomActInflater;
import p022C3.DefaultActInflater;
import p040E3.ActMeta;
import p040E3.Acts2;
import p049F3.SceneStartPayload;
import p284d4.Animation;
import p362l2.C6505e;
import p362l2.C6506f;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Iterables2;
import p402p2.Bus;
import p402p2.ChannelExtensions;
import p402p2.Threading;
import p402p2.WorkExecutor;
import p444t4.Threader;
import p493y3.ResizeFadeInTranslation;
import p503z3.ActType;
import p503z3.DialogInterface;
import p503z3.NavigationBackPolicy;
import p503z3.NavigationBackStack;
import p503z3.NavigationBackStack2;
import p503z3.SceneDialog;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I3.k, reason: use source file name */
/* JADX INFO: compiled from: SceneDialogViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\r\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b \u0010!J%\u0010(\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J+\u0010+\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00022\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b+\u0010,J'\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020-2\u0006\u00102\u001a\u0002012\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b3\u00104R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R&\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010CR\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020-0E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0014R\u0019\u0010U\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010R8F¢\u0006\u0006\u001a\u0004\bS\u0010TR\u001c\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010V8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010WR\u001c\u0010[\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010ZR\u001c\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010]R\u001c\u0010a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010_8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010`¨\u0006b"}, m19802d2 = {"LI3/k;", "LI3/a;", "Lz3/n;", "Lp2/e;", "bus", "Lt4/t;", "threader", "Lp2/O;", "setUpExecutor", "Lkotlin/Function1;", "Lkotlin/Function0;", "Lm6/E;", "runPayload", "<init>", "(Lp2/e;Lt4/t;Lp2/O;Lkotlin/jvm/functions/Function1;)V", "Lp2/M;", "threading", "(Lp2/e;Lt4/t;Lp2/M;)V", "", IntegerTokenConverter.CONVERTER_KEY, "()Z", "h", "Landroid/view/ViewGroup;", "rootView", "dialog", "x", "(Landroid/view/ViewGroup;Lz3/n;)V", "", "id", "A", "(Landroid/view/ViewGroup;Lz3/n;I)V", "dismiss", "F", "(LB6/a;)V", "", "confirmationCode", "LE3/b;", "acts", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "E", "(JLE3/b;Landroid/content/Context;)V", "dismissImmediately", "C", "(Landroid/view/ViewGroup;Lz3/n;LB6/a;)V", "LC3/a;", "inflater", "D", "(LC3/a;Landroid/view/ViewGroup;Lz3/n;)V", "LE3/a;", "meta", "y", "(LE3/a;Landroid/content/Context;)LC3/a;", "c", "Lp2/e;", DateTokenConverter.CONVERTER_KEY, "Lt4/t;", "e", "Lp2/O;", "f", "Lkotlin/jvm/functions/Function1;", "g", "LB6/a;", "LB3/t;", "LB3/t;", "sceneInflater", "LF3/c;", "LF3/c;", "startPayload", "", "j", "Ljava/util/List;", "inflaters", "Lz3/k;", "k", "Lz3/k;", "navigationBackStack", "Lz3/j;", "l", "Lz3/j;", "navigationBackPolicy", "hideNotificationPanel", "Lz3/c$b;", "z", "()Lz3/c$b;", "onDismissListener", "Lz3/c$e;", "()Lz3/c$e;", "onShowListener", "Lz3/c$a;", "()Lz3/c$a;", "onActivityResultListener", "Lz3/c$d;", "()Lz3/c$d;", "onPermissionRequestResultListener", "Lz3/c$c;", "()Lz3/c$c;", "onPauseListener", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SceneDialogViewModel3 extends AbstractDialogViewModel<SceneDialog> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Threader threader;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final WorkExecutor setUpExecutor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Function1<InterfaceC0107a<Unit>, Unit> runPayload;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public InterfaceC0107a<Unit> dismiss;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public SceneInflater sceneInflater;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public SceneStartPayload startPayload;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public List<? extends ActInflater> inflaters;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public NavigationBackStack navigationBackStack;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public NavigationBackPolicy navigationBackPolicy;

    /* JADX INFO: renamed from: I3.k$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SceneDialogViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lkotlin/Function0;", "Lm6/E;", "it", "a", "(LB6/a;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class Function0 extends Lambda implements Function1<InterfaceC0107a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f2088e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function0(Threading threading) {
            super(1);
            this.f2088e = threading;
        }

        /* JADX INFO: renamed from: a */
        public final void m2447a(InterfaceC0107a<Unit> it) {
            Intrinsics.m19859f(it, "it");
            this.f2088e.getBackground().mo22949a(it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC0107a<? extends Unit> interfaceC0107a) {
            m2447a(interfaceC0107a);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: I3.k$b */
    /* JADX INFO: compiled from: SceneDialogViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2089a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f2090b;

        static {
            int[] iArr = new int[NavigationBackPolicy.values().length];
            try {
                iArr[NavigationBackPolicy.Ignore.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NavigationBackPolicy.Close.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NavigationBackPolicy.Default.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2089a = iArr;
            int[] iArr2 = new int[ActType.values().length];
            try {
                iArr2[ActType.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ActType.Custom.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f2090b = iArr2;
        }
    }

    /* JADX INFO: renamed from: I3.k$c */
    /* JADX INFO: compiled from: SceneDialogViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f2091e = new c();

        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }
    }

    /* JADX INFO: renamed from: I3.k$e */
    /* JADX INFO: compiled from: SceneDialogViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SceneStartPayload f2097e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ViewGroup f2098i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SceneDialogViewModel3 f2099j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ SceneDialog f2100k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(SceneStartPayload sceneStartPayload, ViewGroup viewGroup, SceneDialogViewModel3 sceneDialogViewModel3, SceneDialog sceneDialog) {
            super(0);
            this.f2097e = sceneStartPayload;
            this.f2098i = viewGroup;
            this.f2099j = sceneDialogViewModel3;
            this.f2100k = sceneDialog;
        }

        /* JADX INFO: renamed from: b */
        public static final void m2449b(Integer num, SceneDialogViewModel3 this$0, ViewGroup rootView, SceneDialog dialog) {
            Intrinsics.m19859f(this$0, "this$0");
            Intrinsics.m19859f(rootView, "$rootView");
            Intrinsics.m19859f(dialog, "$dialog");
            if (num != null) {
                this$0.m2439A(rootView, dialog, num.intValue());
            } else {
                dialog.dismiss();
            }
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            final Integer numInvoke = this.f2097e.m1632a().invoke(this.f2098i);
            if (System.currentTimeMillis() - jCurrentTimeMillis < 450.0d) {
                this.f2099j.threader.mo24719b(450L);
            }
            final ViewGroup viewGroup = this.f2098i;
            final SceneDialogViewModel3 sceneDialogViewModel3 = this.f2099j;
            final SceneDialog sceneDialog = this.f2100k;
            viewGroup.post(new Runnable() { // from class: I3.l
                @Override // java.lang.Runnable
                public final void run() {
                    SceneDialogViewModel3.e.m2449b(numInvoke, sceneDialogViewModel3, viewGroup, sceneDialog);
                }
            });
        }
    }

    /* JADX INFO: renamed from: I3.k$f */
    /* JADX INFO: compiled from: SceneDialogViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Acts2 f2101e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SceneDialogViewModel3 f2102i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f2103j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ long f2104k;

        /* JADX INFO: renamed from: I3.k$f$a */
        /* JADX INFO: compiled from: SceneDialogViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LF3/c;", "payload", "Lm6/E;", "a", "(LF3/c;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SceneStartPayload, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SceneDialogViewModel3 f2105e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SceneDialogViewModel3 sceneDialogViewModel3) {
                super(1);
                this.f2105e = sceneDialogViewModel3;
            }

            /* JADX INFO: renamed from: a */
            public final void m2450a(SceneStartPayload sceneStartPayload) {
                this.f2105e.startPayload = sceneStartPayload;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SceneStartPayload sceneStartPayload) {
                m2450a(sceneStartPayload);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: I3.k$f$b */
        /* JADX INFO: compiled from: SceneDialogViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lz3/l;", "policy", "Lm6/E;", "a", "(Lz3/l;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<NavigationBackStack2, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SceneDialogViewModel3 f2106e;

            /* JADX INFO: renamed from: I3.k$f$b$a */
            /* JADX INFO: compiled from: SceneDialogViewModel.kt */
            @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC0107a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SceneDialogViewModel3 f2107e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(SceneDialogViewModel3 sceneDialogViewModel3) {
                    super(0);
                    this.f2107e = sceneDialogViewModel3;
                }

                @Override // p016B6.InterfaceC0107a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f18551a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    InterfaceC0107a interfaceC0107a = this.f2107e.dismiss;
                    if (interfaceC0107a != null) {
                        interfaceC0107a.invoke();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(SceneDialogViewModel3 sceneDialogViewModel3) {
                super(1);
                this.f2106e = sceneDialogViewModel3;
            }

            /* JADX INFO: renamed from: a */
            public final void m2451a(NavigationBackStack2 policy) {
                Intrinsics.m19859f(policy, "policy");
                SceneDialogViewModel3 sceneDialogViewModel3 = this.f2106e;
                sceneDialogViewModel3.navigationBackStack = new NavigationBackStack(policy, new a(sceneDialogViewModel3));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NavigationBackStack2 navigationBackStack2) {
                m2451a(navigationBackStack2);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: I3.k$f$c */
        /* JADX INFO: compiled from: SceneDialogViewModel.kt */
        @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lz3/j;", "policy", "Lm6/E;", "a", "(Lz3/j;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<NavigationBackPolicy, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SceneDialogViewModel3 f2108e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(SceneDialogViewModel3 sceneDialogViewModel3) {
                super(1);
                this.f2108e = sceneDialogViewModel3;
            }

            /* JADX INFO: renamed from: a */
            public final void m2452a(NavigationBackPolicy policy) {
                Intrinsics.m19859f(policy, "policy");
                this.f2108e.navigationBackPolicy = policy;
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NavigationBackPolicy navigationBackPolicy) {
                m2452a(navigationBackPolicy);
                return Unit.f18551a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Acts2 acts2, SceneDialogViewModel3 sceneDialogViewModel3, Context context, long j9) {
            super(0);
            this.f2101e = acts2;
            this.f2102i = sceneDialogViewModel3;
            this.f2103j = context;
            this.f2104k = j9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Acts2 acts2 = this.f2101e;
            SceneDialogViewModel3 sceneDialogViewModel3 = this.f2102i;
            Context context = this.f2103j;
            ArrayList arrayList = new ArrayList(Iterables2.m22336x(acts2, 10));
            Iterator<ActMeta> it = acts2.iterator();
            while (it.hasNext()) {
                arrayList.add(sceneDialogViewModel3.m2445y(it.next(), context));
            }
            SceneDialogViewModel3 sceneDialogViewModel4 = this.f2102i;
            long j9 = this.f2104k;
            sceneDialogViewModel4.inflaters = arrayList;
            Bus bus = sceneDialogViewModel4.bus;
            List list = sceneDialogViewModel4.inflaters;
            if (list == null) {
                Intrinsics.m19876w("inflaters");
                list = null;
            }
            bus.mo23020b(Reflection.m19809b(SceneDialogViewModel2.class), new SceneDialogViewModel2(j9, list, sceneDialogViewModel4.sceneInflater, new a(sceneDialogViewModel4), new b(sceneDialogViewModel4), new c(sceneDialogViewModel4)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SceneDialogViewModel3(Bus bus, Threader threader, WorkExecutor workExecutor, Function1<? super InterfaceC0107a<Unit>, Unit> function1) {
        this.bus = bus;
        this.threader = threader;
        this.setUpExecutor = workExecutor;
        this.runPayload = function1;
        this.sceneInflater = new SceneInflater();
    }

    /* JADX INFO: renamed from: B */
    public static final void m2426B(ViewGroup rootView, SceneDialogViewModel3 this$0, SceneDialog dialog, int i9) {
        Intrinsics.m19859f(rootView, "$rootView");
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(dialog, "$dialog");
        Animator animatorM14349q = Animation.f12118a.m14349q(rootView, 200L);
        animatorM14349q.addListener(this$0.new d(animatorM14349q, rootView, dialog, i9));
        animatorM14349q.start();
    }

    /* JADX INFO: renamed from: A */
    public final void m2439A(final ViewGroup rootView, final SceneDialog dialog, final int id) {
        Intrinsics.m19859f(rootView, "rootView");
        Intrinsics.m19859f(dialog, "dialog");
        rootView.post(new Runnable() { // from class: I3.j
            @Override // java.lang.Runnable
            public final void run() {
                SceneDialogViewModel3.m2426B(rootView, this, dialog, id);
            }
        });
    }

    /* JADX INFO: renamed from: C */
    public final void m2440C(ViewGroup rootView, SceneDialog dialog, InterfaceC0107a<Unit> dismissImmediately) {
        Intrinsics.m19859f(rootView, "rootView");
        Intrinsics.m19859f(dialog, "dialog");
        Intrinsics.m19859f(dismissImmediately, "dismissImmediately");
        this.sceneInflater.m347h(rootView, dismissImmediately);
        SceneStartPayload sceneStartPayload = this.startPayload;
        Object next = null;
        this.startPayload = null;
        if (sceneStartPayload != null) {
            View viewInflate = LayoutInflater.from(rootView.getContext()).inflate(C6506f.f17085m, rootView, false);
            if (!sceneStartPayload.getShowPreloader()) {
                viewInflate.findViewById(C6505e.f17021Q).setVisibility(4);
            }
            rootView.addView(viewInflate);
            this.runPayload.invoke(new e(sceneStartPayload, rootView, this, dialog));
            return;
        }
        NavigationBackStack navigationBackStack = this.navigationBackStack;
        if (navigationBackStack == null) {
            Intrinsics.m19876w("navigationBackStack");
            navigationBackStack = null;
        }
        navigationBackStack.m26365b();
        List<? extends ActInflater> list = this.inflaters;
        if (list == null) {
            Intrinsics.m19876w("inflaters");
            list = null;
        }
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int id = ((ActInflater) next).getId();
                do {
                    Object next2 = it.next();
                    int id2 = ((ActInflater) next2).getId();
                    if (id > id2) {
                        next = next2;
                        id = id2;
                    }
                } while (it.hasNext());
            }
        }
        ActInflater actInflater = (ActInflater) next;
        if (actInflater != null) {
            m2441D(actInflater, rootView, dialog);
        } else {
            dialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m2441D(ActInflater inflater, ViewGroup rootView, SceneDialog dialog) {
        NavigationBackStack navigationBackStack = this.navigationBackStack;
        if (navigationBackStack == null) {
            Intrinsics.m19876w("navigationBackStack");
            navigationBackStack = null;
        }
        navigationBackStack.m26366c(inflater.getId());
        inflater.mo618e(rootView, dialog, this.sceneInflater.m341b(rootView));
        this.sceneInflater.m350k(rootView);
    }

    /* JADX INFO: renamed from: E */
    public final void m2442E(long confirmationCode, Acts2 acts, Context context) {
        Intrinsics.m19859f(acts, "acts");
        Intrinsics.m19859f(context, "context");
        ChannelExtensions.m23035c(this.bus, 100L, new Object[]{Reflection.m19809b(SceneDialogViewModel.class)}, (SyslogConstants.LOG_ALERT & 8) != 0 ? null : "Start the '" + getDialogName() + "' scene dialog set up", (SyslogConstants.LOG_ALERT & 16) != 0 ? false : false, (SyslogConstants.LOG_ALERT & 32) != 0 ? false : false, (SyslogConstants.LOG_ALERT & 64) != 0 ? null : null, (SyslogConstants.LOG_ALERT & 128) != 0 ? null : new f(acts, this, context, confirmationCode), this.setUpExecutor);
    }

    /* JADX INFO: renamed from: F */
    public final void m2443F(InterfaceC0107a<Unit> dismiss) {
        Intrinsics.m19859f(dismiss, "dismiss");
        this.dismiss = dismiss;
        this.sceneInflater.m349j(dismiss);
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: c */
    public boolean mo2407c() {
        return this.sceneInflater.getHideNotificationPanel();
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: d */
    public DialogInterface.a<SceneDialog> mo2408d() {
        this.sceneInflater.m342c();
        return null;
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: e */
    public DialogInterface.c<SceneDialog> mo2409e() {
        this.sceneInflater.m344e();
        return null;
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: f */
    public DialogInterface.d<SceneDialog> mo2410f() {
        this.sceneInflater.m345f();
        return null;
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: g */
    public DialogInterface.e<SceneDialog> mo2411g() {
        this.sceneInflater.m346g();
        return null;
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: h */
    public boolean mo2412h() {
        return this.sceneInflater.getIsConfigured();
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: i */
    public boolean mo2413i() {
        return (this.inflaters == null || this.navigationBackStack == null) ? false : true;
    }

    /* JADX INFO: renamed from: x */
    public final void m2444x(ViewGroup rootView, SceneDialog dialog) {
        Intrinsics.m19859f(rootView, "rootView");
        Intrinsics.m19859f(dialog, "dialog");
        NavigationBackPolicy navigationBackPolicy = this.navigationBackPolicy;
        NavigationBackStack navigationBackStack = null;
        if (navigationBackPolicy == null) {
            Intrinsics.m19876w("navigationBackPolicy");
            navigationBackPolicy = null;
        }
        int i9 = b.f2089a[navigationBackPolicy.ordinal()];
        if (i9 == 2) {
            InterfaceC0107a<Unit> interfaceC0107a = this.dismiss;
            if (interfaceC0107a != null) {
                interfaceC0107a.invoke();
                return;
            }
            return;
        }
        if (i9 != 3) {
            return;
        }
        NavigationBackStack navigationBackStack2 = this.navigationBackStack;
        if (navigationBackStack2 == null) {
            Intrinsics.m19876w("navigationBackStack");
        } else {
            navigationBackStack = navigationBackStack2;
        }
        Integer numM26364a = navigationBackStack.m26364a();
        if (numM26364a != null) {
            m2439A(rootView, dialog, numM26364a.intValue());
        }
    }

    /* JADX INFO: renamed from: y */
    public final ActInflater m2445y(ActMeta meta, Context context) {
        int i9 = b.f2090b[meta.getType().ordinal()];
        if (i9 == 1) {
            return new DefaultActInflater(meta.getId(), context);
        }
        if (i9 == 2) {
            return new CustomActInflater(meta.getId());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: z */
    public final DialogInterface.b<SceneDialog> m2446z() {
        this.sceneInflater.m343d();
        return null;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SceneDialogViewModel3(Bus bus, Threader threader, Threading threading) {
        this(bus, threader, threading.getBackground(), new Function0(threading));
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threader, "threader");
        Intrinsics.m19859f(threading, "threading");
    }

    /* JADX INFO: renamed from: I3.k$d */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m19801d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m19802d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Lm6/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Animator f2093b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ViewGroup f2094c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SceneDialog f2095d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f2096e;

        public d(Animator animator, ViewGroup viewGroup, SceneDialog sceneDialog, int i9) {
            this.f2093b = animator;
            this.f2094c = viewGroup;
            this.f2095d = sceneDialog;
            this.f2096e = i9;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            List list = SceneDialogViewModel3.this.inflaters;
            Object obj = null;
            if (list == null) {
                Intrinsics.m19876w("inflaters");
                list = null;
            }
            for (Object obj2 : list) {
                if (((ActInflater) obj2).getId() == this.f2096e) {
                    obj = obj2;
                    break;
                }
            }
            ActInflater actInflater = (ActInflater) obj;
            if (actInflater == null) {
                InterfaceC0107a interfaceC0107a = SceneDialogViewModel3.this.dismiss;
                if (interfaceC0107a != null) {
                    interfaceC0107a.invoke();
                    return;
                }
                return;
            }
            Scene sceneForLayout = Scene.getSceneForLayout(this.f2094c, actInflater.getLayoutId(), this.f2094c.getContext());
            ResizeFadeInTranslation resizeFadeInTranslation = new ResizeFadeInTranslation(C6505e.f17060z, c.f2091e);
            resizeFadeInTranslation.m26193d(300L);
            TransitionManager.go(sceneForLayout, resizeFadeInTranslation);
            this.f2094c.removeAllViews();
            SceneDialogViewModel3.this.m2441D(actInflater, this.f2094c, this.f2095d);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }
    }
}
