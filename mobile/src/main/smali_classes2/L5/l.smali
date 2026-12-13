.class public abstract LL5/l;
.super Ljava/lang/Object;
.source "TimeRangeUnit.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LL5/l$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\t\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0012\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008&\u0018\u0000  2\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0008H\u0086\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u0011\u001a\u00020\u0010H\u0004\u00a2\u0006\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017R*\u0010\u001e\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u00088\u0006@DX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0019\u0010\u001a\u001a\u0004\u0008\u0019\u0010\u001b\"\u0004\u0008\u001c\u0010\u001dR*\u0010\"\u001a\u00020\u00082\u0006\u0010\u0018\u001a\u00020\u00088\u0006@DX\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001f\u0010\u001a\u001a\u0004\u0008 \u0010\u001b\"\u0004\u0008!\u0010\u001dR\u0011\u0010%\u001a\u00020#8F\u00a2\u0006\u0006\u001a\u0004\u0008\u001f\u0010$\u00a8\u0006&"
    }
    d2 = {
        "LL5/l;",
        "",
        "",
        "inclusiveTo",
        "LL5/n;",
        "truncateUnit",
        "<init>",
        "(ZLL5/n;)V",
        "",
        "value",
        "b",
        "(J)Z",
        "",
        "toString",
        "()Ljava/lang/String;",
        "timeInMs",
        "",
        "days",
        "a",
        "(JI)J",
        "Z",
        "LL5/n;",
        "f",
        "()LL5/n;",
        "<set-?>",
        "c",
        "J",
        "()J",
        "g",
        "(J)V",
        "from",
        "d",
        "e",
        "h",
        "to",
        "Lz7/k;",
        "()Lz7/k;",
        "range",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final e:LL5/l$a;


# instance fields
.field public final a:Z

.field public final b:LL5/n;

.field public c:J

.field public d:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LL5/l$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LL5/l$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LL5/l;->e:LL5/l$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(ZLL5/n;)V
    .locals 1

    .line 1
    const-string v0, "truncateUnit"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-boolean p1, p0, LL5/l;->a:Z

    .line 10
    .line 11
    iput-object p2, p0, LL5/l;->b:LL5/n;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(JI)J
    .locals 1

    .line 1
    sget-object v0, Lkotlinx/datetime/Instant;->Companion:Lkotlinx/datetime/Instant$Companion;

    .line 2
    .line 3
    invoke-virtual {v0, p1, p2}, Lkotlinx/datetime/Instant$Companion;->fromEpochMilliseconds(J)Lkotlinx/datetime/Instant;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    sget-object p2, Lkotlinx/datetime/DateTimeUnit;->Companion:Lkotlinx/datetime/DateTimeUnit$Companion;

    .line 8
    .line 9
    invoke-virtual {p2}, Lkotlinx/datetime/DateTimeUnit$Companion;->getDAY()Lkotlinx/datetime/DateTimeUnit$DayBased;

    .line 10
    .line 11
    .line 12
    move-result-object p2

    .line 13
    sget-object v0, LL5/m;->a:LL5/m;

    .line 14
    .line 15
    invoke-virtual {v0}, LL5/m;->a()Lkotlinx/datetime/TimeZone;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p1, p3, p2, v0}, Lkotlinx/datetime/InstantJvmKt;->plus(Lkotlinx/datetime/Instant;ILkotlinx/datetime/DateTimeUnit;Lkotlinx/datetime/TimeZone;)Lkotlinx/datetime/Instant;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    invoke-virtual {p1}, Lkotlinx/datetime/Instant;->toEpochMilliseconds()J

    .line 24
    .line 25
    .line 26
    move-result-wide p1

    .line 27
    return-wide p1
.end method

