package p530x5;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x5.f */
/* JADX INFO: compiled from: CurrentThread.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, m34209d2 = {"Lx5/f;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "", "c", "()J", "b", "platform_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C10605f {

    /* JADX INFO: renamed from: a */
    public static final C10605f f41763a = new C10605f();

    /* JADX INFO: renamed from: a */
    public final String m39885a() {
        String name = Thread.currentThread().getName();
        Intrinsics3.m34266f(name, "getName(...)");
        return name;
    }

    /* JADX INFO: renamed from: b */
    public final String m39886b() {
        return m39885a() + "-" + m39887c();
    }

    /* JADX INFO: renamed from: c */
    public final long m39887c() {
        return Thread.currentThread().getId();
    }
}
