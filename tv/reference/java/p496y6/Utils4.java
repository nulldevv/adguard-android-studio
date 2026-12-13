package p496y6;

import ch.qos.logback.core.CoreConstants;
import java.io.File;
import p197V7.Strings2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: y6.m, reason: use source file name */
/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0007\u001a\u00020\u0004*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0015\u0010\t\u001a\u00020\u0004*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, m19802d2 = {"Ljava/io/File;", "", "l", "(Ljava/io/File;)Z", "", "m", "(Ljava/io/File;)Ljava/lang/String;", "extension", "n", "nameWithoutExtension", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/io/FilesKt")
public class Utils4 extends FileTreeWalk3 {
    /* JADX INFO: renamed from: l */
    public static boolean m26241l(File file) {
        Intrinsics.m19859f(file, "<this>");
        while (true) {
            boolean z9 = true;
            for (File file2 : FileTreeWalk3.m26240k(file)) {
                if (file2.delete() || !file2.exists()) {
                    if (z9) {
                    }
                }
                z9 = false;
            }
            return z9;
        }
    }

    /* JADX INFO: renamed from: m */
    public static String m26242m(File file) {
        Intrinsics.m19859f(file, "<this>");
        String name = file.getName();
        Intrinsics.m19858e(name, "getName(...)");
        return Strings2.m7169R0(name, CoreConstants.DOT, "");
    }

    /* JADX INFO: renamed from: n */
    public static String m26243n(File file) {
        Intrinsics.m19859f(file, "<this>");
        String name = file.getName();
        Intrinsics.m19858e(name, "getName(...)");
        return Strings2.m7187a1(name, ".", null, 2, null);
    }
}
