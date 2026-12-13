package p530x5;

import android.os.Build;
import ch.qos.logback.core.joran.action.Action;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x5.o */
/* JADX INFO: compiled from: OsInfo.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\t\u001a\u0004\u0018\u00010\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006¨\u0006\f"}, m34209d2 = {"Lx5/o;", "", "<init>", "()V", "", "b", "()Ljava/lang/String;", Action.NAME_ATTRIBUTE, "a", "architecture", "c", "version", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C10614o {

    /* JADX INFO: renamed from: a */
    public static final C10614o f41793a = new C10614o();

    /* JADX INFO: renamed from: a */
    public final String m39919a() {
        return System.getProperty("os.arch");
    }

    /* JADX INFO: renamed from: b */
    public final String m39920b() {
        return "Android";
    }

    /* JADX INFO: renamed from: c */
    public final String m39921c() {
        String RELEASE = Build.VERSION.RELEASE;
        Intrinsics3.m34266f(RELEASE, "RELEASE");
        return RELEASE;
    }
}
