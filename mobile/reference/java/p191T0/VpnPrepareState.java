package p191T0;

import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder;
import p215V4.VpnNotPreparedException;
import p323e7.NoWhenBranchMatchedException;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: T0.j, reason: use source file name */
/* JADX INFO: compiled from: VpnPrepareState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0081\u0002\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, m34209d2 = {"LT0/j;", "", "<init>", "(Ljava/lang/String;I)V", "LV4/a$a;", "errorType", JsonPOJOBuilder.DEFAULT_WITH_PREFIX, "(LV4/a$a;)LT0/j;", "", "toString", "()Ljava/lang/String;", "LV4/a$a;", "getErrorType", "()LV4/a$a;", "setErrorType", "(LV4/a$a;)V", "Companion", "a", "Success", "Canceled", "NoFirmwareSupport", "SystemDialogDoesNotSupport", "NotReady", "Fail", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum VpnPrepareState {
    Success,
    Canceled,
    NoFirmwareSupport,
    SystemDialogDoesNotSupport,
    NotReady,
    Fail;

    private VpnNotPreparedException.a errorType;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: T0.j$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VpnPrepareState.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LT0/j$a;", "", "<init>", "()V", "LV4/a$a;", "errorType", "LT0/j;", "a", "(LV4/a$a;)LT0/j;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: T0.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: VpnPrepareState.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C10982a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9924a;

            static {
                int[] iArr = new int[VpnNotPreparedException.a.values().length];
                try {
                    iArr[VpnNotPreparedException.a.Canceled.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VpnNotPreparedException.a.NoFirmwareSupport.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[VpnNotPreparedException.a.SystemDialogDoesNotSupport.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[VpnNotPreparedException.a.NotReady.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f9924a = iArr;
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final VpnPrepareState m11410a(VpnNotPreparedException.a errorType) {
            Intrinsics3.m34267g(errorType, "errorType");
            int i10 = C10982a.f9924a[errorType.ordinal()];
            if (i10 == 1) {
                return VpnPrepareState.Canceled;
            }
            if (i10 == 2) {
                return VpnPrepareState.NoFirmwareSupport;
            }
            if (i10 == 3) {
                return VpnPrepareState.SystemDialogDoesNotSupport;
            }
            if (i10 == 4) {
                return VpnPrepareState.NotReady;
            }
            throw new NoWhenBranchMatchedException();
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static EnumEntries<VpnPrepareState> getEntries() {
        return $ENTRIES;
    }

    public final VpnNotPreparedException.a getErrorType() {
        return this.errorType;
    }

    public final void setErrorType(VpnNotPreparedException.a aVar) {
        this.errorType = aVar;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "[state=" + name() + " errorType=" + this.errorType + "]";
    }

    public final VpnPrepareState with(VpnNotPreparedException.a errorType) {
        Intrinsics3.m34267g(errorType, "errorType");
        this.errorType = errorType;
        return this;
    }
}
