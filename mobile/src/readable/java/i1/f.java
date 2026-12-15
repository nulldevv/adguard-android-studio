package i1;

import C3.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;

/** IPv6RoutingResetSupporter.kt */
@kotlin.Metadata(
    d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006\u00a2\u0006\u0004\b\n\u0010\u000bJ\r\u0010\r\u001a\u00020\f\u00a2\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0012\u0010\u0013\u00a8\u0006\u0014"},
    d2 = {"Li1/f;", "", "Li1/i;", "kit", "LC3/n;", "log", "Lkotlin/Function1;", "", "Le7/E;", "runCommand", "<init>", "(Li1/i;LC3/n;Lkotlin/jvm/functions/Function1;)V", "", "a", "()Z", "Li1/i;", "log", "LC3/n;", "runCommand", "Lkotlin/jvm/functions/Function1;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class f {
    public final i a;
    public final n log;
    public final Function1 runCommand;

    public f(i kit, n log, Function1 runCommand) {
        p.g(kit, "kit");
        p.g(log, "log");
        p.g(runCommand, "runCommand");
        this.a = kit;
        this.log = log;
        this.runCommand = runCommand;
    }

    public final boolean a() {
        this.log.info("Request 'reset system IPv6 routes' received");
        String text = (String)this.a.d().b();
        int number = 0;
        if (text == null) {
            this.log.error("The 'ip6tables' file is not found, can't reset routes");
            return false;
        } else {
            String text2 = (String)this.a.f().b();
            if (text2 == null) {
                this.log.error("The 'iproute' file is not found, can't reset routes");
                return false;
            } else {
                Function1 runCommand = this.runCommand;
                StringBuilder builder = new StringBuilder();
                builder.append(text);
                builder.append(" -t mangle -D OUTPUT -j ADGUARD_OUTPUT");
                runCommand.invoke(builder.toString());
                Function1 runCommand2 = this.runCommand;
                StringBuilder builder2 = new StringBuilder();
                builder2.append(text);
                builder2.append(" -t mangle -F ADGUARD_OUTPUT");
                runCommand2.invoke(builder2.toString());
                Function1 runCommand3 = this.runCommand;
                StringBuilder builder3 = new StringBuilder();
                builder3.append(text);
                builder3.append(" -t mangle -X ADGUARD_OUTPUT");
                runCommand3.invoke(builder3.toString());
                runCommand = this.runCommand;
                builder = new StringBuilder();
                builder.append(text);
                builder.append(" -t nat -D OUTPUT -j ADGUARD_OUTPUT");
                runCommand.invoke(builder.toString());
                runCommand = this.runCommand;
                builder = new StringBuilder();
                builder.append(text);
                builder.append(" -t nat -F ADGUARD_OUTPUT");
                runCommand.invoke(builder.toString());
                Function1 runCommand4 = this.runCommand;
                StringBuilder builder4 = new StringBuilder();
                builder4.append(text);
                builder4.append(" -t nat -X ADGUARD_OUTPUT");
                runCommand4.invoke(builder4.toString());
                Function1 runCommand5 = this.runCommand;
                StringBuilder builder5 = new StringBuilder();
                builder5.append(text);
                builder5.append(" -D OUTPUT -j ADGUARD_OUTPUT");
                runCommand5.invoke(builder5.toString());
                Function1 runCommand6 = this.runCommand;
                StringBuilder builder6 = new StringBuilder();
                builder6.append(text);
                builder6.append(" -F ADGUARD_OUTPUT");
                runCommand6.invoke(builder6.toString());
                runCommand = this.runCommand;
                builder = new StringBuilder();
                builder.append(text);
                builder.append(" -X ADGUARD_OUTPUT");
                runCommand.invoke(builder.toString());
                Function1 runCommand7 = this.runCommand;
                StringBuilder builder7 = new StringBuilder();
                builder7.append(text);
                builder7.append(" -t mangle -D PREROUTING -j ADGUARD_PREROUTING");
                runCommand7.invoke(builder7.toString());
                Function1 runCommand8 = this.runCommand;
                StringBuilder builder8 = new StringBuilder();
                builder8.append(text);
                builder8.append(" -t mangle -F ADGUARD_PREROUTING");
                runCommand8.invoke(builder8.toString());
                runCommand = this.runCommand;
                builder = new StringBuilder();
                builder.append(text);
                builder.append(" -t mangle -X ADGUARD_PREROUTING");
                runCommand.invoke(builder.toString());
                runCommand = this.runCommand;
                builder = new StringBuilder();
                builder.append(text);
                builder.append(" -D INPUT -j ADGUARD_INPUT");
                runCommand.invoke(builder.toString());
                runCommand = this.runCommand;
                builder = new StringBuilder();
                builder.append(text);
                builder.append(" -F ADGUARD_INPUT");
                runCommand.invoke(builder.toString());
                runCommand = this.runCommand;
                builder = new StringBuilder();
                builder.append(text);
                builder.append(" -X ADGUARD_INPUT");
                runCommand.invoke(builder.toString());

                while (number < 8) {
                    Function1 runCommand9 = this.runCommand;
                    StringBuilder builder9 = new StringBuilder();
                    builder9.append(text2);
                    builder9.append(" -6 rule del prio ");
                    builder9.append(number + 8000);
                    builder9.append(" from all fwmark ");
                    builder9.append(number + 26);
                    builder9.append(" lookup 800");
                    runCommand9.invoke(builder9.toString());
                    number++;
                }

                runCommand = this.runCommand;
                StringBuilder builder10 = new StringBuilder();
                builder10.append(text2);
                builder10.append(" -6 route flush table 800");
                runCommand.invoke(builder10.toString());
                this.log.info("System IPv6 routes have been reset successfully");
                return true;
            }
        }
    }
}
