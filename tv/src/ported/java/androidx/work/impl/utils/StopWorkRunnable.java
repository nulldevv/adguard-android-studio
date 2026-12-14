package androidx.work.impl.utils;

/** StopWorkRunnable.kt */
public final class StopWorkRunnable implements Runnable {
    private final androidx.work.impl.Processor processor;
    private final int reason;
    private final boolean stopInForeground;
    private final androidx.work.impl.StartStopToken token;

    public StopWorkRunnable(androidx.work.impl.Processor processor, androidx.work.impl.StartStopToken token, boolean flag) {
        this(processor, token, flag, -512);
        kotlin.jvm.internal.p.f((Object) processor, "processor");
        kotlin.jvm.internal.p.f((Object) token, "token");
    }

    public StopWorkRunnable(androidx.work.impl.Processor processor, androidx.work.impl.StartStopToken token, boolean flag, int value) {
        kotlin.jvm.internal.p.f((Object) processor, "processor");
        kotlin.jvm.internal.p.f((Object) token, "token");
        this.processor = processor;
        this.token = token;
        this.stopInForeground = flag;
        this.reason = value;
    }

    public void run() {
        boolean flag = this.stopInForeground;
        if (!flag) {
            androidx.work.impl.Processor processor2 = this.processor;
            androidx.work.impl.StartStopToken startStopToken = this.token;
            int value = this.reason;
            boolean flag2 = processor2.stopWork(startStopToken, value);
            androidx.work.Logger logger = androidx.work.Logger.get();
            String text = androidx.work.Logger.tagWithPrefix("StopWorkRunnable");
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("StopWorkRunnable for ");
            androidx.work.impl.StartStopToken startStopToken2 = this.token;
            androidx.work.impl.model.WorkGenerationalId workGenerationalId = startStopToken2.getId();
            String text2 = workGenerationalId.getWorkSpecId();
            stringBuilder.append(text2);
            stringBuilder.append("; Processor.stopWork = ");
            stringBuilder.append(flag2);
            String text3 = stringBuilder.toString();
            logger.debug(text, text3);
            return;
        }
        androidx.work.impl.Processor processor3 = this.processor;
        androidx.work.impl.StartStopToken startStopToken3 = this.token;
        int value2 = this.reason;
        boolean flag3 = processor3.stopForegroundWork(startStopToken3, value2);
        androidx.work.Logger logger2 = androidx.work.Logger.get();
        String text4 = androidx.work.Logger.tagWithPrefix("StopWorkRunnable");
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("StopWorkRunnable for ");
        androidx.work.impl.StartStopToken startStopToken4 = this.token;
        androidx.work.impl.model.WorkGenerationalId workGenerationalId2 = startStopToken4.getId();
        String text5 = workGenerationalId2.getWorkSpecId();
        stringBuilder2.append(text5);
        stringBuilder2.append("; Processor.stopWork = ");
        stringBuilder2.append(flag3);
        String text6 = stringBuilder2.toString();
        logger2.debug(text4, text6);
    }
}
