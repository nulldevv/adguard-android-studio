package p555I4;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p005A4.DefaultDialogInflater;
import p005A4.DialogInflater;
import p005A4.SingleChoiceDialogInflater;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Threading;
import p407m3.WorkExecutor;
import p488t7.InterfaceC10177a;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.DialogType;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: I4.g, reason: use source file name */
/* JADX INFO: compiled from: DialogViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bJ\u001b\u0010\u000f\u001a\u00020\r2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0013J%\u0010\u001b\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ7\u0010\u001e\u001a\u0012\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u001d2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R&\u0010+\u001a\u0006\u0012\u0002\b\u00030$8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0019\u00101\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010.8F¢\u0006\u0006\u001a\u0004\b/\u00100R\u001c\u00105\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00106\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0013R\u001c\u00109\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u0001078VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u00108R\u001c\u0010<\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010:8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b,\u0010;R\u001c\u0010?\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010>¨\u0006@"}, m34209d2 = {"LI4/g;", "LI4/a;", "Ly4/b;", "Lm3/e;", "bus", "Lm3/P;", "setUpExecutor", "<init>", "(Lm3/e;Lm3/P;)V", "Lm3/N;", "threading", "(Lm3/e;Lm3/N;)V", "Lkotlin/Function0;", "Le7/E;", "processDismiss", "r", "(Lt7/a;)V", "", IntegerTokenConverter.CONVERTER_KEY, "()Z", "h", "", "confirmationCode", "Ly4/g;", "dialogType", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "q", "(JLy4/g;Landroid/content/Context;)V", "LI4/f;", "m", "(JLy4/g;Landroid/content/Context;)LI4/f;", "c", "Lm3/e;", DateTokenConverter.CONVERTER_KEY, "Lm3/P;", "LA4/u;", "e", "LA4/u;", "n", "()LA4/u;", "p", "(LA4/u;)V", "inflater", "f", "Lt7/a;", "Ly4/d$c;", "o", "()Ly4/d$c;", "onDismissListener", "Ly4/d$f;", "g", "()Ly4/d$f;", "onShowListener", "hideNotificationPanel", "Ly4/d$a;", "()Ly4/d$a;", "onActivityResultListener", "Ly4/d$e;", "()Ly4/d$e;", "onPermissionRequestResultListener", "Ly4/d$d;", "()Ly4/d$d;", "onPauseListener", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DialogViewModel6 extends AbstractDialogViewModel<Dialog> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final WorkExecutor setUpExecutor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public DialogInflater<?> inflater;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> processDismiss;

    /* JADX INFO: renamed from: I4.g$a */
    /* JADX INFO: compiled from: DialogViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5340a;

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
            f5340a = iArr;
        }
    }

    /* JADX INFO: renamed from: I4.g$b */
    /* JADX INFO: compiled from: DialogViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DialogViewModel5<?, ?, ?, ?> f5342i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(DialogViewModel5<?, ?, ?, ?> dialogViewModel5) {
            super(0);
            this.f5342i = dialogViewModel5;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DialogViewModel6.this.bus.mo35001a(this.f5342i.m6292c(), this.f5342i.m6291b());
        }
    }

    public DialogViewModel6(Bus bus, WorkExecutor workExecutor) {
        this.bus = bus;
        this.setUpExecutor = workExecutor;
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: c */
    public boolean mo6276c() {
        return m6295n().getHideNotificationPanel();
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: d */
    public DialogInterface.a<Dialog> mo6277d() {
        return m6295n().m194k();
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: e */
    public DialogInterface.d<Dialog> mo6278e() {
        m6295n().m196m();
        return null;
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: f */
    public DialogInterface.e<Dialog> mo6279f() {
        return m6295n().m197n();
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: g */
    public DialogInterface.f<Dialog> mo6280g() {
        return m6295n().m198o();
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: h */
    public boolean mo6281h() {
        return this.inflater != null && m6295n().getIsConfigured();
    }

    @Override // p555I4.AbstractDialogViewModel
    /* JADX INFO: renamed from: i */
    public boolean mo6282i() {
        return this.inflater != null;
    }

    /* JADX INFO: renamed from: m */
    public final DialogViewModel5<?, ?, ?, ?> m6294m(long confirmationCode, DialogType dialogType, Context context) {
        int i10 = a.f5340a[dialogType.ordinal()];
        if (i10 == 1) {
            m6297p(new DefaultDialogInflater(context));
            KClass kClassM34216b = Reflection.m34216b(DialogViewModel.class);
            DialogInflater<?> dialogInflaterM6295n = m6295n();
            Intrinsics3.m34265e(dialogInflaterM6295n, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.dsl.dialog.inflater.DefaultDialogInflater");
            return new DialogViewModel5<>(kClassM34216b, new DialogViewModel2(confirmationCode, (DefaultDialogInflater) dialogInflaterM6295n, this.processDismiss), Reflection.m34216b(DialogViewModel2.class));
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        m6297p(new SingleChoiceDialogInflater(context));
        KClass kClassM34216b2 = Reflection.m34216b(DialogViewModel7.class);
        DialogInflater<?> dialogInflaterM6295n2 = m6295n();
        Intrinsics3.m34265e(dialogInflaterM6295n2, "null cannot be cast to non-null type com.adguard.mobile.multikit.common.ui.dsl.dialog.inflater.SingleChoiceDialogInflater");
        return new DialogViewModel5<>(kClassM34216b2, new DialogViewModel8(confirmationCode, (SingleChoiceDialogInflater) dialogInflaterM6295n2, this.processDismiss), Reflection.m34216b(DialogViewModel8.class));
    }

    /* JADX INFO: renamed from: n */
    public final DialogInflater<?> m6295n() {
        DialogInflater<?> dialogInflater = this.inflater;
        if (dialogInflater != null) {
            return dialogInflater;
        }
        Intrinsics3.m34284x("inflater");
        return null;
    }

    /* JADX INFO: renamed from: o */
    public final DialogInterface.c<Dialog> m6296o() {
        return m6295n().m195l();
    }

    /* JADX INFO: renamed from: p */
    public final void m6297p(DialogInflater<?> dialogInflater) {
        Intrinsics3.m34267g(dialogInflater, "<set-?>");
        this.inflater = dialogInflater;
    }

    /* JADX INFO: renamed from: q */
    public final void m6298q(long confirmationCode, DialogType dialogType, Context context) {
        Intrinsics3.m34267g(dialogType, "dialogType");
        Intrinsics3.m34267g(context, "context");
        DialogViewModel5<?, ?, ?, ?> dialogViewModel5M6294m = m6294m(confirmationCode, dialogType, context);
        ChannelExtensions.m35018c(this.bus, 100L, new Object[]{dialogViewModel5M6294m.m6290a()}, (SyslogConstants.LOG_ALERT & 8) != 0 ? null : "Start the '" + getDialogName() + "' dialog set up", (SyslogConstants.LOG_ALERT & 16) != 0 ? false : false, (SyslogConstants.LOG_ALERT & 32) != 0 ? false : false, (SyslogConstants.LOG_ALERT & 64) != 0 ? null : null, (SyslogConstants.LOG_ALERT & 128) != 0 ? null : new b(dialogViewModel5M6294m), this.setUpExecutor);
    }

    /* JADX INFO: renamed from: r */
    public final void m6299r(InterfaceC10177a<Unit> processDismiss) {
        Intrinsics3.m34267g(processDismiss, "processDismiss");
        this.processDismiss = processDismiss;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DialogViewModel6(Bus bus, Threading threading) {
        this(bus, threading.getBackground());
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
    }
}
