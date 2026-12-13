package p260c1;

import p376m6.Unit;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: c1.f, reason: use source file name */
/* JADX INFO: compiled from: IPv6RoutingResetSupporter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"Lc1/f;", "", "Lc1/i;", "kit", "LF2/n;", "log", "Lkotlin/Function1;", "", "Lm6/E;", "runCommand", "<init>", "(Lc1/i;LF2/n;Lkotlin/jvm/functions/Function1;)V", "", "a", "()Z", "Lc1/i;", "b", "LF2/n;", "c", "Lkotlin/jvm/functions/Function1;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class IPv6RoutingResetSupporter {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SupporterKit kit;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Logger2 log;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Function1<String, Unit> runCommand;

    /* JADX WARN: Multi-variable type inference failed */
    public IPv6RoutingResetSupporter(SupporterKit kit, Logger2 log, Function1<? super String, Unit> runCommand) {
        Intrinsics.m19859f(kit, "kit");
        Intrinsics.m19859f(log, "log");
        Intrinsics.m19859f(runCommand, "runCommand");
        this.kit = kit;
        this.log = log;
        this.runCommand = runCommand;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m10164a() {
        this.log.info("Request 'reset system IPv6 routes' received");
        String strM21424b = this.kit.m10197d().m21424b();
        if (strM21424b == null) {
            this.log.error("The 'ip6tables' file is not found, can't reset routes");
            return false;
        }
        String strM21424b2 = this.kit.m10199f().m21424b();
        if (strM21424b2 == null) {
            this.log.error("The 'iproute' file is not found, can't reset routes");
            return false;
        }
        this.runCommand.invoke(strM21424b + " -t mangle -D OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -t mangle -F ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -t mangle -X ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -t nat -D OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -t nat -F ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -t nat -X ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -D OUTPUT -j ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -F ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -X ADGUARD_OUTPUT");
        this.runCommand.invoke(strM21424b + " -t mangle -D PREROUTING -j ADGUARD_PREROUTING");
        this.runCommand.invoke(strM21424b + " -t mangle -F ADGUARD_PREROUTING");
        this.runCommand.invoke(strM21424b + " -t mangle -X ADGUARD_PREROUTING");
        this.runCommand.invoke(strM21424b + " -D INPUT -j ADGUARD_INPUT");
        this.runCommand.invoke(strM21424b + " -F ADGUARD_INPUT");
        this.runCommand.invoke(strM21424b + " -X ADGUARD_INPUT");
        for (int i9 = 0; i9 < 8; i9++) {
            this.runCommand.invoke(strM21424b2 + " -6 rule del prio " + (i9 + 8000) + " from all fwmark " + (i9 + 26) + " lookup 800");
        }
        this.runCommand.invoke(strM21424b2 + " -6 route flush table 800");
        this.log.info("System IPv6 routes have been reset successfully");
        return true;
    }
}
