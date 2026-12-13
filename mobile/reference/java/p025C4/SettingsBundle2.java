package p025C4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p365i5.TextLambdaHolder;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C4.j, reason: use source file name */
/* JADX INFO: compiled from: SettingsBundle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b \b&\u0018\u00002\u00020\u0001B\u0087\u0001\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001d\u0010&\u001a\u0004\b'\u0010(R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001f\u0010+R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b$\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0013\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0019\u0010,\u001a\u0004\b\u001b\u0010.R\u0017\u0010\u0014\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b-\u0010,\u001a\u0004\b\u0017\u0010.R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010/\u001a\u0004\b)\u00100¨\u00061"}, m34209d2 = {"LC4/j;", "", "Ly4/d$f;", "Ly4/b;", "onShowListener", "Ly4/d$d;", "onPauseListener", "Ly4/d$c;", "onDismissListener", "Ly4/d$a;", "onActivityResultListener", "Ly4/d$e;", "onPermissionRequestResult", "Li5/d;", "title", "LC4/e;", "message", "", "rounded", "hideNotificationPanel", "cancelableOnTouchOutside", "<init>", "(Ly4/d$f;Ly4/d$d;Ly4/d$c;Ly4/d$a;Ly4/d$e;Li5/d;LC4/e;ZZZ)V", "a", "Ly4/d$f;", "h", "()Ly4/d$f;", "b", "Ly4/d$c;", "e", "()Ly4/d$c;", "c", "Ly4/d$a;", DateTokenConverter.CONVERTER_KEY, "()Ly4/d$a;", "Ly4/d$e;", "g", "()Ly4/d$e;", "Li5/d;", "j", "()Li5/d;", "f", "LC4/e;", "()LC4/e;", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "Ly4/d$d;", "()Ly4/d$d;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class SettingsBundle2 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final DialogInterface.f<Dialog> onShowListener;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final DialogInterface.c<Dialog> onDismissListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final DialogInterface.a<Dialog> onActivityResultListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final DialogInterface.e<Dialog> onPermissionRequestResult;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final TextLambdaHolder title;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final MessageViewPackager<Dialog> message;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean rounded;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final boolean hideNotificationPanel;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final boolean cancelableOnTouchOutside;

    public SettingsBundle2(DialogInterface.f<Dialog> fVar, DialogInterface.d<Dialog> dVar, DialogInterface.c<Dialog> cVar, DialogInterface.a<Dialog> aVar, DialogInterface.e<Dialog> eVar, TextLambdaHolder title, MessageViewPackager<Dialog> messageViewPackager, boolean z9, boolean z10, boolean z11) {
        Intrinsics3.m34267g(title, "title");
        this.onShowListener = fVar;
        this.onDismissListener = cVar;
        this.onActivityResultListener = aVar;
        this.onPermissionRequestResult = eVar;
        this.title = title;
        this.message = messageViewPackager;
        this.rounded = z9;
        this.hideNotificationPanel = z10;
        this.cancelableOnTouchOutside = z11;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getCancelableOnTouchOutside() {
        return this.cancelableOnTouchOutside;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getHideNotificationPanel() {
        return this.hideNotificationPanel;
    }

    /* JADX INFO: renamed from: c */
    public final MessageViewPackager<Dialog> m1348c() {
        return this.message;
    }

    /* JADX INFO: renamed from: d */
    public final DialogInterface.a<Dialog> m1349d() {
        return this.onActivityResultListener;
    }

    /* JADX INFO: renamed from: e */
    public final DialogInterface.c<Dialog> m1350e() {
        return this.onDismissListener;
    }

    /* JADX INFO: renamed from: f */
    public final DialogInterface.d<Dialog> m1351f() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final DialogInterface.e<Dialog> m1352g() {
        return this.onPermissionRequestResult;
    }

    /* JADX INFO: renamed from: h */
    public final DialogInterface.f<Dialog> m1353h() {
        return this.onShowListener;
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final boolean getRounded() {
        return this.rounded;
    }

    /* JADX INFO: renamed from: j, reason: from getter */
    public final TextLambdaHolder getTitle() {
        return this.title;
    }
}
