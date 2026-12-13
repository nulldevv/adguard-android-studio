package p522w8;

import ch.qos.logback.core.CoreConstants;
import p098J7.SourceElement;
import p313d8.C7959c;
import p335f8.BinaryVersion;
import p335f8.NameResolver;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.g, reason: use source file name */
/* JADX INFO: compiled from: ClassData.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassData {

    /* JADX INFO: renamed from: a */
    public final NameResolver f41586a;

    /* JADX INFO: renamed from: b */
    public final C7959c f41587b;

    /* JADX INFO: renamed from: c */
    public final BinaryVersion f41588c;

    /* JADX INFO: renamed from: d */
    public final SourceElement f41589d;

    public ClassData(NameResolver nameResolver, C7959c classProto, BinaryVersion metadataVersion, SourceElement sourceElement) {
        Intrinsics3.m34267g(nameResolver, "nameResolver");
        Intrinsics3.m34267g(classProto, "classProto");
        Intrinsics3.m34267g(metadataVersion, "metadataVersion");
        Intrinsics3.m34267g(sourceElement, "sourceElement");
        this.f41586a = nameResolver;
        this.f41587b = classProto;
        this.f41588c = metadataVersion;
        this.f41589d = sourceElement;
    }

    /* JADX INFO: renamed from: a */
    public final NameResolver m39631a() {
        return this.f41586a;
    }

    /* JADX INFO: renamed from: b */
    public final C7959c m39632b() {
        return this.f41587b;
    }

    /* JADX INFO: renamed from: c */
    public final BinaryVersion m39633c() {
        return this.f41588c;
    }

    /* JADX INFO: renamed from: d */
    public final SourceElement m39634d() {
        return this.f41589d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassData)) {
            return false;
        }
        ClassData classData = (ClassData) obj;
        return Intrinsics3.m34262b(this.f41586a, classData.f41586a) && Intrinsics3.m34262b(this.f41587b, classData.f41587b) && Intrinsics3.m34262b(this.f41588c, classData.f41588c) && Intrinsics3.m34262b(this.f41589d, classData.f41589d);
    }

    public int hashCode() {
        return (((((this.f41586a.hashCode() * 31) + this.f41587b.hashCode()) * 31) + this.f41588c.hashCode()) * 31) + this.f41589d.hashCode();
    }

    public String toString() {
        return "ClassData(nameResolver=" + this.f41586a + ", classProto=" + this.f41587b + ", metadataVersion=" + this.f41588c + ", sourceElement=" + this.f41589d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
