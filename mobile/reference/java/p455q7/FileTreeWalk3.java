package p455q7;

import java.io.File;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: q7.l, reason: use source file name */
/* JADX INFO: compiled from: FileTreeWalk.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0006\u001a\u00020\u0003*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"Ljava/io/File;", "Lq7/h;", "direction", "Lq7/g;", "j", "(Ljava/io/File;Lq7/h;)Lq7/g;", "k", "(Ljava/io/File;)Lq7/g;", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/io/FilesKt")
public class FileTreeWalk3 extends FileReadWrite2 {
    /* JADX INFO: renamed from: j */
    public static final FileTreeWalk m37614j(File file, FileTreeWalk2 direction) {
        Intrinsics3.m34267g(file, "<this>");
        Intrinsics3.m34267g(direction, "direction");
        return new FileTreeWalk(file, direction);
    }

    /* JADX INFO: renamed from: k */
    public static final FileTreeWalk m37615k(File file) {
        Intrinsics3.m34267g(file, "<this>");
        return m37614j(file, FileTreeWalk2.BOTTOM_UP);
    }
}
