package p108M;

import android.net.Uri;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.File;
import p197V7.StringsJVM;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p496y6.Utils4;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M.d, reason: use source file name */
/* JADX INFO: compiled from: ImpExFileExtension.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m19802d2 = {"LM/d;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Json", "Zip", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public enum ImpExFileExtension {
    Json,
    Zip;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: M.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ImpExFileExtension.kt */
    @Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"LM/d$a;", "", "<init>", "()V", "", "mimeType", "LM/d;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)LM/d;", "displayName", "a", "Landroid/net/Uri;", "uri", "c", "(Landroid/net/Uri;)LM/d;", "Ljava/io/File;", Action.FILE_ATTRIBUTE, "b", "(Ljava/io/File;)LM/d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final ImpExFileExtension m3988a(String displayName) {
            if (displayName != null && StringsJVM.m7141w(displayName, ".zip", false, 2, null)) {
                return ImpExFileExtension.Zip;
            }
            if (displayName == null || !StringsJVM.m7141w(displayName, ".json", false, 2, null)) {
                return null;
            }
            return ImpExFileExtension.Json;
        }

        /* JADX INFO: renamed from: b */
        public final ImpExFileExtension m3989b(File file) {
            Intrinsics.m19859f(file, "file");
            if (Intrinsics.m19854a(Utils4.m26242m(file), "zip")) {
                return ImpExFileExtension.Zip;
            }
            if (Intrinsics.m19854a(Utils4.m26242m(file), "json")) {
                return ImpExFileExtension.Json;
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final ImpExFileExtension m3990c(Uri uri) {
            Intrinsics.m19859f(uri, "uri");
            try {
                return m3989b(androidx.core.net.Uri.toFile(uri));
            } catch (Throwable unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: d */
        public final ImpExFileExtension m3991d(String mimeType) {
            if (Intrinsics.m19854a(mimeType, "Application_Json")) {
                return ImpExFileExtension.Json;
            }
            if (Intrinsics.m19854a(mimeType, "Application_Zip")) {
                return ImpExFileExtension.Zip;
            }
            return null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static EnumEntries<ImpExFileExtension> getEntries() {
        return $ENTRIES;
    }
}
