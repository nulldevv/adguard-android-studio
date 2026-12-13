package p081J;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p238a3.JsonSerializer2;
import p310g0.TimelineTerminal;
import p310g0.TimelineTerminal_N85;
import p310g0.TimelineTerminal_N86;
import p310g0.TimelineTerminal_N87;
import p310g0.TimelineTerminal_N88;
import p310g0.TimelineZipTerminal;
import p386n6.Collections5;
import p386n6._Collections;
import p402p2.Threading;
import p443t3.InterfaceC7168a;
import p453u3.AndroidZipperFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: J.m, reason: use source file name */
/* JADX INFO: compiled from: ImpExTimelineTerminalsProviderImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0016\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"LJ/m;", "LJ/d;", "LJ/n;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lt3/a;", "ufsAdapter", "Lu3/b;", "zipperFactory", "La3/c;", "jsonSerializer", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lt3/a;Lu3/b;La3/c;Lp2/M;)V", "", "Lg0/g;", "a", "Ljava/util/List;", "terminals", "Lg0/b;", "()Lg0/b;", "exportTerminal", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ImpExTimelineTerminalsProviderImpl implements ExportTimelineTerminalProvider, ImportTimelineTerminalsProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<TimelineZipTerminal> terminals;

    public ImpExTimelineTerminalsProviderImpl(Context context, InterfaceC7168a ufsAdapter, AndroidZipperFactory zipperFactory, JsonSerializer2 jsonSerializer, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(ufsAdapter, "ufsAdapter");
        Intrinsics.m19859f(zipperFactory, "zipperFactory");
        Intrinsics.m19859f(jsonSerializer, "jsonSerializer");
        Intrinsics.m19859f(threading, "threading");
        this.terminals = Collections5.m22328p(new TimelineTerminal_N88(context, ufsAdapter, zipperFactory, jsonSerializer, threading), new TimelineTerminal_N87(context, ufsAdapter, zipperFactory, jsonSerializer, threading), new TimelineTerminal_N86(context, ufsAdapter, zipperFactory, jsonSerializer, threading), new TimelineTerminal_N85(context, ufsAdapter, zipperFactory, jsonSerializer, threading));
    }

    @Override // p081J.ExportTimelineTerminalProvider
    /* JADX INFO: renamed from: a */
    public TimelineTerminal mo2875a() {
        return (TimelineTerminal) _Collections.m21925o0(this.terminals);
    }
}
