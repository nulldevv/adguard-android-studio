package p215V4;

import android.content.ActivityNotFoundException;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: V4.a, reason: use source file name */
/* JADX INFO: compiled from: VpnNotPreparedException.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0001\fB\u0017\u0012\u000e\u0010\u0003\u001a\n\u0018\u00010\u0001j\u0004\u0018\u0001`\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m34209d2 = {"LV4/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "<init>", "(Ljava/lang/Exception;)V", "", "toString", "()Ljava/lang/String;", "LV4/a$a;", "e", "LV4/a$a;", "a", "()LV4/a$a;", "errorType", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class VpnNotPreparedException extends Exception {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final a errorType;

    /* JADX INFO: renamed from: V4.a$a */
    /* JADX INFO: compiled from: VpnNotPreparedException.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m34209d2 = {"LV4/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "Canceled", "NoFirmwareSupport", "SystemDialogDoesNotSupport", "NotReady", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        Canceled,
        NoFirmwareSupport,
        SystemDialogDoesNotSupport,
        NotReady;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    public VpnNotPreparedException(Exception exc) {
        super("VPN cannot be prepared", exc);
        this.errorType = exc == null ? a.Canceled : exc instanceof NullPointerException ? a.NotReady : exc instanceof ActivityNotFoundException ? a.SystemDialogDoesNotSupport : a.NoFirmwareSupport;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getErrorType() {
        return this.errorType;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return this.errorType + ": " + super.toString();
    }
}
