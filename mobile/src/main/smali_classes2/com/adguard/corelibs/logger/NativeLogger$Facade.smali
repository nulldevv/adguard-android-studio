.class public interface abstract Lcom/adguard/corelibs/logger/NativeLogger$Facade;
.super Ljava/lang/Object;
.source "NativeLogger.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adguard/corelibs/logger/NativeLogger;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "Facade"
.end annotation


# virtual methods
.method public varargs debug(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->DEBUG:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 2
    .line 3
    invoke-interface {p0, v0, p1, p2}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->log(Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public varargs error(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->ERROR:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 2
    .line 3
    invoke-interface {p0, v0, p1, p2}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->log(Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public varargs info(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->INFO:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 2
    .line 3
    invoke-interface {p0, v0, p1, p2}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->log(Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public varargs abstract log(Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;Ljava/lang/String;[Ljava/lang/Object;)V
.end method

.method public varargs trace(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->TRACE:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 2
    .line 3
    invoke-interface {p0, v0, p1, p2}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->log(Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public varargs warn(Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 1

    .line 1
    sget-object v0, Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;->WARN:Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;

    .line 2
    .line 3
    invoke-interface {p0, v0, p1, p2}, Lcom/adguard/corelibs/logger/NativeLogger$Facade;->log(Lcom/adguard/corelibs/logger/NativeLoggerLogLevel;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
