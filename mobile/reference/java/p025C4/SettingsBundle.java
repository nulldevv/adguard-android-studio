package p025C4;

import p035D4.Buttons3;
import p035D4.ViewConfiguration2;
import p365i5.TextLambdaHolder;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C4.d, reason: use source file name */
/* JADX INFO: compiled from: SettingsBundle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B¯\u0001\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0013\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0011\u0012\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015\u0012\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0015\u0012\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bR\u001f\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001f\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b \u0010\u001d\u001a\u0004\b!\u0010\u001fR\u0017\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b \u0010#¨\u0006$"}, m34209d2 = {"LC4/d;", "LC4/j;", "Ly4/d$f;", "Ly4/b;", "onShowListener", "Ly4/d$d;", "onPauseListener", "Ly4/d$c;", "onDismissListener", "Ly4/d$a;", "onActivityResultListener", "Ly4/d$e;", "onPermissionRequestResult", "Li5/d;", "title", "LC4/e;", "message", "", "rounded", "hideNotificationPanel", "cancelableOnTouchOutside", "LD4/r;", "preview", "customView", "LD4/g;", "buttons", "<init>", "(Ly4/d$f;Ly4/d$d;Ly4/d$c;Ly4/d$a;Ly4/d$e;Li5/d;LC4/e;ZZZLD4/r;LD4/r;LD4/g;)V", "j", "LD4/r;", "m", "()LD4/r;", "k", "l", "LD4/g;", "()LD4/g;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SettingsBundle extends SettingsBundle2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ViewConfiguration2<Dialog> preview;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final ViewConfiguration2<Dialog> customView;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Buttons3 buttons;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsBundle(DialogInterface.f<Dialog> fVar, DialogInterface.d<Dialog> dVar, DialogInterface.c<Dialog> cVar, DialogInterface.a<Dialog> aVar, DialogInterface.e<Dialog> eVar, TextLambdaHolder title, MessageViewPackager<Dialog> messageViewPackager, boolean z9, boolean z10, boolean z11, ViewConfiguration2<Dialog> viewConfiguration2, ViewConfiguration2<Dialog> viewConfiguration3, Buttons3 buttons) {
        super(fVar, dVar, cVar, aVar, eVar, title, messageViewPackager, z9, z10, z11);
        Intrinsics3.m34267g(title, "title");
        Intrinsics3.m34267g(buttons, "buttons");
        this.preview = viewConfiguration2;
        this.customView = viewConfiguration3;
        this.buttons = buttons;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final Buttons3 getButtons() {
        return this.buttons;
    }

    /* JADX INFO: renamed from: l */
    public final ViewConfiguration2<Dialog> m1304l() {
        return this.customView;
    }

    /* JADX INFO: renamed from: m */
    public final ViewConfiguration2<Dialog> m1305m() {
        return this.preview;
    }
}
