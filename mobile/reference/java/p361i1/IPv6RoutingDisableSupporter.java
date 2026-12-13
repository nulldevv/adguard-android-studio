package p361i1;

import kotlin.Logger2;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: i1.b, reason: use source file name */
/* JADX INFO: compiled from: IPv6RoutingDisableSupporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Li1/b;", "", "Li1/i;", "kit", "LC3/n;", "log", "Lkotlin/Function1;", "", "Le7/E;", "runCommand", "<init>", "(Li1/i;LC3/n;Lkotlin/jvm/functions/Function1;)V", "", "a", "()Z", "Li1/i;", "b", "LC3/n;", "c", "Lkotlin/jvm/functions/Function1;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class IPv6RoutingDisableSupporter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SupporterKit kit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Logger2 log;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<String, Unit> runCommand;

    /* JADX WARN: Multi-variable type inference failed */
    public IPv6RoutingDisableSupporter(SupporterKit kit, Logger2 log, Function1<? super String, Unit> runCommand) {
        Intrinsics3.m34267g(kit, "kit");
        Intrinsics3.m34267g(log, "log");
        Intrinsics3.m34267g(runCommand, "runCommand");
        this.kit = kit;
        this.log = log;
        this.runCommand = runCommand;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m29727a() {
        this.log.info("Request 'disable IPv6 routing' received");
        String strM33053b = this.kit.m29785d().m33053b();
        if (strM33053b == null) {
            this.log.error("The 'ip6tables' file is not found, can't disable the IPv6 routing");
            return false;
        }
        this.runCommand.invoke(strM33053b + " -N ADGUARD_OUTPUT");
        this.runCommand.invoke(strM33053b + " -I OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(strM33053b + " -A ADGUARD_OUTPUT -j REJECT");
        return true;
    }
}
