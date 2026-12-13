package p417q7;

import ch.qos.logback.core.joran.action.Action;
import java.util.List;

/* JADX INFO: renamed from: q7.c, reason: use source file name */
/* JADX INFO: compiled from: FqName.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FqName {

    /* JADX INFO: renamed from: c */
    public static final FqName f19896c = new FqName("");

    /* JADX INFO: renamed from: a */
    public final FqNameUnsafe f19897a;

    /* JADX INFO: renamed from: b */
    public transient FqName f19898b;

    public FqName(String str) {
        if (str == null) {
            m23560a(1);
        }
        this.f19897a = new FqNameUnsafe(str, this);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m23560a(int i9) {
        String str;
        int i10;
        switch (i9) {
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
        switch (i9) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 9:
            case 10:
            case 11:
                i10 = 2;
                break;
            case 8:
            default:
                i10 = 3;
                break;
        }
        Object[] objArr = new Object[i10];
        switch (i9) {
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
        switch (i9) {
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
        switch (i9) {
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
        switch (i9) {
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
    public static FqName m23561k(Name2 name2) {
        if (name2 == null) {
            m23560a(14);
        }
        return new FqName(FqNameUnsafe.m23572m(name2));
    }

    /* JADX INFO: renamed from: b */
    public String m23562b() {
        String strM23573b = this.f19897a.m23573b();
        if (strM23573b == null) {
            m23560a(4);
        }
        return strM23573b;
    }

    /* JADX INFO: renamed from: c */
    public FqName m23563c(Name2 name2) {
        if (name2 == null) {
            m23560a(8);
        }
        return new FqName(this.f19897a.m23574c(name2), this);
    }

    /* JADX INFO: renamed from: d */
    public boolean m23564d() {
        return this.f19897a.m23576e();
    }

    /* JADX INFO: renamed from: e */
    public FqName m23565e() {
        FqName fqName = this.f19898b;
        if (fqName != null) {
            if (fqName == null) {
                m23560a(6);
            }
            return fqName;
        }
        if (m23564d()) {
            throw new IllegalStateException("root");
        }
        FqName fqName2 = new FqName(this.f19897a.m23578g());
        this.f19898b = fqName2;
        return fqName2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FqName) && this.f19897a.equals(((FqName) obj).f19897a);
    }

    /* JADX INFO: renamed from: f */
    public List<Name2> m23566f() {
        List<Name2> listM23579h = this.f19897a.m23579h();
        if (listM23579h == null) {
            m23560a(11);
        }
        return listM23579h;
    }

    /* JADX INFO: renamed from: g */
    public Name2 m23567g() {
        Name2 name2M23580i = this.f19897a.m23580i();
        if (name2M23580i == null) {
            m23560a(9);
        }
        return name2M23580i;
    }

    /* JADX INFO: renamed from: h */
    public Name2 m23568h() {
        Name2 name2M23581j = this.f19897a.m23581j();
        if (name2M23581j == null) {
            m23560a(10);
        }
        return name2M23581j;
    }

    public int hashCode() {
        return this.f19897a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean m23569i(Name2 name2) {
        if (name2 == null) {
            m23560a(12);
        }
        return this.f19897a.m23582k(name2);
    }

    /* JADX INFO: renamed from: j */
    public FqNameUnsafe m23570j() {
        FqNameUnsafe fqNameUnsafe = this.f19897a;
        if (fqNameUnsafe == null) {
            m23560a(5);
        }
        return fqNameUnsafe;
    }

    public String toString() {
        return this.f19897a.toString();
    }

    public FqName(FqNameUnsafe fqNameUnsafe) {
        if (fqNameUnsafe == null) {
            m23560a(2);
        }
        this.f19897a = fqNameUnsafe;
    }

    public FqName(FqNameUnsafe fqNameUnsafe, FqName fqName) {
        if (fqNameUnsafe == null) {
            m23560a(3);
        }
        this.f19897a = fqNameUnsafe;
        this.f19898b = fqName;
    }
}
