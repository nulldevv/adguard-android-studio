package p507z7;

import ch.qos.logback.core.CoreConstants;
import com.fasterxml.jackson.core.JsonPointer;
import p417q7.ClassId;
import p417q7.FqName;

/* JADX INFO: renamed from: z7.d, reason: use source file name */
/* JADX INFO: compiled from: JvmClassName.java */
/* JADX INFO: loaded from: classes3.dex */
public class JvmClassName {

    /* JADX INFO: renamed from: a */
    public final String f21996a;

    /* JADX INFO: renamed from: b */
    public FqName f21997b;

    public JvmClassName(String str) {
        if (str == null) {
            m26400a(5);
        }
        this.f21996a = str;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m26400a(int i9) {
        String str = (i9 == 3 || i9 == 6 || i9 == 7 || i9 == 8) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i9 == 3 || i9 == 6 || i9 == 7 || i9 == 8) ? 2 : 3];
        switch (i9) {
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
        if (i9 == 3) {
            objArr[1] = "byFqNameWithoutInnerClasses";
        } else if (i9 == 6) {
            objArr[1] = "getFqNameForClassNameWithoutDollars";
        } else if (i9 == 7) {
            objArr[1] = "getPackageFqName";
        } else if (i9 != 8) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
        } else {
            objArr[1] = "getInternalName";
        }
        switch (i9) {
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
        if (i9 != 3 && i9 != 6 && i9 != 7 && i9 != 8) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static JvmClassName m26401b(ClassId classId) {
        if (classId == null) {
            m26400a(1);
        }
        FqName fqNameM23555h = classId.m23555h();
        String strReplace = classId.m23556i().m23562b().replace(CoreConstants.DOT, CoreConstants.DOLLAR);
        if (fqNameM23555h.m23564d()) {
            return new JvmClassName(strReplace);
        }
        return new JvmClassName(fqNameM23555h.m23562b().replace(CoreConstants.DOT, JsonPointer.SEPARATOR) + "/" + strReplace);
    }

    /* JADX INFO: renamed from: c */
    public static JvmClassName m26402c(FqName fqName) {
        if (fqName == null) {
            m26400a(2);
        }
        JvmClassName jvmClassName = new JvmClassName(fqName.m23562b().replace(CoreConstants.DOT, JsonPointer.SEPARATOR));
        jvmClassName.f21997b = fqName;
        return jvmClassName;
    }

    /* JADX INFO: renamed from: d */
    public static JvmClassName m26403d(String str) {
        if (str == null) {
            m26400a(0);
        }
        return new JvmClassName(str);
    }

    /* JADX INFO: renamed from: e */
    public FqName m26404e() {
        return new FqName(this.f21996a.replace(JsonPointer.SEPARATOR, CoreConstants.DOT));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f21996a.equals(((JvmClassName) obj).f21996a);
    }

    /* JADX INFO: renamed from: f */
    public String m26405f() {
        String str = this.f21996a;
        if (str == null) {
            m26400a(8);
        }
        return str;
    }

    /* JADX INFO: renamed from: g */
    public FqName m26406g() {
        int iLastIndexOf = this.f21996a.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            return new FqName(this.f21996a.substring(0, iLastIndexOf).replace(JsonPointer.SEPARATOR, CoreConstants.DOT));
        }
        FqName fqName = FqName.f19896c;
        if (fqName == null) {
            m26400a(7);
        }
        return fqName;
    }

    public int hashCode() {
        return this.f21996a.hashCode();
    }

    public String toString() {
        return this.f21996a;
    }
}
