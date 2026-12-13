package p463r4;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: r4.k, reason: use source file name */
/* JADX INFO: compiled from: Zippable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0003\u0006\u0007R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0003\b\t\n¨\u0006\u000b"}, m34209d2 = {"Lr4/k;", "", "", "a", "()Ljava/lang/String;", "pathInZip", "b", "c", "Lr4/k$a;", "Lr4/k$b;", "Lr4/k$c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface Zippable {

    /* JADX INFO: renamed from: r4.k$a */
    /* JADX INFO: compiled from: Zippable.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lr4/k$a;", "Lr4/k;", "", "directoryPath", "pathInZip", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a implements Zippable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String directoryPath;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String pathInZip;

        public a(String directoryPath, String pathInZip) {
            Intrinsics3.m34267g(directoryPath, "directoryPath");
            Intrinsics3.m34267g(pathInZip, "pathInZip");
            this.directoryPath = directoryPath;
            this.pathInZip = pathInZip;
        }

        @Override // p463r4.Zippable
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getPathInZip() {
            return this.pathInZip;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getDirectoryPath() {
            return this.directoryPath;
        }
    }

    /* JADX INFO: renamed from: r4.k$b */
    /* JADX INFO: compiled from: Zippable.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lr4/k$b;", "Lr4/k;", "", "path", "pathInZip", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b implements Zippable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String path;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String pathInZip;

        public b(String path, String pathInZip) {
            Intrinsics3.m34267g(path, "path");
            Intrinsics3.m34267g(pathInZip, "pathInZip");
            this.path = path;
            this.pathInZip = pathInZip;
        }

        @Override // p463r4.Zippable
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getPathInZip() {
            return this.pathInZip;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getPath() {
            return this.path;
        }
    }

    /* JADX INFO: renamed from: r4.k$c */
    /* JADX INFO: compiled from: Zippable.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\b\u001a\u0004\b\u0007\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lr4/k$c;", "Lr4/k;", "", "data", "pathInZip", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c implements Zippable {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String data;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String pathInZip;

        public c(String data, String pathInZip) {
            Intrinsics3.m34267g(data, "data");
            Intrinsics3.m34267g(pathInZip, "pathInZip");
            this.data = data;
            this.pathInZip = pathInZip;
        }

        @Override // p463r4.Zippable
        /* JADX INFO: renamed from: a, reason: from getter */
        public String getPathInZip() {
            return this.pathInZip;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getData() {
            return this.data;
        }
    }

    /* JADX INFO: renamed from: a */
    String getPathInZip();
}
