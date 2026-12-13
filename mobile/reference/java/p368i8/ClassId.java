package p368i8;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import com.fasterxml.jackson.core.JsonPointer;

/* JADX INFO: renamed from: i8.b, reason: use source file name */
/* JADX INFO: compiled from: ClassId.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ClassId {

    /* JADX INFO: renamed from: a */
    public final FqName f33755a;

    /* JADX INFO: renamed from: b */
    public final FqName f33756b;

    /* JADX INFO: renamed from: c */
    public final boolean f33757c;

    public ClassId(FqName fqName, FqName fqName2, boolean z9) {
        if (fqName == null) {
            m29850a(1);
        }
        if (fqName2 == null) {
            m29850a(2);
        }
        this.f33755a = fqName;
        this.f33756b = fqName2;
        this.f33757c = z9;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29850a(int i10) {
        String str;
        int i11;
        if (i10 != 5 && i10 != 6 && i10 != 7 && i10 != 9) {
            switch (i10) {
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
        if (i10 != 5 && i10 != 6 && i10 != 7 && i10 != 9) {
            switch (i10) {
                case 13:
                case 14:
                case 15:
                case 16:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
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
        if (i10 == 5) {
            objArr[1] = "getPackageFqName";
        } else if (i10 == 6) {
            objArr[1] = "getRelativeClassName";
        } else if (i10 == 7) {
            objArr[1] = "getShortClassName";
        } else if (i10 != 9) {
            switch (i10) {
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
        switch (i10) {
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
        if (i10 != 5 && i10 != 6 && i10 != 7 && i10 != 9) {
            switch (i10) {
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
    public static ClassId m29851e(String str) {
        if (str == null) {
            m29850a(11);
        }
        return m29852f(str, false);
    }

    /* JADX INFO: renamed from: f */
    public static ClassId m29852f(String str, boolean z9) {
        String str2;
        if (str == null) {
            m29850a(12);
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
    public static ClassId m29853m(FqName fqName) {
        if (fqName == null) {
            m29850a(0);
        }
        return new ClassId(fqName.m29868e(), fqName.m29870g());
    }

    /* JADX INFO: renamed from: b */
    public FqName m29854b() {
        if (this.f33755a.m29867d()) {
            FqName fqName = this.f33756b;
            if (fqName == null) {
                m29850a(9);
            }
            return fqName;
        }
        return new FqName(this.f33755a.m29865b() + "." + this.f33756b.m29865b());
    }

    /* JADX INFO: renamed from: c */
    public String m29855c() {
        if (this.f33755a.m29867d()) {
            String strM29865b = this.f33756b.m29865b();
            if (strM29865b == null) {
                m29850a(13);
            }
            return strM29865b;
        }
        String str = this.f33755a.m29865b().replace(CoreConstants.DOT, JsonPointer.SEPARATOR) + "/" + this.f33756b.m29865b();
        if (str == null) {
            m29850a(14);
        }
        return str;
    }

    /* JADX INFO: renamed from: d */
    public ClassId m29856d(Name2 name2) {
        if (name2 == null) {
            m29850a(8);
        }
        return new ClassId(m29858h(), this.f33756b.m29866c(name2), this.f33757c);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ClassId.class != obj.getClass()) {
            return false;
        }
        ClassId classId = (ClassId) obj;
        return this.f33755a.equals(classId.f33755a) && this.f33756b.equals(classId.f33756b) && this.f33757c == classId.f33757c;
    }

    /* JADX INFO: renamed from: g */
    public ClassId m29857g() {
        FqName fqNameM29868e = this.f33756b.m29868e();
        if (fqNameM29868e.m29867d()) {
            return null;
        }
        return new ClassId(m29858h(), fqNameM29868e, this.f33757c);
    }

    /* JADX INFO: renamed from: h */
    public FqName m29858h() {
        FqName fqName = this.f33755a;
        if (fqName == null) {
            m29850a(5);
        }
        return fqName;
    }

    public int hashCode() {
        return (((this.f33755a.hashCode() * 31) + this.f33756b.hashCode()) * 31) + Boolean.valueOf(this.f33757c).hashCode();
    }

    /* JADX INFO: renamed from: i */
    public FqName m29859i() {
        FqName fqName = this.f33756b;
        if (fqName == null) {
            m29850a(6);
        }
        return fqName;
    }

    /* JADX INFO: renamed from: j */
    public Name2 m29860j() {
        Name2 name2M29870g = this.f33756b.m29870g();
        if (name2M29870g == null) {
            m29850a(7);
        }
        return name2M29870g;
    }

    /* JADX INFO: renamed from: k */
    public boolean m29861k() {
        return this.f33757c;
    }

    /* JADX INFO: renamed from: l */
    public boolean m29862l() {
        return !this.f33756b.m29868e().m29867d();
    }

    public String toString() {
        if (!this.f33755a.m29867d()) {
            return m29855c();
        }
        return "/" + m29855c();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ClassId(FqName fqName, Name2 name2) {
        this(fqName, FqName.m29864k(name2), false);
        if (fqName == null) {
            m29850a(3);
        }
        if (name2 == null) {
            m29850a(4);
        }
    }
}
