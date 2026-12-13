package p094J3;

import p139N8.CharJVM;
import p532x7.Random3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J3.y, reason: use source file name */
/* JADX INFO: compiled from: EventsSyntheticIdGenerator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"LJ3/y;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class EventsSyntheticIdGenerator {

    /* JADX INFO: renamed from: a */
    public static final EventsSyntheticIdGenerator f5801a = new EventsSyntheticIdGenerator();

    /* JADX INFO: renamed from: a */
    public final String m6827a() {
        StringBuilder sb = new StringBuilder();
        for (int i10 = 0; i10 < 8; i10++) {
            String string = Integer.toString(Random3.INSTANCE.mo40003e(1, 15), CharJVM.m8842a(16));
            Intrinsics3.m34266f(string, "toString(...)");
            sb.append(string);
        }
        String string2 = sb.toString();
        Intrinsics3.m34266f(string2, "toString(...)");
        return string2;
    }
}
