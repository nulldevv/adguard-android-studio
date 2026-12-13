.class public Lch/qos/logback/classic/turbo/DuplicateMessageFilter;
.super Lch/qos/logback/classic/turbo/TurboFilter;


# static fields
.field public static final DEFAULT_ALLOWED_REPETITIONS:I = 0x5

.field public static final DEFAULT_CACHE_SIZE:I = 0x64


# instance fields
.field public allowedRepetitions:I

.field public cacheSize:I

.field private msgCache:Lch/qos/logback/classic/turbo/LRUMessageCache;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lch/qos/logback/classic/turbo/TurboFilter;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x5

    .line 5
    iput v0, p0, Lch/qos/logback/classic/turbo/DuplicateMessageFilter;->allowedRepetitions:I

    .line 6
    .line 7
    const/16 v0, 0x64

    .line 8
    .line 9
    iput v0, p0, Lch/qos/logback/classic/turbo/DuplicateMessageFilter;->cacheSize:I

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public decide(Lo9/f;Lch/qos/logback/classic/Logger;Lch/qos/logback/classic/Level;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)Lch/qos/logback/core/spi/FilterReply;
    .locals 0

    .line 1
    iget-object p1, p0, Lch/qos/logback/classic/turbo/DuplicateMessageFilter;->msgCache:Lch/qos/logback/classic/turbo/LRUMessageCache;

    .line 2
    .line 3
    invoke-virtual {p1, p4}, Lch/qos/logback/classic/turbo/LRUMessageCache;->getMessageCountAndThenIncrement(Ljava/lang/String;)I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    iget p2, p0, Lch/qos/logback/classic/turbo/DuplicateMessageFilter;->allowedRepetitions:I

    .line 8
    .line 9
    if-gt p1, p2, :cond_0

    .line 10
    .line 11
    sget-object p1, Lch/qos/logback/core/spi/FilterReply;->NEUTRAL:Lch/qos/logback/core/spi/FilterReply;

    .line 12
    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object p1, Lch/qos/logback/core/spi/FilterReply;->DENY:Lch/qos/logback/core/spi/FilterReply;

    .line 15
    .line 16
    return-object p1
.end method

.method public getAllowedRepetitions()I
    .locals 1

    .line 1
    iget v0, p0, Lch/qos/logback/classic/turbo/DuplicateMessageFilter;->allowedRepetitions:I

    .line 2
    .line 3
    return v0
.end method

.method public getCacheSize()I
    .locals 1

    .line 1
    iget v0, p0, Lch/qos/logback/classic/turbo/DuplicateMessageFilter;->cacheSize:I

    .line 2
    .line 3
    return v0
.end method

.method public setAllowedRepetitions(I)V
    .locals 0

    .line 1
    iput p1, p0, Lch/qos/logback/classic/turbo/DuplicateMessageFilter;->allowedRepetitions:I

    .line 2
    .line 3
    return-void
.end method

.method public setCacheSize(I)V
    .locals 0

    .line 1
    iput p1, p0, Lch/qos/logback/classic/turbo/DuplicateMessageFilter;->cacheSize:I

    .line 2
    .line 3
    return-void
.end method

.method public start()V
    .locals 2

    .line 1
    new-instance v0, Lch/qos/logback/classic/turbo/LRUMessageCache;

    .line 2
    .line 3
    iget v1, p0, Lch/qos/logback/classic/turbo/DuplicateMessageFilter;->cacheSize:I

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lch/qos/logback/classic/turbo/LRUMessageCache;-><init>(I)V

    .line 6
    .line 7
    .line 8
    iput-object v0, p0, Lch/qos/logback/classic/turbo/DuplicateMessageFilter;->msgCache:Lch/qos/logback/classic/turbo/LRUMessageCache;

    .line 9
    .line 10
    invoke-super {p0}, Lch/qos/logback/classic/turbo/TurboFilter;->start()V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method public stop()V
    .locals 1

    .line 1
    iget-object v0, p0, Lch/qos/logback/classic/turbo/DuplicateMessageFilter;->msgCache:Lch/qos/logback/classic/turbo/LRUMessageCache;

    .line 2
    .line 3
    invoke-virtual {v0}, Lch/qos/logback/classic/turbo/LRUMessageCache;->clear()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput-object v0, p0, Lch/qos/logback/classic/turbo/DuplicateMessageFilter;->msgCache:Lch/qos/logback/classic/turbo/LRUMessageCache;

    .line 8
    .line 9
    invoke-super {p0}, Lch/qos/logback/classic/turbo/TurboFilter;->stop()V

    .line 10
    .line 11
    .line 12
    return-void
.end method
