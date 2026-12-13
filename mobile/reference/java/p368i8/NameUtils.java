package p368i8;

import p139N8.Regex4;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: i8.g, reason: use source file name */
/* JADX INFO: compiled from: NameUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NameUtils {

    /* JADX INFO: renamed from: a */
    public static final NameUtils f33771a = new NameUtils();

    /* JADX INFO: renamed from: b */
    public static final Regex4 f33772b = new Regex4("[^\\p{L}\\p{Digit}]");

    /* JADX INFO: renamed from: c */
    public static final String f33773c = "$context_receiver";

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: a */
    public static final Name2 m29904a(int i10) {
        Name2 name2M29897j = Name2.m29897j(f33773c + '_' + i10);
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        return name2M29897j;
    }

    @JvmPlatformAnnotations
    /* JADX INFO: renamed from: b */
    public static final String m29905b(String name) {
        Intrinsics3.m34267g(name, "name");
        return f33772b.m8872f(name, "_");
    }
}
