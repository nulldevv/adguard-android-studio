package p013B3;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.IdRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import p016B6.InterfaceC0107a;
import p175T3.ApplyConfigExtensions;
import p376m6.Unit;
import p503z3.Dialog;
import p503z3.DialogInterface;
import p503z3.DialogType;
import p503z3.DialogViewExtensions;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: B3.n, reason: use source file name */
/* JADX INFO: compiled from: DialogInflater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000 O*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001:\u0001\u001bB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ;\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH&¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0016\u001a\u00020\u000e*\u00020\u00132\u0006\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0015\u001a\u00020\u0014H\u0004¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u0019\u001a\u00020\u000e*\u00020\u00182\u0006\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u0015\u001a\u00020\u00142\u0006\u0010\f\u001a\u00020\u000bH\u0004¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R*\u00100\u001a\u0012\u0012\u0004\u0012\u00020,0+j\b\u0012\u0004\u0012\u00020,`-8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b&\u0010.\u001a\u0004\b$\u0010/R\"\u00104\u001a\u00020#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b1\u0010%\u001a\u0004\b2\u0010'\"\u0004\b3\u0010)R\"\u00107\u001a\u00020#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b5\u0010%\u001a\u0004\b\u001f\u0010'\"\u0004\b6\u0010)R$\u0010;\u001a\u00020#2\u0006\u00108\u001a\u00020#8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b9\u0010%\u001a\u0004\b:\u0010'R\u0014\u0010=\u001a\u00020\u00148&X¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010<R*\u0010?\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR*\u0010F\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR*\u0010M\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR*\u0010T\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010S8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\b9\u0010V\"\u0004\bW\u0010XR*\u0010Z\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010Y8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_¨\u0006`"}, m19802d2 = {"LB3/n;", "", "S", "Lz3/e;", "type", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Lz3/e;Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "rootView", "Lz3/b;", "dialogInterface", "Lkotlin/Function0;", "Lm6/E;", "dismissWithAnimation", "dismissImmediately", "o", "(Landroid/view/ViewGroup;Lz3/b;LB6/a;LB6/a;)V", "LB3/v;", "", "containerId", "n", "(LB3/v;Landroid/view/ViewGroup;I)V", "LB3/q;", "m", "(LB3/q;Landroid/view/ViewGroup;ILz3/b;)V", "a", "Lz3/e;", "getType", "()Lz3/e;", "b", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "", "c", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "setHideNotificationPanel", "(Z)V", "hideNotificationPanel", "Ljava/util/ArrayList;", "LB3/w;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "containers", "e", "l", "setRounded", "rounded", "f", "setCancelableOnTouchOutside", "cancelableOnTouchOutside", "<set-?>", "g", "p", "isConfigured", "()I", "layoutId", "Lz3/c$e;", "onShowListener", "Lz3/c$e;", "k", "()Lz3/c$e;", "setOnShowListener", "(Lz3/c$e;)V", "Lz3/c$c;", "onPauseListener", "Lz3/c$c;", IntegerTokenConverter.CONVERTER_KEY, "()Lz3/c$c;", "setOnPauseListener", "(Lz3/c$c;)V", "Lz3/c$b;", "onDismissListener", "Lz3/c$b;", "h", "()Lz3/c$b;", "setOnDismissListener", "(Lz3/c$b;)V", "Lz3/c$a;", "onActivityResultListener", "Lz3/c$a;", "()Lz3/c$a;", "setOnActivityResultListener", "(Lz3/c$a;)V", "Lz3/c$d;", "onPermissionRequestResultListener", "Lz3/c$d;", "j", "()Lz3/c$d;", "setOnPermissionRequestResultListener", "(Lz3/c$d;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class DialogInflater<S> {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i */
    public static final AsyncLoggerDecorator f245i = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(DialogInflater.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DialogType type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean hideNotificationPanel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ArrayList<ViewContainers2> containers;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public boolean rounded;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public boolean cancelableOnTouchOutside;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public volatile boolean isConfigured;

    /* JADX INFO: renamed from: B3.n$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DialogInflater.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0004X\u0085\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m19802d2 = {"LB3/n$a;", "", "<init>", "()V", "LF2/a;", "LOG", "LF2/a;", "a", "()LF2/a;", "getLOG$annotations", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final AsyncLoggerDecorator m334a() {
            return DialogInflater.f245i;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DialogInflater(DialogType type, Context context) {
        Intrinsics.m19859f(type, "type");
        Intrinsics.m19859f(context, "context");
        this.type = type;
        this.context = context;
        this.containers = new ArrayList<>();
    }

    /* JADX INFO: renamed from: e */
    public static final AsyncLoggerDecorator m321e() {
        return INSTANCE.m334a();
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getCancelableOnTouchOutside() {
        return this.cancelableOnTouchOutside;
    }

    /* JADX INFO: renamed from: c */
    public final ArrayList<ViewContainers2> m323c() {
        return this.containers;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getHideNotificationPanel() {
        return this.hideNotificationPanel;
    }

    /* JADX INFO: renamed from: f */
    public abstract int mo308f();

    /* JADX INFO: renamed from: g */
    public final DialogInterface.a<Dialog> m325g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    public final DialogInterface.b<Dialog> m326h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final DialogInterface.c<Dialog> m327i() {
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final DialogInterface.d<Dialog> m328j() {
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final DialogInterface.e<Dialog> m329k() {
        return null;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final boolean getRounded() {
        return this.rounded;
    }

    /* JADX INFO: renamed from: m */
    public final void m331m(C0089q c0089q, ViewGroup rootView, @IdRes int i9, Dialog dialogInterface) {
        Intrinsics.m19859f(c0089q, "<this>");
        Intrinsics.m19859f(rootView, "rootView");
        Intrinsics.m19859f(dialogInterface, "dialogInterface");
        c0089q.getStyleId();
        c0089q.m337d();
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public final void m332n(C0094v c0094v, ViewGroup rootView, @IdRes int i9) {
        Intrinsics.m19859f(c0094v, "<this>");
        Intrinsics.m19859f(rootView, "rootView");
        TextView textViewM26350e = DialogViewExtensions.m26350e(rootView, i9, c0094v.getStyleId(), c0094v.getTextLambda().m14503f(), false, 16, null);
        if (textViewM26350e != null) {
            DialogViewExtensions.m26352g(textViewM26350e, c0094v.getTopMargin());
            ApplyConfigExtensions.m6291c(textViewM26350e, c0094v.getStyleId());
        }
    }

    /* JADX INFO: renamed from: o */
    public abstract void mo309o(ViewGroup rootView, Dialog dialogInterface, InterfaceC0107a<Unit> dismissWithAnimation, InterfaceC0107a<Unit> dismissImmediately);

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getIsConfigured() {
        return this.isConfigured;
    }
}
