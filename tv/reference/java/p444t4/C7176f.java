package p444t4;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t4.f */
/* JADX INFO: compiled from: CurrentThread.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, m19802d2 = {"Lt4/f;", "", "<init>", "()V", "", "a", "()Ljava/lang/String;", "", "c", "()J", "b", "platform_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C7176f {

    /* JADX INFO: renamed from: a */
    public static final C7176f f20769a = new C7176f();

    /* JADX INFO: renamed from: a */
    public final String m24709a() {
        String name = Thread.currentThread().getName();
        Intrinsics.m19858e(name, "getName(...)");
        return name;
    }

    /* JADX INFO: renamed from: b */
    public final String m24710b() {
        return m24709a() + "-" + m24711c();
    }

    /* JADX INFO: renamed from: c */
    public final long m24711c() {
        return Thread.currentThread().getId();
    }
}
