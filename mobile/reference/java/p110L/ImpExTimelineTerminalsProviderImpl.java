package p110L;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import java.util.List;
import p234X3.JsonSerializer2;
import p334f7.Collections4;
import p334f7._Collections;
import p382k0.TimelineTerminal;
import p382k0.TimelineTerminal_N85;
import p382k0.TimelineTerminal_N86;
import p382k0.TimelineTerminal_N87;
import p382k0.TimelineTerminal_N88;
import p382k0.TimelineZipTerminal;
import p407m3.Threading;
import p452q4.InterfaceC9980a;
import p463r4.AndroidZipperFactory;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: L.n, reason: use source file name */
/* JADX INFO: compiled from: ImpExTimelineTerminalsProviderImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0017\u001a\u0004\u0018\u00010\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00140\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"LL/n;", "LL/e;", "LL/o;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lq4/a;", "ufsAdapter", "Lr4/b;", "zipperFactory", "LX3/c;", "jsonSerializer", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Lq4/a;Lr4/b;LX3/c;Lm3/N;)V", "", "Lk0/g;", "a", "Ljava/util/List;", "terminals", "Lk0/b;", "c", "()Lk0/b;", "exportTerminal", "b", "()Ljava/util/List;", "importTerminals", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ImpExTimelineTerminalsProviderImpl implements ExportTimelineTerminalProvider, ImportTimelineTerminalsProvider {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final List<TimelineZipTerminal> terminals;

    public ImpExTimelineTerminalsProviderImpl(Context context, InterfaceC9980a ufsAdapter, AndroidZipperFactory zipperFactory, JsonSerializer2 jsonSerializer, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(ufsAdapter, "ufsAdapter");
        Intrinsics3.m34267g(zipperFactory, "zipperFactory");
        Intrinsics3.m34267g(jsonSerializer, "jsonSerializer");
        Intrinsics3.m34267g(threading, "threading");
        this.terminals = Collections4.m28627p(new TimelineTerminal_N88(context, ufsAdapter, zipperFactory, jsonSerializer, threading), new TimelineTerminal_N87(context, ufsAdapter, zipperFactory, jsonSerializer, threading), new TimelineTerminal_N86(context, ufsAdapter, zipperFactory, jsonSerializer, threading), new TimelineTerminal_N85(context, ufsAdapter, zipperFactory, jsonSerializer, threading));
    }

    @Override // p110L.ImportTimelineTerminalsProvider
    /* JADX INFO: renamed from: a */
    public TimelineTerminal mo7325a(int i10) {
        return ImportTimelineTerminalsProvider.a.m7327a(this, i10);
    }

    @Override // p110L.ImportTimelineTerminalsProvider
    /* JADX INFO: renamed from: b */
    public List<TimelineTerminal> mo7326b() {
        return this.terminals;
    }

    @Override // p110L.ExportTimelineTerminalProvider
    /* JADX INFO: renamed from: c */
    public TimelineTerminal mo7316c() {
        return (TimelineTerminal) _Collections.m28216n0(this.terminals);
    }
}
