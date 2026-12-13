package p005A4;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.IdRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p025C4.MessageViewPackager;
import p025C4.SettingsBundle2;
import p035D4.ViewConfiguration;
import p225W4.ApplyConfigExtensions;
import p323e7.Unit;
import p363i3.C8502i;
import p365i5.TextLambdaHolder;
import p488t7.InterfaceC10177a;
import p538y3.DimensionExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.DialogType;
import p539y4.DialogViewExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: A4.u, reason: use source file name */
/* JADX INFO: compiled from: DialogInflater.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000 N*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001'B\u0017\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ;\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH&¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00028\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00028\u0000H$¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u000fH$¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000fH$¢\u0006\u0004\b\u001a\u0010\u0019J'\u0010\u001e\u001a\u00020\u000f*\u0004\u0018\u00010\u001b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\u001d\u001a\u00020\u001cH\u0004¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010\"\u001a\u00020\u000f*\u00020 2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010!\u001a\u00020\u001cH\u0004¢\u0006\u0004\b\"\u0010#J-\u0010%\u001a\u00020\u000f*\u00020$2\u0006\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010!\u001a\u00020\u001c2\u0006\u0010\r\u001a\u00020\fH\u0004¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010+\u001a\u0004\b,\u0010-R\"\u00104\u001a\u00020.8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R*\u0010<\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u0001058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R*\u0010D\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010=8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR*\u0010K\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010E8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR*\u0010R\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010L8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR*\u0010Y\u001a\u0012\u0012\u0004\u0012\u00020T0Sj\b\u0012\u0004\u0012\u00020T`U8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bV\u0010W\u001a\u0004\b>\u0010XR$\u0010`\u001a\u0004\u0018\u00010 8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R$\u0010f\u001a\u0004\u0018\u00010$8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\ba\u0010b\u001a\u0004\ba\u0010c\"\u0004\bd\u0010eR\"\u0010i\u001a\u00020.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bG\u0010/\u001a\u0004\bg\u00101\"\u0004\bh\u00103R\"\u0010k\u001a\u00020.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b@\u0010/\u001a\u0004\b6\u00101\"\u0004\bj\u00103R$\u0010o\u001a\u00020.2\u0006\u0010l\u001a\u00020.8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bm\u0010/\u001a\u0004\bn\u00101R\u0014\u0010q\u001a\u00020\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010pR*\u0010s\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bs\u0010t\u001a\u0004\bm\u0010u\"\u0004\bv\u0010w¨\u0006x"}, m34209d2 = {"LA4/u;", "LC4/j;", "S", "", "Ly4/g;", "type", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(Ly4/g;Landroid/content/Context;)V", "Landroid/view/ViewGroup;", "rootView", "Ly4/b;", "dialogInterface", "Lkotlin/Function0;", "Le7/E;", "dismissWithAnimation", "dismissImmediately", "t", "(Landroid/view/ViewGroup;Ly4/b;Lt7/a;Lt7/a;)V", "settingsBundle", "w", "(LC4/j;)V", "v", "b", "()V", "c", "LA4/F;", "", "attrId", "x", "(LA4/F;Landroid/content/Context;I)V", "LA4/D;", "containerId", "s", "(LA4/D;Landroid/view/ViewGroup;I)V", "LA4/x;", "r", "(LA4/x;Landroid/view/ViewGroup;ILy4/b;)V", "a", "Ly4/g;", "getType", "()Ly4/g;", "Landroid/content/Context;", "f", "()Landroid/content/Context;", "", "Z", "g", "()Z", "setHideNotificationPanel", "(Z)V", "hideNotificationPanel", "Ly4/d$f;", DateTokenConverter.CONVERTER_KEY, "Ly4/d$f;", "o", "()Ly4/d$f;", "setOnShowListener", "(Ly4/d$f;)V", "onShowListener", "Ly4/d$c;", "e", "Ly4/d$c;", "l", "()Ly4/d$c;", "setOnDismissListener", "(Ly4/d$c;)V", "onDismissListener", "Ly4/d$a;", "Ly4/d$a;", "k", "()Ly4/d$a;", "setOnActivityResultListener", "(Ly4/d$a;)V", "onActivityResultListener", "Ly4/d$e;", "Ly4/d$e;", "n", "()Ly4/d$e;", "setOnPermissionRequestResultListener", "(Ly4/d$e;)V", "onPermissionRequestResultListener", "Ljava/util/ArrayList;", "LA4/E;", "Lkotlin/collections/ArrayList;", "h", "Ljava/util/ArrayList;", "()Ljava/util/ArrayList;", "containers", IntegerTokenConverter.CONVERTER_KEY, "LA4/D;", "q", "()LA4/D;", "setTitleInfo", "(LA4/D;)V", "titleInfo", "j", "LA4/x;", "()LA4/x;", "setMessageInfo", "(LA4/x;)V", "messageInfo", "p", "setRounded", "rounded", "setCancelableOnTouchOutside", "cancelableOnTouchOutside", "<set-?>", "m", "u", "isConfigured", "()I", "layoutId", "Ly4/d$d;", "onPauseListener", "Ly4/d$d;", "()Ly4/d$d;", "setOnPauseListener", "(Ly4/d$d;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class DialogInflater<S extends SettingsBundle2> {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: o */
    public static final AsyncLoggerDecorator f210o = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(DialogInflater.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DialogType type;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean hideNotificationPanel;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public DialogInterface.f<Dialog> onShowListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public DialogInterface.c<Dialog> onDismissListener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public DialogInterface.a<Dialog> onActivityResultListener;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public DialogInterface.e<Dialog> onPermissionRequestResultListener;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final ArrayList<ViewContainers2> containers;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public C0027D titleInfo;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public C0053x messageInfo;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public boolean rounded;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean cancelableOnTouchOutside;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public volatile boolean isConfigured;

    /* JADX INFO: renamed from: A4.u$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DialogInflater.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0005\u001a\u00020\u00048\u0004X\u0085\u0004¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m34209d2 = {"LA4/u$a;", "", "<init>", "()V", "LC3/a;", "LOG", "LC3/a;", "a", "()LC3/a;", "getLOG$annotations", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final AsyncLoggerDecorator m206a() {
            return DialogInflater.f210o;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public DialogInflater(DialogType type, Context context) {
        Intrinsics3.m34267g(type, "type");
        Intrinsics3.m34267g(context, "context");
        this.type = type;
        this.context = context;
        this.containers = new ArrayList<>();
    }

    /* JADX INFO: renamed from: h */
    public static final AsyncLoggerDecorator m188h() {
        return INSTANCE.m206a();
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo135b();

    /* JADX INFO: renamed from: c */
    public abstract void mo136c();

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getCancelableOnTouchOutside() {
        return this.cancelableOnTouchOutside;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList<ViewContainers2> m190e() {
        return this.containers;
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final Context getContext() {
        return this.context;
    }

    /* JADX INFO: renamed from: g, reason: from getter */
    public final boolean getHideNotificationPanel() {
        return this.hideNotificationPanel;
    }

    /* JADX INFO: renamed from: i */
    public abstract int mo137i();

    /* JADX INFO: renamed from: j, reason: from getter */
    public final C0053x getMessageInfo() {
        return this.messageInfo;
    }

    /* JADX INFO: renamed from: k */
    public final DialogInterface.a<Dialog> m194k() {
        return this.onActivityResultListener;
    }

    /* JADX INFO: renamed from: l */
    public final DialogInterface.c<Dialog> m195l() {
        return this.onDismissListener;
    }

    /* JADX INFO: renamed from: m */
    public final DialogInterface.d<Dialog> m196m() {
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final DialogInterface.e<Dialog> m197n() {
        return this.onPermissionRequestResultListener;
    }

    /* JADX INFO: renamed from: o */
    public final DialogInterface.f<Dialog> m198o() {
        return this.onShowListener;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getRounded() {
        return this.rounded;
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final C0027D getTitleInfo() {
        return this.titleInfo;
    }

    /* JADX INFO: renamed from: r */
    public final void m201r(C0053x c0053x, ViewGroup rootView, @IdRes int i10, Dialog dialogInterface) {
        Intrinsics3.m34267g(c0053x, "<this>");
        Intrinsics3.m34267g(rootView, "rootView");
        Intrinsics3.m34267g(dialogInterface, "dialogInterface");
        TextView textViewM40403d = DialogViewExtensions.m40403d(rootView, i10, c0053x.getStyleId(), c0053x.m209e().getText().m29807k(), c0053x.m209e().getEnableLinks());
        if (textViewM40403d != null) {
            ViewConfiguration<D> viewConfigurationM1307b = c0053x.m209e().m1307b();
            if (viewConfigurationM1307b != 0) {
                viewConfigurationM1307b.mo1778a(textViewM40403d, dialogInterface);
            }
            DialogViewExtensions.m40406g(textViewM40403d, c0053x.getTopMargin());
            ApplyConfigExtensions.m12974c(textViewM40403d, c0053x.getStyleId());
            textViewM40403d.setTextAlignment(c0053x.m209e().getAlign());
        }
    }

    /* JADX INFO: renamed from: s */
    public final void m202s(C0027D c0027d, ViewGroup rootView, @IdRes int i10) {
        Intrinsics3.m34267g(c0027d, "<this>");
        Intrinsics3.m34267g(rootView, "rootView");
        TextView textViewM40404e = DialogViewExtensions.m40404e(rootView, i10, c0027d.getStyleId(), c0027d.getTextLambda().m29807k(), false, 16, null);
        if (textViewM40404e != null) {
            DialogViewExtensions.m40406g(textViewM40404e, c0027d.getTopMargin());
            ApplyConfigExtensions.m12974c(textViewM40404e, c0027d.getStyleId());
        }
    }

    /* JADX INFO: renamed from: t */
    public abstract void mo138t(ViewGroup rootView, Dialog dialogInterface, InterfaceC10177a<Unit> dismissWithAnimation, InterfaceC10177a<Unit> dismissImmediately);

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsConfigured() {
        return this.isConfigured;
    }

    /* JADX INFO: renamed from: v */
    public abstract void mo139v(S settingsBundle);

    /* JADX INFO: renamed from: w */
    public final void m204w(S settingsBundle) {
        Intrinsics3.m34267g(settingsBundle, "settingsBundle");
        this.rounded = settingsBundle.getRounded();
        this.onShowListener = settingsBundle.m1353h();
        settingsBundle.m1351f();
        this.onDismissListener = settingsBundle.m1350e();
        this.onActivityResultListener = settingsBundle.m1349d();
        this.onPermissionRequestResultListener = settingsBundle.m1352g();
        this.hideNotificationPanel = settingsBundle.getHideNotificationPanel();
        this.cancelableOnTouchOutside = settingsBundle.getCancelableOnTouchOutside();
        TextLambdaHolder title = settingsBundle.getTitle();
        C0053x c0053x = null;
        if (!title.m1365c()) {
            title = null;
        }
        this.titleInfo = title != null ? new C0027D(title, C8502i.f33316j) : null;
        MessageViewPackager<Dialog> messageViewPackagerM1348c = settingsBundle.m1348c();
        if (messageViewPackagerM1348c != null) {
            c0053x = new C0053x(messageViewPackagerM1348c, messageViewPackagerM1348c.getWide() ? C8502i.f33315i : C8502i.f33314h);
        }
        this.messageInfo = c0053x;
        mo139v(settingsBundle);
        mo135b();
        mo136c();
        this.isConfigured = true;
    }

    /* JADX INFO: renamed from: x */
    public final void m205x(AbstractC0029F abstractC0029F, Context context, @AttrRes int i10) {
        Intrinsics3.m34267g(context, "context");
        if (abstractC0029F == null || abstractC0029F.getTopMargin() != 0) {
            return;
        }
        abstractC0029F.m152c(DimensionExtensions.m40375d(context, i10));
    }
}
