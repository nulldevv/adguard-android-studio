.class public abstract Lch/qos/logback/core/recovery/ResilientOutputStreamBase;
.super Ljava/io/OutputStream;


# static fields
.field static final STATUS_COUNT_LIMIT:I = 0x8


# instance fields
.field private context:Lch/qos/logback/core/Context;

.field private noContextWarning:I

.field protected os:Ljava/io/OutputStream;

.field protected presumedClean:Z

.field private recoveryCoordinator:Lch/qos/logback/core/recovery/RecoveryCoordinator;

.field private statusCount:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->noContextWarning:I

    .line 6
    .line 7
    iput v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->statusCount:I

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    iput-boolean v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->presumedClean:Z

    .line 11
    .line 12
    return-void
.end method

.method private isPresumedInError()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->recoveryCoordinator:Lch/qos/logback/core/recovery/RecoveryCoordinator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-boolean v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->presumedClean:Z

    .line 6
    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    const/4 v0, 0x1

    .line 10
    goto :goto_0

    .line 11
    :cond_0
    const/4 v0, 0x0

    .line 12
    :goto_0
    return v0
.end method

.method private postSuccessfulWrite()V
    .locals 3

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->recoveryCoordinator:Lch/qos/logback/core/recovery/RecoveryCoordinator;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->recoveryCoordinator:Lch/qos/logback/core/recovery/RecoveryCoordinator;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    iput v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->statusCount:I

    .line 10
    .line 11
    new-instance v0, Lch/qos/logback/core/status/InfoStatus;

    .line 12
    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v2, "Recovered from IO failure on "

    .line 19
    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->getDescription()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v2

    .line 27
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    .line 29
    .line 30
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object v1

    .line 34
    invoke-direct {v0, v1, p0}, Lch/qos/logback/core/status/InfoStatus;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    invoke-virtual {p0, v0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->addStatus(Lch/qos/logback/core/status/Status;)V

    .line 38
    .line 39
    .line 40
    :cond_0
    return-void
.end method


# virtual methods
.method public addStatus(Lch/qos/logback/core/status/Status;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->context:Lch/qos/logback/core/Context;

    .line 2
    .line 3
    if-nez v0, :cond_1

    .line 4
    .line 5
    iget p1, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->noContextWarning:I

    .line 6
    .line 7
    add-int/lit8 v0, p1, 0x1

    .line 8
    .line 9
    iput v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->noContextWarning:I

    .line 10
    .line 11
    if-nez p1, :cond_0

    .line 12
    .line 13
    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 14
    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    .line 16
    .line 17
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 18
    .line 19
    .line 20
    const-string v1, "LOGBACK: No context given for "

    .line 21
    .line 22
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    .line 24
    .line 25
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 26
    .line 27
    .line 28
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p1, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    :cond_0
    return-void

    .line 36
    :cond_1
    invoke-interface {v0}, Lch/qos/logback/core/Context;->getStatusManager()Lch/qos/logback/core/status/StatusManager;

    .line 37
    .line 38
    .line 39
    move-result-object v0

    .line 40
    if-eqz v0, :cond_2

    .line 41
    .line 42
    invoke-interface {v0, p1}, Lch/qos/logback/core/status/StatusManager;->add(Lch/qos/logback/core/status/Status;)V

    .line 43
    .line 44
    .line 45
    :cond_2
    return-void
.end method

.method public addStatusIfCountNotOverLimit(Lch/qos/logback/core/status/Status;)V
    .locals 2

    .line 1
    iget v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->statusCount:I

    .line 2
    .line 3
    add-int/lit8 v0, v0, 0x1

    .line 4
    .line 5
    iput v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->statusCount:I

    .line 6
    .line 7
    const/16 v1, 0x8

    .line 8
    .line 9
    if-ge v0, v1, :cond_0

    .line 10
    .line 11
    invoke-virtual {p0, p1}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->addStatus(Lch/qos/logback/core/status/Status;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    iget v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->statusCount:I

    .line 15
    .line 16
    if-ne v0, v1, :cond_1

    .line 17
    .line 18
    invoke-virtual {p0, p1}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->addStatus(Lch/qos/logback/core/status/Status;)V

    .line 19
    .line 20
    .line 21
    new-instance p1, Lch/qos/logback/core/status/InfoStatus;

    .line 22
    .line 23
    new-instance v0, Ljava/lang/StringBuilder;

    .line 24
    .line 25
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    .line 27
    .line 28
    const-string v1, "Will supress future messages regarding "

    .line 29
    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 31
    .line 32
    .line 33
    invoke-virtual {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->getDescription()Ljava/lang/String;

    .line 34
    .line 35
    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 38
    .line 39
    .line 40
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-direct {p1, v0, p0}, Lch/qos/logback/core/status/InfoStatus;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {p0, p1}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->addStatus(Lch/qos/logback/core/status/Status;)V

    .line 48
    .line 49
    .line 50
    :cond_1
    return-void
.end method

.method public attemptRecovery()V
    .locals 4

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    .line 3
    .line 4
    :catch_0
    new-instance v0, Lch/qos/logback/core/status/InfoStatus;

    .line 5
    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    .line 7
    .line 8
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 9
    .line 10
    .line 11
    const-string v2, "Attempting to recover from IO failure on "

    .line 12
    .line 13
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->getDescription()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    invoke-direct {v0, v1, p0}, Lch/qos/logback/core/status/InfoStatus;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    invoke-virtual {p0, v0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->addStatusIfCountNotOverLimit(Lch/qos/logback/core/status/Status;)V

    .line 31
    .line 32
    .line 33
    :try_start_1
    invoke-virtual {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->openNewOutputStream()Ljava/io/OutputStream;

    .line 34
    .line 35
    .line 36
    move-result-object v0

    .line 37
    iput-object v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->os:Ljava/io/OutputStream;

    .line 38
    .line 39
    const/4 v0, 0x1

    .line 40
    iput-boolean v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->presumedClean:Z
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 41
    .line 42
    goto :goto_0

    .line 43
    :catch_1
    move-exception v0

    .line 44
    new-instance v1, Lch/qos/logback/core/status/ErrorStatus;

    .line 45
    .line 46
    new-instance v2, Ljava/lang/StringBuilder;

    .line 47
    .line 48
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 49
    .line 50
    .line 51
    const-string v3, "Failed to open "

    .line 52
    .line 53
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    .line 55
    .line 56
    invoke-virtual {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->getDescription()Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v3

    .line 60
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v2

    .line 67
    invoke-direct {v1, v2, p0, v0}, Lch/qos/logback/core/status/ErrorStatus;-><init>(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {p0, v1}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->addStatusIfCountNotOverLimit(Lch/qos/logback/core/status/Status;)V

    .line 71
    .line 72
    .line 73
    :goto_0
    return-void
.end method

.method public close()V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->os:Ljava/io/OutputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 6
    .line 7
    .line 8
    :cond_0
    return-void
.end method

.method public flush()V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->os:Ljava/io/OutputStream;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    :try_start_0
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V

    .line 6
    .line 7
    .line 8
    invoke-direct {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->postSuccessfulWrite()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 9
    .line 10
    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception v0

    .line 13
    invoke-virtual {p0, v0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->postIOFailure(Ljava/io/IOException;)V

    .line 14
    .line 15
    .line 16
    :cond_0
    :goto_0
    return-void
.end method

.method public getContext()Lch/qos/logback/core/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->context:Lch/qos/logback/core/Context;

    .line 2
    .line 3
    return-object v0
.end method

.method public abstract getDescription()Ljava/lang/String;
.end method

.method public abstract openNewOutputStream()Ljava/io/OutputStream;
.end method

.method public postIOFailure(Ljava/io/IOException;)V
    .locals 3

    .line 1
    new-instance v0, Lch/qos/logback/core/status/ErrorStatus;

    .line 2
    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    .line 4
    .line 5
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    .line 7
    .line 8
    const-string v2, "IO failure while writing to "

    .line 9
    .line 10
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 11
    .line 12
    .line 13
    invoke-virtual {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->getDescription()Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    invoke-direct {v0, v1, p0, p1}, Lch/qos/logback/core/status/ErrorStatus;-><init>(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 25
    .line 26
    .line 27
    invoke-virtual {p0, v0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->addStatusIfCountNotOverLimit(Lch/qos/logback/core/status/Status;)V

    .line 28
    .line 29
    .line 30
    const/4 p1, 0x0

    .line 31
    iput-boolean p1, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->presumedClean:Z

    .line 32
    .line 33
    iget-object p1, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->recoveryCoordinator:Lch/qos/logback/core/recovery/RecoveryCoordinator;

    .line 34
    .line 35
    if-nez p1, :cond_0

    .line 36
    .line 37
    new-instance p1, Lch/qos/logback/core/recovery/RecoveryCoordinator;

    .line 38
    .line 39
    invoke-direct {p1}, Lch/qos/logback/core/recovery/RecoveryCoordinator;-><init>()V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->recoveryCoordinator:Lch/qos/logback/core/recovery/RecoveryCoordinator;

    .line 43
    .line 44
    :cond_0
    return-void
.end method

.method public setContext(Lch/qos/logback/core/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->context:Lch/qos/logback/core/Context;

    .line 2
    .line 3
    return-void
.end method

.method public write(I)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->isPresumedInError()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p1, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->recoveryCoordinator:Lch/qos/logback/core/recovery/RecoveryCoordinator;

    invoke-virtual {p1}, Lch/qos/logback/core/recovery/RecoveryCoordinator;->isTooSoon()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->attemptRecovery()V

    :cond_0
    return-void

    :cond_1
    :try_start_0
    iget-object v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->os:Ljava/io/OutputStream;

    invoke-virtual {v0, p1}, Ljava/io/OutputStream;->write(I)V

    invoke-direct {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->postSuccessfulWrite()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p0, p1}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->postIOFailure(Ljava/io/IOException;)V

    :goto_0
    return-void
.end method

.method public write([BII)V
    .locals 1

    .line 2
    invoke-direct {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->isPresumedInError()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p1, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->recoveryCoordinator:Lch/qos/logback/core/recovery/RecoveryCoordinator;

    invoke-virtual {p1}, Lch/qos/logback/core/recovery/RecoveryCoordinator;->isTooSoon()Z

    move-result p1

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->attemptRecovery()V

    :cond_0
    return-void

    :cond_1
    :try_start_0
    iget-object v0, p0, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->os:Ljava/io/OutputStream;

    invoke-virtual {v0, p1, p2, p3}, Ljava/io/OutputStream;->write([BII)V

    invoke-direct {p0}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->postSuccessfulWrite()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p0, p1}, Lch/qos/logback/core/recovery/ResilientOutputStreamBase;->postIOFailure(Ljava/io/IOException;)V

    :goto_0
    return-void
.end method
