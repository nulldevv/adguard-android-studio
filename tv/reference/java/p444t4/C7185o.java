package p444t4;

import android.os.Build;
import ch.qos.logback.core.joran.action.Action;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t4.o */
/* JADX INFO: compiled from: OsInfo.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\t\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006¨\u0006\f"}, m19802d2 = {"Lt4/o;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", Action.NAME_ATTRIBUTE, "a", "architecture", "c", "version", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C7185o {

    /* JADX INFO: renamed from: a */
    public static final C7185o f20788a = new C7185o();

    /* JADX INFO: renamed from: a */
    public final String m24728a() {
        return System.getProperty("os.arch");
    }

    /* JADX INFO: renamed from: b */
    public final String m24729b() {
        return "Android";
    }

    /* JADX INFO: renamed from: c */
    public final String m24730c() {
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics.m19858e(RELEASE, "RELEASE");
        return RELEASE;
    }
}
