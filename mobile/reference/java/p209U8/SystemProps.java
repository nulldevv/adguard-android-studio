package p209U8;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.H, reason: use source file name */
/* JADX INFO: compiled from: SystemProps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\u001a\u0019\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u001a\u0010\b\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007¨\u0006\t"}, m34209d2 = {"", "propertyName", "b", "(Ljava/lang/String;)Ljava/lang/String;", "", "a", "I", "()I", "AVAILABLE_PROCESSORS", "kotlinx-coroutines-core"}, m34210k = 5, m34211mv = {1, 8, 0}, m34214xs = "kotlinx/coroutines/internal/SystemPropsKt")
public final /* synthetic */ class SystemProps {

    /* JADX INFO: renamed from: a */
    public static final int f10487a = Runtime.getRuntime().availableProcessors();

    /* JADX INFO: renamed from: a */
    public static final int m11904a() {
        return f10487a;
    }

    /* JADX INFO: renamed from: b */
    public static final String m11905b(String str) {
        try {
            return System.getProperty(str);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
