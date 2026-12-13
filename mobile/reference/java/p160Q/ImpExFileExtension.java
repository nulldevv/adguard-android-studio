package p160Q;

import android.net.Uri;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.File;
import p139N8.StringsJVM;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p455q7.Utils4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q.d, reason: use source file name */
/* JADX INFO: compiled from: ImpExFileExtension.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m34209d2 = {"LQ/d;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "Json", "Zip", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum ImpExFileExtension {
    Json,
    Zip;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: Q.d$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ImpExFileExtension.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\n\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LQ/d$a;", "", "<init>", "()V", "", "mimeType", "LQ/d;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)LQ/d;", "displayName", "a", "Landroid/net/Uri;", "uri", "c", "(Landroid/net/Uri;)LQ/d;", "Ljava/io/File;", Action.FILE_ATTRIBUTE, "b", "(Ljava/io/File;)LQ/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final ImpExFileExtension m10113a(String displayName) {
            if (displayName != null && StringsJVM.m8995w(displayName, ".zip", false, 2, null)) {
                return ImpExFileExtension.Zip;
            }
            if (displayName == null || !StringsJVM.m8995w(displayName, ".json", false, 2, null)) {
                return null;
            }
            return ImpExFileExtension.Json;
        }

        /* JADX INFO: renamed from: b */
        public final ImpExFileExtension m10114b(File file) {
            Intrinsics3.m34267g(file, "file");
            if (Intrinsics3.m34262b(Utils4.m37617m(file), "zip")) {
                return ImpExFileExtension.Zip;
            }
            if (Intrinsics3.m34262b(Utils4.m37617m(file), "json")) {
                return ImpExFileExtension.Json;
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final ImpExFileExtension m10115c(Uri uri) {
            Intrinsics3.m34267g(uri, "uri");
            try {
                return m10114b(androidx.core.net.Uri.toFile(uri));
            } catch (Throwable unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: d */
        public final ImpExFileExtension m10116d(String mimeType) {
            if (Intrinsics3.m34262b(mimeType, "Application_Json")) {
                return ImpExFileExtension.Json;
            }
            if (Intrinsics3.m34262b(mimeType, "Application_Zip")) {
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
