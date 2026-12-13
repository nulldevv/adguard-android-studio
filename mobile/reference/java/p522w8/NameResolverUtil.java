package p522w8;

import p335f8.NameResolver;
import p368i8.ClassId;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.y, reason: use source file name */
/* JADX INFO: compiled from: NameResolverUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NameResolverUtil {
    /* JADX INFO: renamed from: a */
    public static final ClassId m39715a(NameResolver nameResolver, int i10) {
        Intrinsics3.m34267g(nameResolver, "<this>");
        ClassId classIdM29852f = ClassId.m29852f(nameResolver.mo28682a(i10), nameResolver.mo28683b(i10));
        Intrinsics3.m34266f(classIdM29852f, "fromString(...)");
        return classIdM29852f;
    }

    /* JADX INFO: renamed from: b */
    public static final Name2 m39716b(NameResolver nameResolver, int i10) {
        Intrinsics3.m34267g(nameResolver, "<this>");
        Name2 name2M29896i = Name2.m29896i(nameResolver.getString(i10));
        Intrinsics3.m34266f(name2M29896i, "guessByFirstCharacter(...)");
        return name2M29896i;
    }
}
