package ch.qos.logback.classic.android;

import android.util.Log;
import ch.qos.logback.classic.PatternLayout;
import ch.qos.logback.classic.encoder.PatternLayoutEncoder;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.Layout;
import ch.qos.logback.core.UnsynchronizedAppenderBase;
import io.sentry.android.core.w0;

public class LogcatAppender extends UnsynchronizedAppenderBase {
    private static final int MAX_TAG_LENGTH = 23;
    private boolean checkLoggable;
    private PatternLayoutEncoder encoder = null;
    private PatternLayoutEncoder tagEncoder = null;

    public LogcatAppender() {
        this.checkLoggable = false;
    }

    public void append(ILoggingEvent iLoggingEvent) {
        if (this.isStarted()) {
            String tag = this.getTag(iLoggingEvent);
            int level = iLoggingEvent.getLevel().levelInt;
            if (level != Integer.MIN_VALUE && level != 5000) {
                if (level != 10000) {
                    if (level != 20000) {
                        if (level != 30000) {
                            if (level == 40000 && (!this.checkLoggable || Log.isLoggable(tag, 6))) {
                                w0.d(tag, this.encoder.getLayout().doLayout(iLoggingEvent));
                            }
                        } else if (!this.checkLoggable || Log.isLoggable(tag, 5)) {
                            w0.f(tag, this.encoder.getLayout().doLayout(iLoggingEvent));
                        }
                    } else if (!this.checkLoggable || Log.isLoggable(tag, 4)) {
                        Log.i(tag, this.encoder.getLayout().doLayout(iLoggingEvent));
                    }
                } else if (!this.checkLoggable || Log.isLoggable(tag, 3)) {
                    Log.d(tag, this.encoder.getLayout().doLayout(iLoggingEvent));
                }
            } else if (!this.checkLoggable || Log.isLoggable(tag, 2)) {
                Log.v(tag, this.encoder.getLayout().doLayout(iLoggingEvent));
            }
        }
    }

    public void append(Object value) {
        this.append((ILoggingEvent)value);
    }

    public boolean getCheckLoggable() {
        return this.checkLoggable;
    }

    public PatternLayoutEncoder getEncoder() {
        return this.encoder;
    }

    public String getTag(ILoggingEvent iLoggingEvent) {
        PatternLayoutEncoder tagEncoder = this.tagEncoder;
        String layout;
        if (tagEncoder != null) {
            layout = tagEncoder.getLayout().doLayout(iLoggingEvent);
        } else {
            layout = iLoggingEvent.getLoggerName();
        }

        String text = layout;
        if (this.checkLoggable) {
            text = layout;
            if (layout.length() > 23) {
                StringBuilder builder = new StringBuilder();
                builder.append(layout.substring(0, 22));
                builder.append("*");
                text = builder.toString();
            }
        }

        return text;
    }

    public PatternLayoutEncoder getTagEncoder() {
        return this.tagEncoder;
    }

    public void setCheckLoggable(boolean checkLoggable) {
        this.checkLoggable = checkLoggable;
    }

    public void setEncoder(PatternLayoutEncoder encoder) {
        this.encoder = encoder;
    }

    public void setTagEncoder(PatternLayoutEncoder tagEncoder) {
        this.tagEncoder = tagEncoder;
    }

    public void start() {
        String text;
        StringBuilder builder;
        PatternLayoutEncoder encoder = this.encoder;
        label26:
        if (encoder != null && encoder.getLayout() != null) {
            PatternLayoutEncoder tagEncoder = this.tagEncoder;
            if (tagEncoder != null) {
                Layout layout = tagEncoder.getLayout();
                if (layout == null) {
                    builder = new StringBuilder();
                    text = "No tag layout set for the appender named [";
                    break label26;
                }

                if (layout instanceof PatternLayout) {
                    String pattern = this.tagEncoder.getPattern();
                    if (!pattern.contains("%nopex")) {
                        this.tagEncoder.stop();
                        PatternLayoutEncoder tagEncoder2 = this.tagEncoder;
                        StringBuilder builder2 = new StringBuilder();
                        builder2.append(pattern);
                        builder2.append("%nopex");
                        tagEncoder2.setPattern(builder2.toString());
                        this.tagEncoder.start();
                    }

                    ((PatternLayout)layout).setPostCompileProcessor(null);
                }
            }

            super.start();
            return;
        } else {
            builder = new StringBuilder();
            text = "No layout set for the appender named [";
        }

        builder.append(text);
        builder.append(super.name);
        builder.append("].");
        this.addError(builder.toString());
    }
}
