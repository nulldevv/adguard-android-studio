package androidx.core.os;

import android.os.Trace;
import p016B6.InterfaceC0107a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.InlineMarker;

/* JADX INFO: renamed from: androidx.core.os.TraceKt, reason: use source file name */
/* JADX INFO: compiled from: Trace.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a,\u0010\u0005\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0087\b¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m19802d2 = {"T", "", "sectionName", "Lkotlin/Function0;", "block", "trace", "(Ljava/lang/String;LB6/a;)Ljava/lang/Object;", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Trace2 {
    public static final <T> T trace(String str, InterfaceC0107a<? extends T> interfaceC0107a) {
        Trace.beginSection(str);
        try {
            return interfaceC0107a.invoke();
        } finally {
            InlineMarker.m19852b(1);
            Trace.endSection();
            InlineMarker.m19851a(1);
        }
    }
}
