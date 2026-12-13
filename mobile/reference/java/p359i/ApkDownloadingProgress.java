package p359i;

import android.net.Uri;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: i.a, reason: use source file name */
/* JADX INFO: compiled from: ApkDownloadingProgress.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m34209d2 = {"Li/a;", "", "<init>", "()V", "a", "b", "c", "Li/a$a;", "Li/a$b;", "Li/a$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class ApkDownloadingProgress {

    /* JADX INFO: renamed from: i.a$a */
    /* JADX INFO: compiled from: ApkDownloadingProgress.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Li/a$a;", "Li/a;", "Landroid/net/Uri;", "apkFileUri", "<init>", "(Landroid/net/Uri;)V", "a", "Landroid/net/Uri;", "()Landroid/net/Uri;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a extends ApkDownloadingProgress {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Uri apkFileUri;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Uri apkFileUri) {
            super(null);
            Intrinsics3.m34267g(apkFileUri, "apkFileUri");
            this.apkFileUri = apkFileUri;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Uri getApkFileUri() {
            return this.apkFileUri;
        }
    }

    /* JADX INFO: renamed from: i.a$b */
    /* JADX INFO: compiled from: ApkDownloadingProgress.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Li/a$b;", "Li/a;", "Li/a$b$a;", "cause", "<init>", "(Li/a$b$a;)V", "a", "Li/a$b$a;", "()Li/a$b$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends ApkDownloadingProgress {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final a cause;

        /* JADX INFO: renamed from: i.a$b$a */
        /* JADX INFO: compiled from: ApkDownloadingProgress.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m34209d2 = {"Li/a$b$a;", "", "<init>", "(Ljava/lang/String;I)V", "EmptyFilePath", "FileNotDeleted", "Canceled", "EmptyFileUri", "InvalidApk", "FileOperationFailed", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public enum a {
            EmptyFilePath,
            FileNotDeleted,
            Canceled,
            EmptyFileUri,
            InvalidApk,
            FileOperationFailed;

            private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

            public static EnumEntries<a> getEntries() {
                return $ENTRIES;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a cause) {
            super(null);
            Intrinsics3.m34267g(cause, "cause");
            this.cause = cause;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getCause() {
            return this.cause;
        }
    }

    /* JADX INFO: renamed from: i.a$c */
    /* JADX INFO: compiled from: ApkDownloadingProgress.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Li/a$c;", "Li/a;", "", "progress", "<init>", "(I)V", "a", "I", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c extends ApkDownloadingProgress {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int progress;

        public c(int i10) {
            super(null);
            this.progress = i10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }
    }

    public ApkDownloadingProgress() {
    }

    public /* synthetic */ ApkDownloadingProgress(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
