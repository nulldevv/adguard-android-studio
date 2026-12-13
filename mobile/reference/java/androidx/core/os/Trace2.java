package androidx.core.os;

import android.os.Trace;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.InlineMarker;

/* JADX INFO: renamed from: androidx.core.os.TraceKt, reason: use source file name */
/* JADX INFO: compiled from: Trace.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0087\b¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"T", "", "sectionName", "Lkotlin/Function0;", "block", "trace", "(Ljava/lang/String;Lt7/a;)Ljava/lang/Object;", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Trace2 {
    public static final <T> T trace(String str, InterfaceC10177a<? extends T> interfaceC10177a) {
        Trace.beginSection(str);
        try {
            return interfaceC10177a.invoke();
        } finally {
            InlineMarker.m34259b(1);
            Trace.endSection();
            InlineMarker.m34258a(1);
        }
    }
}
