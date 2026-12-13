package p477w7;

import p417q7.ClassId;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w7.f, reason: use source file name */
/* JADX INFO: compiled from: ClassLiteralValue.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassLiteralValue {

    /* JADX INFO: renamed from: a */
    public final ClassId f21291a;

    /* JADX INFO: renamed from: b */
    public final int f21292b;

    public ClassLiteralValue(ClassId classId, int i9) {
        Intrinsics.m19859f(classId, "classId");
        this.f21291a = classId;
        this.f21292b = i9;
    }

    /* JADX INFO: renamed from: a */
    public final ClassId m25652a() {
        return this.f21291a;
    }

    /* JADX INFO: renamed from: b */
    public final int m25653b() {
        return this.f21292b;
    }

    /* JADX INFO: renamed from: c */
    public final int m25654c() {
        return this.f21292b;
    }

    /* JADX INFO: renamed from: d */
    public final ClassId m25655d() {
        return this.f21291a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassLiteralValue)) {
            return false;
        }
        ClassLiteralValue classLiteralValue = (ClassLiteralValue) obj;
        return Intrinsics.m19854a(this.f21291a, classLiteralValue.f21291a) && this.f21292b == classLiteralValue.f21292b;
    }

    public int hashCode() {
        return (this.f21291a.hashCode() * 31) + Integer.hashCode(this.f21292b);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i9 = this.f21292b;
        for (int i10 = 0; i10 < i9; i10++) {
            sb.append("kotlin/Array<");
        }
        sb.append(this.f21291a);
        int i11 = this.f21292b;
        for (int i12 = 0; i12 < i11; i12++) {
            sb.append(">");
        }
        String string = sb.toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }
}
