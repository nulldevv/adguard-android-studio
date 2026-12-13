package p044E7;

import p387n7.NameResolver;
import p417q7.ClassId;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.y, reason: use source file name */
/* JADX INFO: compiled from: NameResolverUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NameResolverUtil {
    /* JADX INFO: renamed from: a */
    public static final ClassId m1356a(NameResolver nameResolver, int i9) {
        Intrinsics.m19859f(nameResolver, "<this>");
        ClassId classIdM23549f = ClassId.m23549f(nameResolver.mo22383a(i9), nameResolver.mo22384b(i9));
        Intrinsics.m19858e(classIdM23549f, "fromString(...)");
        return classIdM23549f;
    }

    /* JADX INFO: renamed from: b */
    public static final Name2 m1357b(NameResolver nameResolver, int i9) {
        Intrinsics.m19859f(nameResolver, "<this>");
        Name2 name2M23593i = Name2.m23593i(nameResolver.getString(i9));
        Intrinsics.m19858e(name2M23593i, "guessByFirstCharacter(...)");
        return name2M23593i;
    }
}
