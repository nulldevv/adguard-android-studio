.class public Lch/qos/logback/core/util/DefaultInvocationGate;
.super Ljava/lang/Object;

# interfaces
.implements Lch/qos/logback/core/util/InvocationGate;


# static fields
.field static final DEFAULT_MASK:I = 0xf

.field static final MASK_DECREASE_RIGHT_SHIFT_COUNT:I = 0x2

.field private static final MASK_DECREASE_THRESHOLD:J = 0x320L

.field private static final MASK_INCREASE_THRESHOLD:J = 0x64L

.field private static final MAX_MASK:I = 0xffff


# instance fields
.field private invocationCounter:J

.field lowerLimitForMaskMatch:J

.field private volatile mask:J

.field private maxDelayThreshold:J

.field private minDelayThreshold:J

.field upperLimitForNoMaskMatch:J


# direct methods
.method public constructor <init>()V
    .locals 7

    .line 1
    const-wide/16 v3, 0x320

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    const-wide/16 v1, 0x64

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lch/qos/logback/core/util/DefaultInvocationGate;-><init>(JJJ)V

    return-void
.end method

.method public constructor <init>(JJJ)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0xf

    iput-wide v0, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->mask:J

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->invocationCounter:J

    iput-wide p1, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->minDelayThreshold:J

    iput-wide p3, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->maxDelayThreshold:J

    add-long/2addr p1, p5

    iput-wide p1, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->lowerLimitForMaskMatch:J

    add-long/2addr p5, p3

    iput-wide p5, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->upperLimitForNoMaskMatch:J

    return-void
.end method

.method private decreaseMask()V
    .locals 3

    .line 1
    iget-wide v0, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->mask:J

    .line 2
    .line 3
    const/4 v2, 0x2

    .line 4
    ushr-long/2addr v0, v2

    .line 5
    iput-wide v0, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->mask:J

    .line 6
    .line 7
    return-void
.end method

.method private increaseMask()V
    .locals 4

    .line 1
    iget-wide v0, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->mask:J

    .line 2
    .line 3
    const-wide/32 v2, 0xffff

    .line 4
    .line 5
    .line 6
    cmp-long v0, v0, v2

    .line 7
    .line 8
    if-ltz v0, :cond_0

    .line 9
    .line 10
    return-void

    .line 11
    :cond_0
    iget-wide v0, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->mask:J

    .line 12
    .line 13
    const/4 v2, 0x1

    .line 14
    shl-long/2addr v0, v2

    .line 15
    const-wide/16 v2, 0x1

    .line 16
    .line 17
    or-long/2addr v0, v2

    .line 18
    iput-wide v0, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->mask:J

    .line 19
    .line 20
    return-void
.end method

.method private updateLimits(J)V
    .locals 2

    .line 1
    iget-wide v0, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->minDelayThreshold:J

    .line 2
    .line 3
    add-long/2addr v0, p1

    .line 4
    iput-wide v0, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->lowerLimitForMaskMatch:J

    .line 5
    .line 6
    iget-wide v0, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->maxDelayThreshold:J

    .line 7
    .line 8
    add-long/2addr p1, v0

    .line 9
    iput-wide p1, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->upperLimitForNoMaskMatch:J

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public getInvocationCounter()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->invocationCounter:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public getMask()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->mask:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final isTooSoon(J)Z
    .locals 5

    .line 1
    iget-wide v0, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->invocationCounter:J

    .line 2
    .line 3
    const-wide/16 v2, 0x1

    .line 4
    .line 5
    add-long/2addr v2, v0

    .line 6
    iput-wide v2, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->invocationCounter:J

    .line 7
    .line 8
    iget-wide v2, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->mask:J

    .line 9
    .line 10
    and-long/2addr v0, v2

    .line 11
    iget-wide v2, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->mask:J

    .line 12
    .line 13
    cmp-long v0, v0, v2

    .line 14
    .line 15
    const/4 v1, 0x0

    .line 16
    const/4 v2, 0x1

    .line 17
    if-nez v0, :cond_0

    .line 18
    .line 19
    move v0, v2

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    move v0, v1

    .line 22
    :goto_0
    if-eqz v0, :cond_2

    .line 23
    .line 24
    iget-wide v3, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->lowerLimitForMaskMatch:J

    .line 25
    .line 26
    cmp-long v1, p1, v3

    .line 27
    .line 28
    if-gez v1, :cond_1

    .line 29
    .line 30
    invoke-direct {p0}, Lch/qos/logback/core/util/DefaultInvocationGate;->increaseMask()V

    .line 31
    .line 32
    .line 33
    :cond_1
    invoke-direct {p0, p1, p2}, Lch/qos/logback/core/util/DefaultInvocationGate;->updateLimits(J)V

    .line 34
    .line 35
    .line 36
    goto :goto_1

    .line 37
    :cond_2
    iget-wide v3, p0, Lch/qos/logback/core/util/DefaultInvocationGate;->upperLimitForNoMaskMatch:J

    .line 38
    .line 39
    cmp-long v3, p1, v3

    .line 40
    .line 41
    if-lez v3, :cond_3

    .line 42
    .line 43
    invoke-direct {p0}, Lch/qos/logback/core/util/DefaultInvocationGate;->decreaseMask()V

    .line 44
    .line 45
    .line 46
    invoke-direct {p0, p1, p2}, Lch/qos/logback/core/util/DefaultInvocationGate;->updateLimits(J)V

    .line 47
    .line 48
    .line 49
    return v1

    .line 50
    :cond_3
    :goto_1
    xor-int/lit8 p1, v0, 0x1

    .line 51
    .line 52
    return p1
.end method
