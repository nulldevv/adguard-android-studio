package ch.qos.logback.core.rolling.helper;

class TimeBasedArchiveRemover$ArchiveRemoverRunnable implements Runnable {
    java.util.Date now;
    final ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover this$0;

    public TimeBasedArchiveRemover$ArchiveRemoverRunnable(ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover timeBasedArchiveRemover, java.util.Date date) {
        this.this$0 = timeBasedArchiveRemover;
        this.now = date;
    }

    public void run() {
        ch.qos.logback.core.rolling.helper.TimeBasedArchiveRemover timeBasedArchiveRemover = this.this$0;
        java.util.Date date = this.now;
        timeBasedArchiveRemover.clean(date);
    }
}
