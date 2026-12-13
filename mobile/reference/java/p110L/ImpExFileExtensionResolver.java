package p110L;

import android.net.Uri;
import p160Q.ImpExFileExtension;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L.f, reason: use source file name */
/* JADX INFO: compiled from: ImpExFileExtensionResolver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0005J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LL/f;", "", "Landroid/net/Uri;", "uri", "LL/f$a;", "a", "(Landroid/net/Uri;)LL/f$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface ImpExFileExtensionResolver {

    /* JADX INFO: renamed from: L.f$a, reason: from toString */
    /* JADX INFO: compiled from: ImpExFileExtensionResolver.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0011\u0010\t¨\u0006\u0016"}, m34209d2 = {"LL/f$a;", "", "LQ/d;", "extension", "", "displayName", "<init>", "(LQ/d;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LQ/d;", "b", "()LQ/d;", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Resolution {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final ImpExFileExtension extension;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String displayName;

        public Resolution(ImpExFileExtension impExFileExtension, String str) {
            this.extension = impExFileExtension;
            this.displayName = str;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDisplayName() {
            return this.displayName;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ImpExFileExtension getExtension() {
            return this.extension;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Resolution)) {
                return false;
            }
            Resolution resolution = (Resolution) other;
            return this.extension == resolution.extension && Intrinsics3.m34262b(this.displayName, resolution.displayName);
        }

        public int hashCode() {
            ImpExFileExtension impExFileExtension = this.extension;
            int iHashCode = (impExFileExtension == null ? 0 : impExFileExtension.hashCode()) * 31;
            String str = this.displayName;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Resolution(extension=" + this.extension + ", displayName=" + this.displayName + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    Resolution mo7317a(Uri uri);
}
