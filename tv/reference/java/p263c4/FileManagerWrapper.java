package p263c4;

import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: c4.b, reason: use source file name */
/* JADX INFO: compiled from: FileManagerWrapper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0081\u0002\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\rj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m19802d2 = {"Lc4/b;", "", "", "requestCode", "", "manifestValue", "<init>", "(Ljava/lang/String;IILjava/lang/String;)V", "I", "getRequestCode$common_release", "()I", "Ljava/lang/String;", "getManifestValue$common_release", "()Ljava/lang/String;", "Companion", "a", "READ", "WRITE", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum FileManagerWrapper {
    READ(2, "android.permission.READ_EXTERNAL_STORAGE"),
    WRITE(1, "android.permission.WRITE_EXTERNAL_STORAGE");

    private final String manifestValue;
    private final int requestCode;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c4.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FileManagerWrapper.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lc4/b$a;", "", "<init>", "()V", "", "requestCode", "Lc4/b;", "a", "(I)Lc4/b;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final FileManagerWrapper m10252a(int requestCode) {
            for (FileManagerWrapper fileManagerWrapper : FileManagerWrapper.values()) {
                if (fileManagerWrapper.getRequestCode() == requestCode) {
                    return fileManagerWrapper;
                }
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    FileManagerWrapper(int i9, String str) {
        this.requestCode = i9;
        this.manifestValue = str;
    }

    public static EnumEntries<FileManagerWrapper> getEntries() {
        return $ENTRIES;
    }

    /* JADX INFO: renamed from: getManifestValue$common_release, reason: from getter */
    public final String getManifestValue() {
        return this.manifestValue;
    }

    /* JADX INFO: renamed from: getRequestCode$common_release, reason: from getter */
    public final int getRequestCode() {
        return this.requestCode;
    }
}
