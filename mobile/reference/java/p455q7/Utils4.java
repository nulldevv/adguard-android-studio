package p455q7;

import ch.qos.logback.core.CoreConstants;
import java.io.File;
import p139N8.Strings2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: q7.m, reason: use source file name */
/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0015\u0010\u0007\u001a\u00020\u0004*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0015\u0010\t\u001a\u00020\u0004*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006¨\u0006\n"}, m34209d2 = {"Ljava/io/File;", "", "l", "(Ljava/io/File;)Z", "", "m", "(Ljava/io/File;)Ljava/lang/String;", "extension", "n", "nameWithoutExtension", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/io/FilesKt")
public class Utils4 extends FileTreeWalk3 {
    /* JADX INFO: renamed from: l */
    public static boolean m37616l(File file) {
        Intrinsics3.m34267g(file, "<this>");
        while (true) {
            boolean z9 = true;
            for (File file2 : FileTreeWalk3.m37615k(file)) {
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
    public static String m37617m(File file) {
        Intrinsics3.m34267g(file, "<this>");
        String name = file.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        return Strings2.m9023R0(name, CoreConstants.DOT, "");
    }

    /* JADX INFO: renamed from: n */
    public static String m37618n(File file) {
        Intrinsics3.m34267g(file, "<this>");
        String name = file.getName();
        Intrinsics3.m34266f(name, "getName(...)");
        return Strings2.m9041a1(name, ".", null, 2, null);
    }
}
