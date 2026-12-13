package p106L6;

import java.util.Comparator;
import p522kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: L6.m */
/* JADX INFO: loaded from: classes3.dex */
public class C0906m implements Comparator {

    /* JADX INFO: renamed from: e */
    public final Function2 f3185e;

    public C0906m(Function2 function2) {
        this.f3185e = function2;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return KDeclarationContainerImpl.m3895C(this.f3185e, obj, obj2);
    }
}
