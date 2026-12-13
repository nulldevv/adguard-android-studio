package p417q7;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import com.fasterxml.jackson.core.JsonPointer;

/* JADX INFO: renamed from: q7.b, reason: use source file name */
/* JADX INFO: compiled from: ClassId.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassId {

    /* JADX INFO: renamed from: a */
    public final FqName f19893a;

    /* JADX INFO: renamed from: b */
    public final FqName f19894b;

    /* JADX INFO: renamed from: c */
    public final boolean f19895c;

    public ClassId(FqName fqName, FqName fqName2, boolean z9) {
        if (fqName == null) {
            m23547a(1);
        }
        if (fqName2 == null) {
            m23547a(2);
        }
        this.f19893a = fqName;
        this.f19894b = fqName2;
        this.f19895c = z9;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m23547a(int i9) {
        String str;
        int i10;
        if (i9 != 5 && i9 != 6 && i9 != 7 && i9 != 9) {
            switch (i9) {
                case 13:
                case 14:
                case 15:
                case 16:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i9 != 5 && i9 != 6 && i9 != 7 && i9 != 9) {
            switch (i9) {
                case 13:
                case 14:
                case 15:
                case 16:
                    i10 = 2;
                    break;
                default:
                    i10 = 3;
                    break;
            }
        } else {
            i10 = 2;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
            case 1:
            case 3:
                objArr[0] = "packageFqName";
                break;
            case 2:
                objArr[0] = "relativeClassName";
                break;
            case 4:
                objArr[0] = "topLevelName";
                break;
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                break;
            case 8:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 10:
                objArr[0] = "segment";
                break;
            case 11:
            case 12:
                objArr[0] = TypedValues.Custom.S_STRING;
                break;
            default:
                objArr[0] = "topLevelFqName";
                break;
        }
        if (i9 == 5) {
            objArr[1] = "getPackageFqName";
        } else if (i9 == 6) {
            objArr[1] = "getRelativeClassName";
        } else if (i9 == 7) {
            objArr[1] = "getShortClassName";
        } else if (i9 != 9) {
            switch (i9) {
                case 13:
                case 14:
                    objArr[1] = "asString";
                    break;
                case 15:
                case 16:
                    objArr[1] = "asFqNameString";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/name/ClassId";
                    break;
            }
        } else {
            objArr[1] = "asSingleFqName";
        }
        switch (i9) {
            case 1:
            case 2:
            case 3:
            case 4:
                objArr[2] = "<init>";
                break;
            case 5:
            case 6:
            case 7:
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
                break;
            case 8:
                objArr[2] = "createNestedClassId";
                break;
            case 10:
                objArr[2] = "startsWith";
                break;
            case 11:
            case 12:
                objArr[2] = "fromString";
                break;
            default:
                objArr[2] = "topLevel";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i9 != 5 && i9 != 6 && i9 != 7 && i9 != 9) {
            switch (i9) {
                case 13:
                case 14:
                case 15:
                case 16:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: e */
    public static ClassId m23548e(String str) {
        if (str == null) {
            m23547a(11);
        }
        return m23549f(str, false);
    }

    /* JADX INFO: renamed from: f */
    public static ClassId m23549f(String str, boolean z9) {
        String str2;
        if (str == null) {
            m23547a(12);
        }
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            str2 = "";
        } else {
            String strReplace = str.substring(0, iLastIndexOf).replace(JsonPointer.SEPARATOR, CoreConstants.DOT);
            str = str.substring(iLastIndexOf + 1);
            str2 = strReplace;
        }
        return new ClassId(new FqName(str2), new FqName(str), z9);
    }

    /* JADX INFO: renamed from: m */
    public static ClassId m23550m(FqName fqName) {
        if (fqName == null) {
            m23547a(0);
        }
        return new ClassId(fqName.m23565e(), fqName.m23567g());
    }

    /* JADX INFO: renamed from: b */
    public FqName m23551b() {
        if (this.f19893a.m23564d()) {
            FqName fqName = this.f19894b;
            if (fqName == null) {
                m23547a(9);
            }
            return fqName;
        }
        return new FqName(this.f19893a.m23562b() + "." + this.f19894b.m23562b());
    }

    /* JADX INFO: renamed from: c */
    public String m23552c() {
        if (this.f19893a.m23564d()) {
            String strM23562b = this.f19894b.m23562b();
            if (strM23562b == null) {
                m23547a(13);
            }
            return strM23562b;
        }
        String str = this.f19893a.m23562b().replace(CoreConstants.DOT, JsonPointer.SEPARATOR) + "/" + this.f19894b.m23562b();
        if (str == null) {
            m23547a(14);
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    public ClassId m23553d(Name2 name2) {
        if (name2 == null) {
            m23547a(8);
        }
        return new ClassId(m23555h(), this.f19894b.m23563c(name2), this.f19895c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClassId.class != obj.getClass()) {
            return false;
        }
        ClassId classId = (ClassId) obj;
        return this.f19893a.equals(classId.f19893a) && this.f19894b.equals(classId.f19894b) && this.f19895c == classId.f19895c;
    }

    /* JADX INFO: renamed from: g */
    public ClassId m23554g() {
        FqName fqNameM23565e = this.f19894b.m23565e();
        if (fqNameM23565e.m23564d()) {
            return null;
        }
        return new ClassId(m23555h(), fqNameM23565e, this.f19895c);
    }

    /* JADX INFO: renamed from: h */
    public FqName m23555h() {
        FqName fqName = this.f19893a;
        if (fqName == null) {
            m23547a(5);
        }
        return fqName;
    }

    public int hashCode() {
        return (((this.f19893a.hashCode() * 31) + this.f19894b.hashCode()) * 31) + Boolean.valueOf(this.f19895c).hashCode();
    }

    /* JADX INFO: renamed from: i */
    public FqName m23556i() {
        FqName fqName = this.f19894b;
        if (fqName == null) {
            m23547a(6);
        }
        return fqName;
    }

    /* JADX INFO: renamed from: j */
    public Name2 m23557j() {
        Name2 name2M23567g = this.f19894b.m23567g();
        if (name2M23567g == null) {
            m23547a(7);
        }
        return name2M23567g;
    }

    /* JADX INFO: renamed from: k */
    public boolean m23558k() {
        return this.f19895c;
    }

    /* JADX INFO: renamed from: l */
    public boolean m23559l() {
        return !this.f19894b.m23565e().m23564d();
    }

    public String toString() {
        if (!this.f19893a.m23564d()) {
            return m23552c();
        }
        return "/" + m23552c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClassId(FqName fqName, Name2 name2) {
        this(fqName, FqName.m23561k(name2), false);
        if (fqName == null) {
            m23547a(3);
        }
        if (name2 == null) {
            m23547a(4);
        }
    }
}
