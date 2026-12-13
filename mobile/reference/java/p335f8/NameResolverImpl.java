package p335f8;

import com.fasterxml.jackson.core.JsonPointer;
import java.util.LinkedList;
import java.util.List;
import p313d8.C7971o;
import p313d8.C7972p;
import p323e7.Tuples2;
import p334f7._Collections;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: f8.d, reason: use source file name */
/* JADX INFO: compiled from: NameResolverImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NameResolverImpl implements NameResolver {

    /* JADX INFO: renamed from: a */
    public final C7972p f31991a;

    /* JADX INFO: renamed from: b */
    public final C7971o f31992b;

    /* JADX INFO: renamed from: f8.d$a */
    /* JADX INFO: compiled from: NameResolverImpl.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f31993a;

        static {
            int[] iArr = new int[C7971o.c.EnumC11560c.values().length];
            try {
                iArr[C7971o.c.EnumC11560c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C7971o.c.EnumC11560c.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C7971o.c.EnumC11560c.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f31993a = iArr;
        }
    }

    public NameResolverImpl(C7972p strings, C7971o qualifiedNames) {
        Intrinsics3.m34267g(strings, "strings");
        Intrinsics3.m34267g(qualifiedNames, "qualifiedNames");
        this.f31991a = strings;
        this.f31992b = qualifiedNames;
    }

    @Override // p335f8.NameResolver
    /* JADX INFO: renamed from: a */
    public String mo28682a(int i10) {
        Tuples2<List<String>, List<String>, Boolean> tuples2M28684c = m28684c(i10);
        List<String> listM27674a = tuples2M28684c.m27674a();
        String strM28223u0 = _Collections.m28223u0(tuples2M28684c.m27675b(), ".", null, null, 0, null, null, 62, null);
        if (listM27674a.isEmpty()) {
            return strM28223u0;
        }
        return _Collections.m28223u0(listM27674a, "/", null, null, 0, null, null, 62, null) + JsonPointer.SEPARATOR + strM28223u0;
    }

    @Override // p335f8.NameResolver
    /* JADX INFO: renamed from: b */
    public boolean mo28683b(int i10) {
        return m28684c(i10).m27679f().booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public final Tuples2<List<String>, List<String>, Boolean> m28684c(int i10) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z9 = false;
        while (i10 != -1) {
            C7971o.c cVarM27114v = this.f31992b.m27114v(i10);
            String strM27165v = this.f31991a.m27165v(cVarM27114v.m27142z());
            C7971o.c.EnumC11560c enumC11560cM27140x = cVarM27114v.m27140x();
            Intrinsics3.m34264d(enumC11560cM27140x);
            int i11 = a.f31993a[enumC11560cM27140x.ordinal()];
            if (i11 == 1) {
                linkedList2.addFirst(strM27165v);
            } else if (i11 == 2) {
                linkedList.addFirst(strM27165v);
            } else if (i11 == 3) {
                linkedList2.addFirst(strM27165v);
                z9 = true;
            }
            i10 = cVarM27114v.m27141y();
        }
        return new Tuples2<>(linkedList, linkedList2, Boolean.valueOf(z9));
    }

    @Override // p335f8.NameResolver
    public String getString(int i10) {
        String strM27165v = this.f31991a.m27165v(i10);
        Intrinsics3.m34266f(strM27165v, "getString(...)");
        return strM27165v;
    }
}
