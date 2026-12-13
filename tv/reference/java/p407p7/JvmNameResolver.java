package p407p7;

import java.util.List;
import java.util.Set;
import p386n6.Sets2;
import p386n6._Collections;
import p397o7.JvmProtoBuf;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p7.f, reason: use source file name */
/* JADX INFO: compiled from: JvmNameResolver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class JvmNameResolver extends JvmNameResolverBase {

    /* JADX INFO: renamed from: h */
    public final JvmProtoBuf.e f19517h;

    /* JADX WARN: Illegal instructions before constructor call */
    public JvmNameResolver(JvmProtoBuf.e types, String[] strings) {
        Set setM21910d1;
        Intrinsics.m19859f(types, "types");
        Intrinsics.m19859f(strings, "strings");
        List<Integer> listM22833x = types.m22833x();
        if (listM22833x.isEmpty()) {
            setM21910d1 = Sets2.m22029d();
        } else {
            Intrinsics.m19856c(listM22833x);
            setM21910d1 = _Collections.m21910d1(listM22833x);
        }
        List<JvmProtoBuf.e.c> listM22834y = types.m22834y();
        Intrinsics.m19858e(listM22834y, "getRecordList(...)");
        super(strings, setM21910d1, JvmNameResolver2.m23220a(listM22834y));
        this.f19517h = types;
    }
}
