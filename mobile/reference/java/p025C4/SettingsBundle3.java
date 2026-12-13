package p025C4;

import p035D4.Recycler2;
import p365i5.TextLambdaHolder;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: C4.m, reason: use source file name */
/* JADX INFO: compiled from: SettingsBundle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0095\u0001\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\b\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\n\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u000e\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u00168\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m34209d2 = {"LC4/m;", "T", "LC4/j;", "Ly4/d$f;", "Ly4/b;", "onShowListener", "Ly4/d$d;", "onPauseListener", "Ly4/d$c;", "onDismissListener", "Ly4/d$a;", "onActivityResultListener", "Ly4/d$e;", "onPermissionRequestResult", "Li5/d;", "title", "LC4/e;", "message", "", "rounded", "hideNotificationPanel", "cancelableOnTouchOutside", "LD4/p;", "recyclerConfig", "<init>", "(Ly4/d$f;Ly4/d$d;Ly4/d$c;Ly4/d$a;Ly4/d$e;Li5/d;LC4/e;ZZZLD4/p;)V", "j", "LD4/p;", "k", "()LD4/p;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SettingsBundle3<T> extends SettingsBundle2 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Recycler2<T> recyclerConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SettingsBundle3(DialogInterface.f<Dialog> fVar, DialogInterface.d<Dialog> dVar, DialogInterface.c<Dialog> cVar, DialogInterface.a<Dialog> aVar, DialogInterface.e<Dialog> eVar, TextLambdaHolder title, MessageViewPackager<Dialog> messageViewPackager, boolean z9, boolean z10, boolean z11, Recycler2<T> recyclerConfig) {
        super(fVar, dVar, cVar, aVar, eVar, title, messageViewPackager, z9, z10, z11);
        Intrinsics3.m34267g(title, "title");
        Intrinsics3.m34267g(recyclerConfig, "recyclerConfig");
        this.recyclerConfig = recyclerConfig;
    }

    /* JADX INFO: renamed from: k */
    public final Recycler2<T> m1360k() {
        return this.recyclerConfig;
    }
}
