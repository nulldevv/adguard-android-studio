package p467r8;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import p368i8.ClassId;
import p368i8.FqName;

/* JADX INFO: renamed from: r8.d, reason: use source file name */
/* JADX INFO: compiled from: JvmClassName.java */
/* JADX INFO: loaded from: classes3.dex */
public class JvmClassName {

    /* JADX INFO: renamed from: a */
    public final String f39586a;

    /* JADX INFO: renamed from: b */
    public FqName f39587b;

    public JvmClassName(String str) {
        if (str == null) {
            m37795a(5);
        }
        this.f39586a = str;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m37795a(int i10) {
        String str = (i10 == 3 || i10 == 6 || i10 == 7 || i10 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 3 || i10 == 6 || i10 == 7 || i10 == 8) ? 2 : 3];
        switch (i10) {
            case 1:
                objArr[0] = "classId";
                break;
            case 2:
            case 4:
                objArr[0] = "fqName";
                break;
            case 3:
            case 6:
            case 7:
            case 8:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            case 5:
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i10 == 3) {
            objArr[1] = "byFqNameWithoutInnerClasses";
        } else if (i10 == 6) {
            objArr[1] = "getFqNameForClassNameWithoutDollars";
        } else if (i10 == 7) {
            objArr[1] = "getPackageFqName";
        } else if (i10 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
        } else {
            objArr[1] = "getInternalName";
        }
        switch (i10) {
            case 1:
                objArr[2] = "byClassId";
                break;
            case 2:
            case 4:
                objArr[2] = "byFqNameWithoutInnerClasses";
                break;
            case 3:
            case 6:
            case 7:
            case 8:
                break;
            case 5:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "byInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 6 && i10 != 7 && i10 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static JvmClassName m37796b(ClassId classId) {
        if (classId == null) {
            m37795a(1);
        }
        FqName fqNameM29858h = classId.m29858h();
        String strReplace = classId.m29859i().m29865b().replace(CoreConstants.DOT, CoreConstants.DOLLAR);
        if (fqNameM29858h.m29867d()) {
            return new JvmClassName(strReplace);
        }
        return new JvmClassName(fqNameM29858h.m29865b().replace(CoreConstants.DOT, JsonPointer.SEPARATOR) + "/" + strReplace);
    }

    /* JADX INFO: renamed from: c */
    public static JvmClassName m37797c(FqName fqName) {
        if (fqName == null) {
            m37795a(2);
        }
        JvmClassName jvmClassName = new JvmClassName(fqName.m29865b().replace(CoreConstants.DOT, JsonPointer.SEPARATOR));
        jvmClassName.f39587b = fqName;
        return jvmClassName;
    }

    /* JADX INFO: renamed from: d */
    public static JvmClassName m37798d(String str) {
        if (str == null) {
            m37795a(0);
        }
        return new JvmClassName(str);
    }

    /* JADX INFO: renamed from: e */
    public FqName m37799e() {
        return new FqName(this.f39586a.replace(JsonPointer.SEPARATOR, CoreConstants.DOT));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f39586a.equals(((JvmClassName) obj).f39586a);
    }

    /* JADX INFO: renamed from: f */
    public String m37800f() {
        String str = this.f39586a;
        if (str == null) {
            m37795a(8);
        }
        return str;
    }

    /* JADX INFO: renamed from: g */
    public FqName m37801g() {
        int iLastIndexOf = this.f39586a.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            return new FqName(this.f39586a.substring(0, iLastIndexOf).replace(JsonPointer.SEPARATOR, CoreConstants.DOT));
        }
        FqName fqName = FqName.f33758c;
        if (fqName == null) {
            m37795a(7);
        }
        return fqName;
    }

    public int hashCode() {
        return this.f39586a.hashCode();
    }

    public String toString() {
        return this.f39586a;
    }
}
