package p555I4;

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
import p005A4.SceneInflater;
import p015B4.ActInflater;
import p015B4.CustomActInflater;
import p015B4.DefaultActInflater;
import p035D4.ActMeta;
import p035D4.Acts2;
import p045E4.SceneStartPayload;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Iterables2;
import p354h5.Animation;
import p363i3.C8499f;
import p363i3.C8500g;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Threading;
import p407m3.WorkExecutor;
import p488t7.InterfaceC10177a;
import p507v4.ResizeFadeInTranslation;
import p530x5.Threader;
import p539y4.ActType;
import p539y4.DialogInterface;
import p539y4.NavigationBackPolicy;
import p539y4.NavigationBackStack;
import p539y4.NavigationBackStack2;
import p539y4.SceneDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I4.k, reason: use source file name */
/* JADX INFO: compiled from: SceneDialogViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B;\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0018\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0004\b\r\u0010\u000eB!\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\r\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u001d\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u001b\u0010 \u001a\u00020\u000b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b \u0010!J%\u0010(\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010'\u001a\u00020&¢\u0006\u0004\b(\u0010)J+\u0010+\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00022\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b+\u0010,J'\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020-2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b/\u00100J\u001f\u00103\u001a\u00020-2\u0006\u00102\u001a\u0002012\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b3\u00104R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R&\u0010\f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\u000b0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u001e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010CR\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020-0E8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010L\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010Q\u001a\u00020\u00128VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\u0014R\u0019\u0010U\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010R8F¢\u0006\u0006\u001a\u0004\bS\u0010TR\u001c\u0010X\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010V8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b=\u0010WR\u001c\u0010[\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010Y8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b7\u0010ZR\u001c\u0010^\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\\8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010]R\u001c\u0010a\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010_8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010`¨\u0006b"}, m34209d2 = {"LI4/k;", "LI4/a;", "Ly4/p;", "Lm3/e;", "bus", "Lx5/u;", "threader", "Lm3/P;", "setUpExecutor", "Lkotlin/Function1;", "Lkotlin/Function0;", "Le7/E;", "runPayload", "<init>", "(Lm3/e;Lx5/u;Lm3/P;Lkotlin/jvm/functions/Function1;)V", "Lm3/N;", "threading", "(Lm3/e;Lx5/u;Lm3/N;)V", "", IntegerTokenConverter.CONVERTER_KEY, "()Z", "h", "Landroid/view/ViewGroup;", "rootView", "dialog", "x", "(Landroid/view/ViewGroup;Ly4/p;)V", "", "id", "A", "(Landroid/view/ViewGroup;Ly4/p;I)V", "dismiss", "F", "(Lt7/a;)V", "", "confirmationCode", "LD4/b;", "acts", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "E", "(JLD4/b;Landroid/content/Context;)V", "dismissImmediately", "C", "(Landroid/view/ViewGroup;Ly4/p;Lt7/a;)V", "LB4/a;", "inflater", "D", "(LB4/a;Landroid/view/ViewGroup;Ly4/p;)V", "LD4/a;", "meta", "y", "(LD4/a;Landroid/content/Context;)LB4/a;", "c", "Lm3/e;", DateTokenConverter.CONVERTER_KEY, "Lx5/u;", "e", "Lm3/P;", "f", "Lkotlin/jvm/functions/Function1;", "g", "Lt7/a;", "LA4/A;", "LA4/A;", "sceneInflater", "LE4/j;", "LE4/j;", "startPayload", "", "j", "Ljava/util/List;", "inflaters", "Ly4/m;", "k", "Ly4/m;", "navigationBackStack", "Ly4/l;", "l", "Ly4/l;", "navigationBackPolicy", "hideNotificationPanel", "Ly4/d$c;", "z", "()Ly4/d$c;", "onDismissListener", "Ly4/d$f;", "()Ly4/d$f;", "onShowListener", "Ly4/d$a;", "()Ly4/d$a;", "onActivityResultListener", "Ly4/d$e;", "()Ly4/d$e;", "onPermissionRequestResultListener", "Ly4/d$d;", "()Ly4/d$d;", "onPauseListener", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SceneDialogViewModel3 extends AbstractDialogViewModel<SceneDialog> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Threader threader;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final WorkExecutor setUpExecutor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Function1<InterfaceC10177a<Unit>, Unit> runPayload;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> dismiss;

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

    /* JADX INFO: renamed from: I4.k$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SceneDialogViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "it", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class Function0 extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Threading f5366e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Function0(Threading threading) {
            super(1);
            this.f5366e = threading;
        }

        /* JADX INFO: renamed from: a */
        public final void m6328a(InterfaceC10177a<Unit> it) {
            Intrinsics3.m34267g(it, "it");
            this.f5366e.getBackground().mo34931d(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m6328a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I4.k$b */
    /* JADX INFO: compiled from: SceneDialogViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5367a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f5368b;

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
            f5367a = iArr;
            int[] iArr2 = new int[ActType.values().length];
            try {
                iArr2[ActType.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ActType.Custom.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f5368b = iArr2;
        }
    }

    /* JADX INFO: renamed from: I4.k$c */
    /* JADX INFO: compiled from: SceneDialogViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final c f5369e = new c();

        public c() {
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

    /* JADX INFO: renamed from: I4.k$e */
    /* JADX INFO: compiled from: SceneDialogViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SceneStartPayload f5375e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ViewGroup f5376i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SceneDialogViewModel3 f5377j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ SceneDialog f5378k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(SceneStartPayload sceneStartPayload, ViewGroup viewGroup, SceneDialogViewModel3 sceneDialogViewModel3, SceneDialog sceneDialog) {
            super(0);
            this.f5375e = sceneStartPayload;
            this.f5376i = viewGroup;
            this.f5377j = sceneDialogViewModel3;
            this.f5378k = sceneDialog;
        }

        /* JADX INFO: renamed from: b */
        public static final void m6330b(Integer num, SceneDialogViewModel3 this$0, ViewGroup rootView, SceneDialog dialog) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(rootView, "$rootView");
            Intrinsics3.m34267g(dialog, "$dialog");
            if (num != null) {
                this$0.m6320A(rootView, dialog, num.intValue());
            } else {
                dialog.dismiss();
            }
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            final Integer numInvoke = this.f5375e.m2912a().invoke(this.f5376i);
            if (System.currentTimeMillis() - jCurrentTimeMillis < 450.0d) {
                this.f5377j.threader.mo39895b(450L);
            }
            final ViewGroup viewGroup = this.f5376i;
            final SceneDialogViewModel3 sceneDialogViewModel3 = this.f5377j;
            final SceneDialog sceneDialog = this.f5378k;
            viewGroup.post(new Runnable() { // from class: I4.l
                @Override // java.lang.Runnable
                public final void run() {
                    SceneDialogViewModel3.e.m6330b(numInvoke, sceneDialogViewModel3, viewGroup, sceneDialog);
                }
            });
        }
    }

    /* JADX INFO: renamed from: I4.k$f */
    /* JADX INFO: compiled from: SceneDialogViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Acts2 f5379e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SceneDialogViewModel3 f5380i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f5381j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ long f5382k;

        /* JADX INFO: renamed from: I4.k$f$a */
        /* JADX INFO: compiled from: SceneDialogViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LE4/j;", "payload", "Le7/E;", "a", "(LE4/j;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SceneStartPayload, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SceneDialogViewModel3 f5383e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SceneDialogViewModel3 sceneDialogViewModel3) {
                super(1);
                this.f5383e = sceneDialogViewModel3;
            }

            /* JADX INFO: renamed from: a */
            public final void m6331a(SceneStartPayload sceneStartPayload) {
                this.f5383e.startPayload = sceneStartPayload;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SceneStartPayload sceneStartPayload) {
                m6331a(sceneStartPayload);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: I4.k$f$b */
        /* JADX INFO: compiled from: SceneDialogViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ly4/n;", "policy", "Le7/E;", "a", "(Ly4/n;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<NavigationBackStack2, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SceneDialogViewModel3 f5384e;

            /* JADX INFO: renamed from: I4.k$f$b$a */
            /* JADX INFO: compiled from: SceneDialogViewModel.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SceneDialogViewModel3 f5385e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(SceneDialogViewModel3 sceneDialogViewModel3) {
                    super(0);
                    this.f5385e = sceneDialogViewModel3;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    InterfaceC10177a interfaceC10177a = this.f5385e.dismiss;
                    if (interfaceC10177a != null) {
                        interfaceC10177a.invoke();
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(SceneDialogViewModel3 sceneDialogViewModel3) {
                super(1);
                this.f5384e = sceneDialogViewModel3;
            }

            /* JADX INFO: renamed from: a */
            public final void m6332a(NavigationBackStack2 policy) {
                Intrinsics3.m34267g(policy, "policy");
                SceneDialogViewModel3 sceneDialogViewModel3 = this.f5384e;
                sceneDialogViewModel3.navigationBackStack = new NavigationBackStack(policy, new a(sceneDialogViewModel3));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NavigationBackStack2 navigationBackStack2) {
                m6332a(navigationBackStack2);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: I4.k$f$c */
        /* JADX INFO: compiled from: SceneDialogViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ly4/l;", "policy", "Le7/E;", "a", "(Ly4/l;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<NavigationBackPolicy, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SceneDialogViewModel3 f5386e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(SceneDialogViewModel3 sceneDialogViewModel3) {
                super(1);
                this.f5386e = sceneDialogViewModel3;
            }

            /* JADX INFO: renamed from: a */
            public final void m6333a(NavigationBackPolicy policy) {
                Intrinsics3.m34267g(policy, "policy");
                this.f5386e.navigationBackPolicy = policy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NavigationBackPolicy navigationBackPolicy) {
                m6333a(navigationBackPolicy);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Acts2 acts2, SceneDialogViewModel3 sceneDialogViewModel3, Context context, long j10) {
            super(0);
            this.f5379e = acts2;
            this.f5380i = sceneDialogViewModel3;
            this.f5381j = context;
            this.f5382k = j10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Acts2 acts2 = this.f5379e;
            SceneDialogViewModel3 sceneDialogViewModel3 = this.f5380i;
            Context context = this.f5381j;
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(acts2, 10));
            Iterator<ActMeta> it = acts2.iterator();
            while (it.hasNext()) {
                arrayList.add(sceneDialogViewModel3.m6326y(it.next(), context));
            }
            SceneDialogViewModel3 sceneDialogViewModel4 = this.f5380i;
            long j10 = this.f5382k;
            sceneDialogViewModel4.inflaters = arrayList;
            Bus bus = sceneDialogViewModel4.bus;
            List list = sceneDialogViewModel4.inflaters;
            if (list == null) {
                Intrinsics3.m34284x("inflaters");
                list = null;
            }
            bus.mo35001a(Reflection.m34216b(SceneDialogViewModel2.class), new SceneDialogViewModel2(j10, list, sceneDialogViewModel4.sceneInflater, new a(sceneDialogViewModel4), new b(sceneDialogViewModel4), new c(sceneDialogViewModel4)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SceneDialogViewModel3(Bus bus, Threader threader, WorkExecutor workExecutor, Function1<? super InterfaceC10177a<Unit>, Unit> function1) {
        this.bus = bus;
        this.threader = threader;
        this.setUpExecutor = workExecutor;
        this.runPayload = function1;
        this.sceneInflater = new SceneInflater();
    }

    /* JADX INFO: renamed from: B */
    public static final void m6307B(ViewGroup rootView, SceneDialogViewModel3 this$0, SceneDialog dialog, int i10) {
        Intrinsics3.m34267g(rootView, "$rootView");
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(dialog, "$dialog");
        Animator animatorM29575s = Animation.f32811a.m29575s(rootView, 200L);
        animatorM29575s.addListener(this$0.new d(animatorM29575s, rootView, dialog, i10));
        animatorM29575s.start();
    }

    /* JADX INFO: renamed from: A */
    public final void m6320A(final ViewGroup rootView, final SceneDialog dialog, final int id) {
        Intrinsics3.m34267g(rootView, "rootView");
        Intrinsics3.m34267g(dialog, "dialog");
        rootView.post(new Runnable() { // from class: I4.j
            @Override // java.lang.Runnable
            public final void run() {
                SceneDialogViewModel3.m6307B(rootView, this, dialog, id);
            }
        });
    }

    /* JADX INFO: renamed from: C */
    public final void m6321C(ViewGroup rootView, SceneDialog dialog, InterfaceC10177a<Unit> dismissImmediately) {
        Intrinsics3.m34267g(rootView, "rootView");
        Intrinsics3.m34267g(dialog, "dialog");
        Intrinsics3.m34267g(dismissImmediately, "dismissImmediately");
        this.sceneInflater.m130h(rootView, dismissImmediately);
        SceneStartPayload sceneStartPayload = this.startPayload;
        Object next = null;
        this.startPayload = null;
        if (sceneStartPayload != null) {
            View viewInflate = LayoutInflater.from(rootView.getContext()).inflate(C8500g.f33253G, rootView, false);
            if (!sceneStartPayload.getShowPreloader()) {
                viewInflate.findViewById(C8499f.f33204O).setVisibility(4);
            }
            rootView.addView(viewInflate);
            this.runPayload.invoke(new e(sceneStartPayload, rootView, this, dialog));
            return;
        }
        NavigationBackStack navigationBackStack = this.navigationBackStack;
        if (navigationBackStack == null) {
            Intrinsics3.m34284x("navigationBackStack");
            navigationBackStack = null;
        }
        navigationBackStack.m40419b();
        List<? extends ActInflater> list = this.inflaters;
        if (list == null) {
            Intrinsics3.m34284x("inflaters");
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
            m6322D(actInflater, rootView, dialog);
        } else {
            dialog.dismiss();
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m6322D(ActInflater inflater, ViewGroup rootView, SceneDialog dialog) {
        NavigationBackStack navigationBackStack = this.navigationBackStack;
        if (navigationBackStack == null) {
            Intrinsics3.m34284x("navigationBackStack");
            navigationBackStack = null;
        }
        navigationBackStack.m40420c(inflater.getId());
        inflater.mo710e(rootView, dialog, this.sceneInflater.m124b(rootView));
        this.sceneInflater.m134l(rootView);
    }

    /* JADX INFO: renamed from: E */
    public final void m6323E(long confirmationCode, Acts2 acts, Context context) {
        Intrinsics3.m34267g(acts, "acts");
        Intrinsics3.m34267g(context, "context");
        ChannelExtensions.m35018c(this.bus, 100L, new Object[]{Reflection.m34216b(SceneDialogViewModel.class)}, (SyslogConstants.LOG_ALERT & 8) != 0 ? null : "Start the '" + getDialogName() + "' scene dialog set up", (SyslogConstants.LOG_ALERT & 16) != 0 ? false : false, (SyslogConstants.LOG_ALERT & 32) != 0 ? false : false, (SyslogConstants.LOG_ALERT & 64) != 0 ? null : null, (SyslogConstants.LOG_ALERT & 128) != 0 ? null : new f(acts, this, context, confirmationCode), this.setUpExecutor);
    }

    /* JADX INFO: renamed from: F */
    public final void m6324F(InterfaceC10177a<Unit> dismiss) {
        Intrinsics3.m34267g(dismiss, "dismiss");
        this.dismiss = dismiss;
        this.sceneInflater.m133k(dismiss);
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: c */
    public boolean mo6276c() {
        return this.sceneInflater.getHideNotificationPanel();
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: d */
    public DialogInterface.a<SceneDialog> mo6277d() {
        return this.sceneInflater.m125c();
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: e */
    public DialogInterface.d<SceneDialog> mo6278e() {
        this.sceneInflater.m127e();
        return null;
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: f */
    public DialogInterface.e<SceneDialog> mo6279f() {
        return this.sceneInflater.m128f();
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: g */
    public DialogInterface.f<SceneDialog> mo6280g() {
        return this.sceneInflater.m129g();
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: h */
    public boolean mo6281h() {
        return this.sceneInflater.getIsConfigured();
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: i */
    public boolean mo6282i() {
        return (this.inflaters == null || this.navigationBackStack == null) ? false : true;
    }

    /* JADX INFO: renamed from: x */
    public final void m6325x(ViewGroup rootView, SceneDialog dialog) {
        Intrinsics3.m34267g(rootView, "rootView");
        Intrinsics3.m34267g(dialog, "dialog");
        NavigationBackPolicy navigationBackPolicy = this.navigationBackPolicy;
        NavigationBackStack navigationBackStack = null;
        if (navigationBackPolicy == null) {
            Intrinsics3.m34284x("navigationBackPolicy");
            navigationBackPolicy = null;
        }
        int i10 = b.f5367a[navigationBackPolicy.ordinal()];
        if (i10 == 2) {
            InterfaceC10177a<Unit> interfaceC10177a = this.dismiss;
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
                return;
            }
            return;
        }
        if (i10 != 3) {
            return;
        }
        NavigationBackStack navigationBackStack2 = this.navigationBackStack;
        if (navigationBackStack2 == null) {
            Intrinsics3.m34284x("navigationBackStack");
        } else {
            navigationBackStack = navigationBackStack2;
        }
        Integer numM40418a = navigationBackStack.m40418a();
        if (numM40418a != null) {
            m6320A(rootView, dialog, numM40418a.intValue());
        }
    }

    /* JADX INFO: renamed from: y */
    public final ActInflater m6326y(ActMeta meta, Context context) {
        int i10 = b.f5368b[meta.getType().ordinal()];
        if (i10 == 1) {
            return new DefaultActInflater(meta.getId(), context);
        }
        if (i10 == 2) {
            return new CustomActInflater(meta.getId());
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: z */
    public final DialogInterface.c<SceneDialog> m6327z() {
        return this.sceneInflater.m126d();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SceneDialogViewModel3(Bus bus, Threader threader, Threading threading) {
        this(bus, threader, threading.getBackground(), new Function0(threading));
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threader, "threader");
        Intrinsics3.m34267g(threading, "threading");
    }

    /* JADX INFO: renamed from: I4.k$d */
    /* JADX INFO: compiled from: Animator.kt */
    @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0006¨\u0006\u000b¸\u0006\n"}, m34209d2 = {"androidx/core/animation/AnimatorKt$addListener$listener$1", "Landroid/animation/Animator$AnimatorListener;", "Landroid/animation/Animator;", "animator", "Le7/E;", "onAnimationRepeat", "(Landroid/animation/Animator;)V", "onAnimationEnd", "onAnimationCancel", "onAnimationStart", "androidx/core/animation/AnimatorKt$doOnEnd$$inlined$addListener$default$1", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d implements Animator.AnimatorListener {

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Animator f5371b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ ViewGroup f5372c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ SceneDialog f5373d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f5374e;

        public d(Animator animator, ViewGroup viewGroup, SceneDialog sceneDialog, int i10) {
            this.f5371b = animator;
            this.f5372c = viewGroup;
            this.f5373d = sceneDialog;
            this.f5374e = i10;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            List list = SceneDialogViewModel3.this.inflaters;
            Object obj = null;
            if (list == null) {
                Intrinsics3.m34284x("inflaters");
                list = null;
            }
            for (Object obj2 : list) {
                if (((ActInflater) obj2).getId() == this.f5374e) {
                    obj = obj2;
                    break;
                }
            }
            ActInflater actInflater = (ActInflater) obj;
            if (actInflater == null) {
                InterfaceC10177a interfaceC10177a = SceneDialogViewModel3.this.dismiss;
                if (interfaceC10177a != null) {
                    interfaceC10177a.invoke();
                    return;
                }
                return;
            }
            Scene sceneForLayout = Scene.getSceneForLayout(this.f5372c, actInflater.getLayoutId(), this.f5372c.getContext());
            ResizeFadeInTranslation resizeFadeInTranslation = new ResizeFadeInTranslation(C8499f.f33190A, c.f5369e);
            resizeFadeInTranslation.m39308d(300L);
            TransitionManager.go(sceneForLayout, resizeFadeInTranslation);
            this.f5372c.removeAllViews();
            SceneDialogViewModel3.this.m6322D(actInflater, this.f5372c, this.f5373d);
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
