package p496y6;

import java.io.File;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y6.l, reason: use source file name */
/* JADX INFO: compiled from: FileTreeWalk.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"Ljava/io/File;", "Ly6/h;", "direction", "Ly6/g;", "j", "(Ljava/io/File;Ly6/h;)Ly6/g;", "k", "(Ljava/io/File;)Ly6/g;", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/io/FilesKt")
public class FileTreeWalk3 extends FileReadWrite2 {
    /* JADX INFO: renamed from: j */
    public static final FileTreeWalk m26239j(File file, FileTreeWalk2 direction) {
        Intrinsics.m19859f(file, "<this>");
        Intrinsics.m19859f(direction, "direction");
        return new FileTreeWalk(file, direction);
    }

    /* JADX INFO: renamed from: k */
    public static final FileTreeWalk m26240k(File file) {
        Intrinsics.m19859f(file, "<this>");
        return m26239j(file, FileTreeWalk2.BOTTOM_UP);
    }
}
