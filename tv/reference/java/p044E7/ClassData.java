package p044E7;

import ch.qos.logback.core.CoreConstants;
import p160R6.SourceElement;
import p367l7.C6529c;
import p387n7.BinaryVersion;
import p387n7.NameResolver;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.g, reason: use source file name */
/* JADX INFO: compiled from: ClassData.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassData {

    /* JADX INFO: renamed from: a */
    public final NameResolver f1044a;

    /* JADX INFO: renamed from: b */
    public final C6529c f1045b;

    /* JADX INFO: renamed from: c */
    public final BinaryVersion f1046c;

    /* JADX INFO: renamed from: d */
    public final SourceElement f1047d;

    public ClassData(NameResolver nameResolver, C6529c classProto, BinaryVersion metadataVersion, SourceElement sourceElement) {
        Intrinsics.m19859f(nameResolver, "nameResolver");
        Intrinsics.m19859f(classProto, "classProto");
        Intrinsics.m19859f(metadataVersion, "metadataVersion");
        Intrinsics.m19859f(sourceElement, "sourceElement");
        this.f1044a = nameResolver;
        this.f1045b = classProto;
        this.f1046c = metadataVersion;
        this.f1047d = sourceElement;
    }

    /* JADX INFO: renamed from: a */
    public final NameResolver m1266a() {
        return this.f1044a;
    }

    /* JADX INFO: renamed from: b */
    public final C6529c m1267b() {
        return this.f1045b;
    }

    /* JADX INFO: renamed from: c */
    public final BinaryVersion m1268c() {
        return this.f1046c;
    }

    /* JADX INFO: renamed from: d */
    public final SourceElement m1269d() {
        return this.f1047d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassData)) {
            return false;
        }
        ClassData classData = (ClassData) obj;
        return Intrinsics.m19854a(this.f1044a, classData.f1044a) && Intrinsics.m19854a(this.f1045b, classData.f1045b) && Intrinsics.m19854a(this.f1046c, classData.f1046c) && Intrinsics.m19854a(this.f1047d, classData.f1047d);
    }

    public int hashCode() {
        return (((((this.f1044a.hashCode() * 31) + this.f1045b.hashCode()) * 31) + this.f1046c.hashCode()) * 31) + this.f1047d.hashCode();
    }

    public String toString() {
        return "ClassData(nameResolver=" + this.f1044a + ", classProto=" + this.f1045b + ", metadataVersion=" + this.f1046c + ", sourceElement=" + this.f1047d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
