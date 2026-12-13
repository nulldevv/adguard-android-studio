package p038D7;

import java.util.Comparator;
import p568kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: D7.m */
/* JADX INFO: loaded from: classes3.dex */
public class C0388m implements Comparator {

    /* JADX INFO: renamed from: e */
    public final Function2 f1297e;

    public C0388m(Function2 function2) {
        this.f1297e = function2;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return KDeclarationContainerImpl.m2052C(this.f1297e, obj, obj2);
    }
}
