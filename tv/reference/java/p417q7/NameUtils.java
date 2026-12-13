package p417q7;

import p007A6.JvmPlatformAnnotations;
import p197V7.Regex4;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: q7.g, reason: use source file name */
/* JADX INFO: compiled from: NameUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NameUtils {

    /* JADX INFO: renamed from: a */
    public static final NameUtils f19909a = new NameUtils();

    /* JADX INFO: renamed from: b */
    public static final Regex4 f19910b = new Regex4("[^\\p{L}\\p{Digit}]");

    /* JADX INFO: renamed from: c */
    public static final String f19911c = "$context_receiver";

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: a */
    public static final Name2 m23601a(int i9) {
        Name2 name2M23594j = Name2.m23594j(f19911c + '_' + i9);
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        return name2M23594j;
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final String m23602b(String name) {
        Intrinsics.m19859f(name, "name");
        return f19910b.m7022f(name, "_");
    }
}
