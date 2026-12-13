package p510I3;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p013B3.DefaultDialogInflater;
import p013B3.DialogInflater;
import p013B3.SingleChoiceDialogInflater;
import p016B6.InterfaceC0107a;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.ChannelExtensions;
import p402p2.Threading;
import p402p2.WorkExecutor;
import p503z3.Dialog;
import p503z3.DialogInterface;
import p503z3.DialogType;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: I3.g, reason: use source file name */
/* JADX INFO: compiled from: DialogViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J%\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010\u001e\u001a\u0012\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001d2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010+\u001a\u0006\u0012\u0002\b\u00030$8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0019\u00101\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u001c\u00105\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00106\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0013R\u001c\u00109\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u00108R\u001c\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010;R\u001c\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010>¨\u0006@"}, m19802d2 = {"LI3/g;", "LI3/a;", "Lz3/b;", "Lp2/e;", "bus", "Lp2/O;", "setUpExecutor", "<init>", "(Lp2/e;Lp2/O;)V", "Lp2/M;", "threading", "(Lp2/e;Lp2/M;)V", "Lkotlin/Function0;", "Lm6/E;", "processDismiss", "r", "(LB6/a;)V", "", IntegerTokenConverter.CONVERTER_KEY, "()Z", "h", "", "confirmationCode", "Lz3/e;", "dialogType", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "q", "(JLz3/e;Landroid/content/Context;)V", "LI3/f;", "m", "(JLz3/e;Landroid/content/Context;)LI3/f;", "c", "Lp2/e;", DateTokenConverter.CONVERTER_KEY, "Lp2/O;", "LB3/n;", "e", "LB3/n;", "n", "()LB3/n;", "p", "(LB3/n;)V", "inflater", "f", "LB6/a;", "Lz3/c$b;", "o", "()Lz3/c$b;", "onDismissListener", "Lz3/c$e;", "g", "()Lz3/c$e;", "onShowListener", "hideNotificationPanel", "Lz3/c$a;", "()Lz3/c$a;", "onActivityResultListener", "Lz3/c$d;", "()Lz3/c$d;", "onPermissionRequestResultListener", "Lz3/c$c;", "()Lz3/c$c;", "onPauseListener", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DialogViewModel6 extends AbstractDialogViewModel<Dialog> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final WorkExecutor setUpExecutor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public DialogInflater<?> inflater;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public InterfaceC0107a<Unit> processDismiss;

    /* JADX INFO: renamed from: I3.g$a */
    /* JADX INFO: compiled from: DialogViewModel.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2063a;

        static {
            int[] iArr = new int[DialogType.values().length];
            try {
                iArr[DialogType.Default.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DialogType.SingleChoice.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f2063a = iArr;
        }
    }

    /* JADX INFO: renamed from: I3.g$b */
    /* JADX INFO: compiled from: DialogViewModel.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DialogViewModel5<?, ?, ?, ?> f2065i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DialogViewModel5<?, ?, ?, ?> dialogViewModel5) {
            super(0);
            this.f2065i = dialogViewModel5;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DialogViewModel6.this.bus.mo23020b(this.f2065i.m2418c(), this.f2065i.m2417b());
        }
    }

    public DialogViewModel6(Bus bus, WorkExecutor workExecutor) {
        this.bus = bus;
        this.setUpExecutor = workExecutor;
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: c */
    public boolean mo2407c() {
        return m2421n().getHideNotificationPanel();
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: d */
    public DialogInterface.a<Dialog> mo2408d() {
        m2421n().m325g();
        return null;
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: e */
    public DialogInterface.c<Dialog> mo2409e() {
        m2421n().m327i();
        return null;
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: f */
    public DialogInterface.d<Dialog> mo2410f() {
        m2421n().m328j();
        return null;
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: g */
    public DialogInterface.e<Dialog> mo2411g() {
        m2421n().m329k();
        return null;
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: h */
    public boolean mo2412h() {
        return this.inflater != null && m2421n().getIsConfigured();
    }

    @Override // p510I3.AbstractDialogViewModel
    /* JADX INFO: renamed from: i */
    public boolean mo2413i() {
        return this.inflater != null;
    }

    /* JADX INFO: renamed from: m */
    public final DialogViewModel5<?, ?, ?, ?> m2420m(long confirmationCode, DialogType dialogType, Context context) {
        int i9 = a.f2063a[dialogType.ordinal()];
        if (i9 == 1) {
            m2423p(new DefaultDialogInflater(context));
            KClass kClassM19809b = Reflection.m19809b(DialogViewModel.class);
            DialogInflater<?> dialogInflaterM2421n = m2421n();
            Intrinsics.m19857d(dialogInflaterM2421n, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.dsl.dialog.inflater.DefaultDialogInflater");
            return new DialogViewModel5<>(kClassM19809b, new DialogViewModel2(confirmationCode, (DefaultDialogInflater) dialogInflaterM2421n, this.processDismiss), Reflection.m19809b(DialogViewModel2.class));
        }
        if (i9 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        m2423p(new SingleChoiceDialogInflater(context));
        KClass kClassM19809b2 = Reflection.m19809b(DialogViewModel7.class);
        DialogInflater<?> dialogInflaterM2421n2 = m2421n();
        Intrinsics.m19857d(dialogInflaterM2421n2, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.dsl.dialog.inflater.SingleChoiceDialogInflater");
        return new DialogViewModel5<>(kClassM19809b2, new DialogViewModel8(confirmationCode, (SingleChoiceDialogInflater) dialogInflaterM2421n2, this.processDismiss), Reflection.m19809b(DialogViewModel8.class));
    }

    /* JADX INFO: renamed from: n */
    public final DialogInflater<?> m2421n() {
        DialogInflater<?> dialogInflater = this.inflater;
        if (dialogInflater != null) {
            return dialogInflater;
        }
        Intrinsics.m19876w("inflater");
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final DialogInterface.b<Dialog> m2422o() {
        m2421n().m326h();
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final void m2423p(DialogInflater<?> dialogInflater) {
        Intrinsics.m19859f(dialogInflater, "<set-?>");
        this.inflater = dialogInflater;
    }

    /* JADX INFO: renamed from: q */
    public final void m2424q(long confirmationCode, DialogType dialogType, Context context) {
        Intrinsics.m19859f(dialogType, "dialogType");
        Intrinsics.m19859f(context, "context");
        DialogViewModel5<?, ?, ?, ?> dialogViewModel5M2420m = m2420m(confirmationCode, dialogType, context);
        ChannelExtensions.m23035c(this.bus, 100L, new Object[]{dialogViewModel5M2420m.m2416a()}, (SyslogConstants.LOG_ALERT & 8) != 0 ? null : "Start the '" + getDialogName() + "' dialog set up", (SyslogConstants.LOG_ALERT & 16) != 0 ? false : false, (SyslogConstants.LOG_ALERT & 32) != 0 ? false : false, (SyslogConstants.LOG_ALERT & 64) != 0 ? null : null, (SyslogConstants.LOG_ALERT & 128) != 0 ? null : new b(dialogViewModel5M2420m), this.setUpExecutor);
    }

    /* JADX INFO: renamed from: r */
    public final void m2425r(InterfaceC0107a<Unit> processDismiss) {
        Intrinsics.m19859f(processDismiss, "processDismiss");
        this.processDismiss = processDismiss;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DialogViewModel6(Bus bus, Threading threading) {
        this(bus, threading.getBackground());
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
    }
}