.method public final b(J)Z
    .locals 2

    .line 1
    iget-wide v0, p0, LL5/l;->c:J

    .line 2
    .line 3
    cmp-long v0, v0, p1

    .line 4
    .line 5
    if-gtz v0, :cond_1

    .line 6
    .line 7
    iget-boolean v0, p0, LL5/l;->a:Z

    .line 8
    .line 9
    if-eqz v0, :cond_0

    .line 10
    .line 11
    iget-wide v0, p0, LL5/l;->d:J

    .line 12
    .line 13
    cmp-long p1, p1, v0

    .line 14
    .line 15
    if-gtz p1, :cond_1

    .line 16
    .line 17
    goto :goto_0

    .line 18
    :cond_0
    iget-wide v0, p0, LL5/l;->d:J

    .line 19
    .line 20
    cmp-long p1, p1, v0

    .line 21
    .line 22
    if-gez p1, :cond_1

    .line 23
    .line 24
    :goto_0
    const/4 p1, 0x1

    .line 25
    goto :goto_1

    .line 26
    :cond_1
    const/4 p1, 0x0

    .line 27
    :goto_1
    return p1
.end method

.method public final c()J
    .locals 2

    .line 1
    iget-wide v0, p0, LL5/l;->c:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final d()Lz7/k;
    .locals 7

    .line 1
    new-instance v0, Lz7/k;

    .line 2
    .line 3
    iget-wide v1, p0, LL5/l;->c:J

    .line 4
    .line 5
    iget-boolean v3, p0, LL5/l;->a:Z

    .line 6
    .line 7
    if-eqz v3, :cond_0

    .line 8
    .line 9
    iget-wide v3, p0, LL5/l;->d:J

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-wide v3, p0, LL5/l;->d:J

    .line 13
    .line 14
    const-wide/16 v5, 0x1

    .line 15
    .line 16
    sub-long/2addr v3, v5

    .line 17
    :goto_0
    invoke-direct {v0, v1, v2, v3, v4}, Lz7/k;-><init>(JJ)V

    .line 18
    .line 19
    .line 20
    return-object v0
.end method

.method public final e()J
    .locals 2

    .line 1
    iget-wide v0, p0, LL5/l;->d:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final f()LL5/n;
    .locals 1

    .line 1
    iget-object v0, p0, LL5/l;->b:LL5/n;

    .line 2
    .line 3
    return-object v0
.end method

.method public final g(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LL5/l;->c:J

    .line 2
    .line 3
    return-void
.end method

.method public final h(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, LL5/l;->d:J

    .line 2
    .line 3
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    .line 1
    iget-boolean v0, p0, LL5/l;->a:Z

    .line 2
    .line 3
    iget-object v1, p0, LL5/l;->b:LL5/n;

    .line 4
    .line 5
    iget-wide v2, p0, LL5/l;->c:J

    .line 6
    .line 7
    iget-wide v4, p0, LL5/l;->d:J

    .line 8
    .line 9
    invoke-virtual {p0}, LL5/l;->d()Lz7/k;

    .line 10
    .line 11
    .line 12
    move-result-object v6

    .line 13
    new-instance v7, Ljava/lang/StringBuilder;

    .line 14
    .line 15
    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    .line 16
    .line 17
    .line 18
    const-string v8, "TimeRangeUnit[inclusiveTo="

    .line 19
    .line 20
    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 21
    .line 22
    .line 23
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    .line 24
    .line 25
    .line 26
    const-string v0, ", truncateUnit="

    .line 27
    .line 28
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 29
    .line 30
    .line 31
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 32
    .line 33
    .line 34
    const-string v0, ", from="

    .line 35
    .line 36
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 37
    .line 38
    .line 39
    invoke-virtual {v7, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 40
    .line 41
    .line 42
    const-string v0, ", to="

    .line 43
    .line 44
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 48
    .line 49
    .line 50
    const-string v0, ", range="

    .line 51
    .line 52
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 53
    .line 54
    .line 55
    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 56
    .line 57
    .line 58
    const-string v0, "]"

    .line 59
    .line 60
    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    .line 62
    .line 63
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    return-object v0
.end method
