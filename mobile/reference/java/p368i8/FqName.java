package p368i8;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;

/* JADX INFO: renamed from: i8.c, reason: use source file name */
/* JADX INFO: compiled from: FqName.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FqName {

    /* JADX INFO: renamed from: c */
    public static final FqName f33758c = new FqName("");

    /* JADX INFO: renamed from: a */
    public final FqNameUnsafe f33759a;

    /* JADX INFO: renamed from: b */
    public transient FqName f33760b;

    public FqName(String str) {
        if (str == null) {
            m29863a(1);
        }
        this.f33759a = new FqNameUnsafe(str, this);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m29863a(int i10) {
        String str;
        int i11;
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 8:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i11 = 2;
                break;
            case 8:
            default:
                i11 = 3;
                break;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[0] = "fqName";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 8:
                objArr[0] = Action.NAME_ATTRIBUTE;
                break;
            case 12:
                objArr[0] = "segment";
                break;
            case 13:
                objArr[0] = "other";
                break;
            case 14:
                objArr[0] = "shortName";
                break;
            default:
                objArr[0] = "names";
                break;
        }
        switch (i10) {
            case 4:
                objArr[1] = "asString";
                break;
            case 5:
                objArr[1] = "toUnsafe";
                break;
            case 6:
            case 7:
                objArr[1] = "parent";
                break;
            case 8:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/name/FqName";
                break;
            case 9:
                objArr[1] = "shortName";
                break;
            case 10:
                objArr[1] = "shortNameOrSpecial";
                break;
            case 11:
                objArr[1] = "pathSegments";
                break;
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
                objArr[2] = "<init>";
                break;
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                break;
            case 8:
                objArr[2] = "child";
                break;
            case 12:
            case 13:
                objArr[2] = "startsWith";
                break;
            case 14:
                objArr[2] = "topLevel";
                break;
            default:
                objArr[2] = "fromSegments";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i10) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                throw new IllegalStateException(str2);
            case 8:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    /* JADX INFO: renamed from: k */
    public static FqName m29864k(Name2 name2) {
        if (name2 == null) {
            m29863a(14);
        }
        return new FqName(FqNameUnsafe.m29875m(name2));
    }

    /* JADX INFO: renamed from: b */
    public String m29865b() {
        String strM29876b = this.f33759a.m29876b();
        if (strM29876b == null) {
            m29863a(4);
        }
        return strM29876b;
    }

    /* JADX INFO: renamed from: c */
    public FqName m29866c(Name2 name2) {
        if (name2 == null) {
            m29863a(8);
        }
        return new FqName(this.f33759a.m29877c(name2), this);
    }

    /* JADX INFO: renamed from: d */
    public boolean m29867d() {
        return this.f33759a.m29879e();
    }

    /* JADX INFO: renamed from: e */
    public FqName m29868e() {
        FqName fqName = this.f33760b;
        if (fqName != null) {
            if (fqName == null) {
                m29863a(6);
            }
            return fqName;
        }
        if (m29867d()) {
            throw new IllegalStateException("root");
        }
        FqName fqName2 = new FqName(this.f33759a.m29881g());
        this.f33760b = fqName2;
        return fqName2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FqName) && this.f33759a.equals(((FqName) obj).f33759a);
    }

    /* JADX INFO: renamed from: f */
    public List<Name2> m29869f() {
        List<Name2> listM29882h = this.f33759a.m29882h();
        if (listM29882h == null) {
            m29863a(11);
        }
        return listM29882h;
    }

    /* JADX INFO: renamed from: g */
    public Name2 m29870g() {
        Name2 name2M29883i = this.f33759a.m29883i();
        if (name2M29883i == null) {
            m29863a(9);
        }
        return name2M29883i;
    }

    /* JADX INFO: renamed from: h */
    public Name2 m29871h() {
        Name2 name2M29884j = this.f33759a.m29884j();
        if (name2M29884j == null) {
            m29863a(10);
        }
        return name2M29884j;
    }

    public int hashCode() {
        return this.f33759a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean m29872i(Name2 name2) {
        if (name2 == null) {
            m29863a(12);
        }
        return this.f33759a.m29885k(name2);
    }

    /* JADX INFO: renamed from: j */
    public FqNameUnsafe m29873j() {
        FqNameUnsafe fqNameUnsafe = this.f33759a;
        if (fqNameUnsafe == null) {
            m29863a(5);
        }
        return fqNameUnsafe;
    }

    public String toString() {
        return this.f33759a.toString();
    }

    public FqName(FqNameUnsafe fqNameUnsafe) {
        if (fqNameUnsafe == null) {
            m29863a(2);
        }
        this.f33759a = fqNameUnsafe;
    }

    public FqName(FqNameUnsafe fqNameUnsafe, FqName fqName) {
        if (fqNameUnsafe == null) {
            m29863a(3);
        }
        this.f33759a = fqNameUnsafe;
        this.f33760b = fqName;
    }
}
