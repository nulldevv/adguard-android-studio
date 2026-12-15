package ch.qos.logback.classic.spi;

import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.LoggerContext;
import ch.qos.logback.classic.util.LogbackMDCAdapter;
import java.io.ObjectOutputStream;
import java.util.Collections;
import java.util.Map;
import o9.f;
import q9.e;
import s9.a;

public class LoggingEvent implements ILoggingEvent {
    private transient Object[] argumentArray;
    private StackTraceElement[] callerDataArray;
    transient String formattedMessage;
    transient String fqnOfLoggerClass;
    private transient Level level;
    private LoggerContext loggerContext;
    private LoggerContextVO loggerContextVO;
    private String loggerName;
    private f marker;
    private Map mdcPropertyMap;
    private String message;
    private String threadName;
    private ThrowableProxy throwableProxy;
    private long timeStamp;

    public LoggingEvent() {
    }

    public LoggingEvent(String fqnOfLoggerClass, Logger logger, Level level, String message, Throwable error, Object[] argumentArray) {
        this.fqnOfLoggerClass = fqnOfLoggerClass;
        this.loggerName = logger.getName();
        LoggerContext loggerContext = logger.getLoggerContext();
        this.loggerContext = loggerContext;
        this.loggerContextVO = loggerContext.getLoggerContextRemoteView();
        this.level = level;
        this.message = message;
        this.argumentArray = argumentArray;
        Throwable error2 = error;
        if (error == null) {
            error2 = this.extractThrowableAnRearrangeArguments(argumentArray);
        }

        if (error2 != null) {
            this.throwableProxy = new ThrowableProxy(error2);
            if (logger.getLoggerContext().isPackagingDataEnabled()) {
                this.throwableProxy.calculatePackagingData();
            }
        }

        this.timeStamp = System.currentTimeMillis();
    }

    private Throwable extractThrowableAnRearrangeArguments(Object[] items) {
        Throwable error = EventArgUtil.extractThrowable(items);
        if (EventArgUtil.successfulExtraction(error)) {
            this.argumentArray = EventArgUtil.trimmedCopy(items);
        }

        return error;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) {
        StringBuilder builder = new StringBuilder();
        builder.append(this.getClass());
        builder.append(" does not support serialization. Use LoggerEventVO instance instead. See also LoggerEventVO.build method.");
        throw new UnsupportedOperationException(builder.toString());
    }

    public Object[] getArgumentArray() {
        return this.argumentArray;
    }

    public StackTraceElement[] getCallerData() {
        if (this.callerDataArray == null) {
            this.callerDataArray = CallerData.extract(
                new Throwable(), this.fqnOfLoggerClass, this.loggerContext.getMaxCallerDataDepth(), this.loggerContext.getFrameworkPackages()
            );
        }

        return this.callerDataArray;
    }

    public long getContextBirthTime() {
        return this.loggerContextVO.getBirthTime();
    }

    public String getFormattedMessage() {
        String formattedMessage = this.formattedMessage;
        if (formattedMessage != null) {
            return formattedMessage;
        } else {
            Object[] argumentArray = this.argumentArray;
            if (argumentArray != null) {
                formattedMessage = e.a(this.message, argumentArray).a();
            } else {
                formattedMessage = this.message;
            }

            this.formattedMessage = formattedMessage;
            return this.formattedMessage;
        }
    }

    public Level getLevel() {
        return this.level;
    }

    public LoggerContextVO getLoggerContextVO() {
        return this.loggerContextVO;
    }

    public String getLoggerName() {
        return this.loggerName;
    }

    public Map getMDCPropertyMap() {
        if (this.mdcPropertyMap == null) {
            a value = o9.e.c();
            Map copyOfContextMap;
            if (value instanceof LogbackMDCAdapter) {
                copyOfContextMap = ((LogbackMDCAdapter)value).getPropertyMap();
            } else {
                copyOfContextMap = value.getCopyOfContextMap();
            }

            this.mdcPropertyMap = copyOfContextMap;
        }

        if (this.mdcPropertyMap == null) {
            this.mdcPropertyMap = Collections.emptyMap();
        }

        return this.mdcPropertyMap;
    }

    public f getMarker() {
        return this.marker;
    }

    public Map getMdc() {
        return this.getMDCPropertyMap();
    }

    public String getMessage() {
        return this.message;
    }

    public String getThreadName() {
        if (this.threadName == null) {
            this.threadName = Thread.currentThread().getName();
        }

        return this.threadName;
    }

    public IThrowableProxy getThrowableProxy() {
        return this.throwableProxy;
    }

    public long getTimeStamp() {
        return this.timeStamp;
    }

    public boolean hasCallerData() {
        boolean flag = this.callerDataArray != null;

        return flag;
    }

    public void prepareForDeferredProcessing() {
        this.getFormattedMessage();
        this.getThreadName();
        this.getMDCPropertyMap();
    }

    public void setArgumentArray(Object[] argumentArray) {
        if (this.argumentArray == null) {
            this.argumentArray = argumentArray;
        } else {
            throw new IllegalStateException("argArray has been already set");
        }
    }

    public void setCallerData(StackTraceElement[] callerDataArray) {
        this.callerDataArray = callerDataArray;
    }

    public void setLevel(Level level2) {
        if (this.level == null) {
            this.level = level2;
        } else {
            throw new IllegalStateException("The level has been already set for this event.");
        }
    }

    public void setLoggerContextRemoteView(LoggerContextVO loggerContextVO) {
        this.loggerContextVO = loggerContextVO;
    }

    public void setLoggerName(String loggerName) {
        this.loggerName = loggerName;
    }

    public void setMDCPropertyMap(Map mdcPropertyMap) {
        if (this.mdcPropertyMap == null) {
            this.mdcPropertyMap = mdcPropertyMap;
        } else {
            throw new IllegalStateException("The MDCPropertyMap has been already set for this event.");
        }
    }

    public void setMarker(f marker2) {
        if (this.marker == null) {
            this.marker = marker2;
        } else {
            throw new IllegalStateException("The marker has been already set for this event.");
        }
    }

    public void setMessage(String message2) {
        if (this.message == null) {
            this.message = message2;
        } else {
            throw new IllegalStateException("The message for this event has been set already.");
        }
    }

    public void setThreadName(String threadName2) {
        if (this.threadName == null) {
            this.threadName = threadName2;
        } else {
            throw new IllegalStateException("threadName has been already set");
        }
    }

    public void setThrowableProxy(ThrowableProxy throwableProxy) {
        if (this.throwableProxy == null) {
            this.throwableProxy = throwableProxy;
        } else {
            throw new IllegalStateException("ThrowableProxy has been already set.");
        }
    }

    public void setTimeStamp(long timeStamp) {
        this.timeStamp = timeStamp;
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append('[');
        builder.append(this.level);
        builder.append("] ");
        builder.append(this.getFormattedMessage());
        return builder.toString();
    }
}
