package p555I4;

import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p539y4.DialogInterface;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: I4.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractDialogViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u0000*\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\bR\"\u0010\u000f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\u000eR$\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0011\u001a\u0004\b\n\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\bR\u001c\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00188&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001c8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u001c\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001c\u0010'\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010$8&X¦\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m34209d2 = {"LI4/a;", "Ly4/d;", "T", "Landroidx/lifecycle/ViewModel;", "<init>", "()V", "", IntegerTokenConverter.CONVERTER_KEY, "()Z", "h", "a", "Z", "b", "k", "(Z)V", "dismissStarted", "", "Ljava/lang/String;", "()Ljava/lang/String;", "j", "(Ljava/lang/String;)V", "dialogName", "c", "hideNotificationPanel", "Ly4/d$a;", DateTokenConverter.CONVERTER_KEY, "()Ly4/d$a;", "onActivityResultListener", "Ly4/d$f;", "g", "()Ly4/d$f;", "onShowListener", "Ly4/d$e;", "f", "()Ly4/d$e;", "onPermissionRequestResultListener", "Ly4/d$d;", "e", "()Ly4/d$d;", "onPauseListener", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractDialogViewModel<T extends DialogInterface<T>> extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean dismissStarted;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public String dialogName;

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getDialogName() {
        return this.dialogName;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getDismissStarted() {
        return this.dismissStarted;
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo6276c();

    /* JADX INFO: renamed from: d */
    public abstract DialogInterface.a<T> mo6277d();

    /* JADX INFO: renamed from: e */
    public abstract DialogInterface.d<T> mo6278e();

    /* JADX INFO: renamed from: f */
    public abstract DialogInterface.e<T> mo6279f();

    /* JADX INFO: renamed from: g */
    public abstract DialogInterface.f<T> mo6280g();

    /* JADX INFO: renamed from: h */
    public abstract boolean mo6281h();

    /* JADX INFO: renamed from: i */
    public abstract boolean mo6282i();

    /* JADX INFO: renamed from: j */
    public final void m6283j(String str) {
        this.dialogName = str;
    }

    /* JADX INFO: renamed from: k */
    public final void m6284k(boolean z9) {
        this.dismissStarted = z9;
    }
}
