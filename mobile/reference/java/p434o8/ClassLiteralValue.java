package p434o8;

import p368i8.ClassId;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o8.f, reason: use source file name */
/* JADX INFO: compiled from: ClassLiteralValue.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassLiteralValue {

    /* JADX INFO: renamed from: a */
    public final ClassId f38843a;

    /* JADX INFO: renamed from: b */
    public final int f38844b;

    public ClassLiteralValue(ClassId classId, int i10) {
        Intrinsics3.m34267g(classId, "classId");
        this.f38843a = classId;
        this.f38844b = i10;
    }

    /* JADX INFO: renamed from: a */
    public final ClassId m36795a() {
        return this.f38843a;
    }

    /* JADX INFO: renamed from: b */
    public final int m36796b() {
        return this.f38844b;
    }

    /* JADX INFO: renamed from: c */
    public final int m36797c() {
        return this.f38844b;
    }

    /* JADX INFO: renamed from: d */
    public final ClassId m36798d() {
        return this.f38843a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ClassLiteralValue)) {
            return false;
        }
        ClassLiteralValue classLiteralValue = (ClassLiteralValue) obj;
        return Intrinsics3.m34262b(this.f38843a, classLiteralValue.f38843a) && this.f38844b == classLiteralValue.f38844b;
    }

    public int hashCode() {
        return (this.f38843a.hashCode() * 31) + Integer.hashCode(this.f38844b);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        int i10 = this.f38844b;
        for (int i11 = 0; i11 < i10; i11++) {
            sb.append("kotlin/Array<");
        }
        sb.append(this.f38843a);
        int i12 = this.f38844b;
        for (int i13 = 0; i13 < i12; i13++) {
            sb.append(">");
        }
        String string = sb.toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }
}
