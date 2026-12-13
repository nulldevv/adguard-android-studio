package p111M2;

import p052F6.Random;
import p197V7.CharJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M2.x, reason: use source file name */
/* JADX INFO: compiled from: EventsSyntheticIdGenerator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"LM2/x;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class EventsSyntheticIdGenerator {

    /* JADX INFO: renamed from: a */
    public static final EventsSyntheticIdGenerator f3361a = new EventsSyntheticIdGenerator();

    /* JADX INFO: renamed from: a */
    public final String m4075a() {
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < 8; i9++) {
            String string = Integer.toString(Random.INSTANCE.mo1653e(1, 15), CharJVM.m6993a(16));
            Intrinsics.m19858e(string, "toString(...)");
            sb.append(string);
        }
        String string2 = sb.toString();
        Intrinsics.m19858e(string2, "toString(...)");
        return string2;
    }
}
