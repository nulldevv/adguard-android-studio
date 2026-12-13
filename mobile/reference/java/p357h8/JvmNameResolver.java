package p357h8;

import java.util.List;
import java.util.Set;
import p334f7.Sets2;
import p334f7._Collections;
import p346g8.JvmProtoBuf;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: h8.f, reason: use source file name */
/* JADX INFO: compiled from: JvmNameResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmNameResolver extends JvmNameResolverBase {

    /* JADX INFO: renamed from: h */
    public final JvmProtoBuf.e f32846h;

    /* JADX WARN: Illegal instructions before constructor call */
    public JvmNameResolver(JvmProtoBuf.e types, String[] strings) {
        Set setM28202d1;
        Intrinsics3.m34267g(types, "types");
        Intrinsics3.m34267g(strings, "strings");
        List<Integer> listM29289x = types.m29289x();
        if (listM29289x.isEmpty()) {
            setM28202d1 = Sets2.m28321d();
        } else {
            Intrinsics3.m34264d(listM29289x);
            setM28202d1 = _Collections.m28202d1(listM29289x);
        }
        List<JvmProtoBuf.e.c> listM29290y = types.m29290y();
        Intrinsics3.m34266f(listM29290y, "getRecordList(...)");
        super(strings, setM28202d1, JvmNameResolver2.m29620a(listM29290y));
        this.f32846h = types;
    }
}
