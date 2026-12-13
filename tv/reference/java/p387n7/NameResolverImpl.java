package p387n7;

import com.fasterxml.jackson.core.JsonPointer;
import java.util.LinkedList;
import java.util.List;
import p367l7.C6541o;
import p367l7.C6542p;
import p376m6.Tuples2;
import p386n6._Collections;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n7.d, reason: use source file name */
/* JADX INFO: compiled from: NameResolverImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class NameResolverImpl implements NameResolver {

    /* JADX INFO: renamed from: a */
    public final C6542p f18881a;

    /* JADX INFO: renamed from: b */
    public final C6541o f18882b;

    /* JADX INFO: renamed from: n7.d$a */
    /* JADX INFO: compiled from: NameResolverImpl.kt */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18883a;

        static {
            int[] iArr = new int[C6541o.c.EnumC7826c.values().length];
            try {
                iArr[C6541o.c.EnumC7826c.CLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C6541o.c.EnumC7826c.PACKAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C6541o.c.EnumC7826c.LOCAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f18883a = iArr;
        }
    }

    public NameResolverImpl(C6542p strings, C6541o qualifiedNames) {
        Intrinsics.m19859f(strings, "strings");
        Intrinsics.m19859f(qualifiedNames, "qualifiedNames");
        this.f18881a = strings;
        this.f18882b = qualifiedNames;
    }

    @Override // p387n7.NameResolver
    /* JADX INFO: renamed from: a */
    public String mo22383a(int i9) {
        Tuples2<List<String>, List<String>, Boolean> tuples2M22385c = m22385c(i9);
        List<String> listM21618a = tuples2M22385c.m21618a();
        String strM21932v0 = _Collections.m21932v0(tuples2M22385c.m21619b(), ".", null, null, 0, null, null, 62, null);
        if (listM21618a.isEmpty()) {
            return strM21932v0;
        }
        return _Collections.m21932v0(listM21618a, "/", null, null, 0, null, null, 62, null) + JsonPointer.SEPARATOR + strM21932v0;
    }

    @Override // p387n7.NameResolver
    /* JADX INFO: renamed from: b */
    public boolean mo22384b(int i9) {
        return m22385c(i9).m21623f().booleanValue();
    }

    /* JADX INFO: renamed from: c */
    public final Tuples2<List<String>, List<String>, Boolean> m22385c(int i9) {
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        boolean z9 = false;
        while (i9 != -1) {
            C6541o.c cVarM20727v = this.f18882b.m20727v(i9);
            String strM20778v = this.f18881a.m20778v(cVarM20727v.m20755z());
            C6541o.c.EnumC7826c enumC7826cM20753x = cVarM20727v.m20753x();
            Intrinsics.m19856c(enumC7826cM20753x);
            int i10 = a.f18883a[enumC7826cM20753x.ordinal()];
            if (i10 == 1) {
                linkedList2.addFirst(strM20778v);
            } else if (i10 == 2) {
                linkedList.addFirst(strM20778v);
            } else if (i10 == 3) {
                linkedList2.addFirst(strM20778v);
                z9 = true;
            }
            i9 = cVarM20727v.m20754y();
        }
        return new Tuples2<>(linkedList, linkedList2, Boolean.valueOf(z9));
    }

    @Override // p387n7.NameResolver
    public String getString(int i9) {
        String strM20778v = this.f18881a.m20778v(i9);
        Intrinsics.m19858e(strM20778v, "getString(...)");
        return strM20778v;
    }
}
