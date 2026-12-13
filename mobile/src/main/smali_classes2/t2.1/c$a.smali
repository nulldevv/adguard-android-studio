.class public final Lt2/c$a;
.super Ljava/lang/Object;
.source "Traffic.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt2/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\u0005\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0013\u0010\n\u001a\u00020\t*\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0013\u0010\u000c\u001a\u00020\t*\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\u000bJ\u0013\u0010\r\u001a\u00020\t*\u00020\u0004H\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000b\u00a8\u0006\u000e"
    }
    d2 = {
        "Lt2/c$a;",
        "",
        "<init>",
        "()V",
        "",
        "traffic",
        "Lt2/c;",
        "d",
        "(J)Lt2/c;",
        "",
        "b",
        "(J)D",
        "c",
        "a",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lt2/c$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(J)D
    .locals 2

    .line 1
    long-to-double p1, p1

    .line 2
    const/high16 v0, 0x40000000    # 2.0f

    .line 3
    .line 4
    int-to-double v0, v0

    .line 5
    div-double/2addr p1, v0

    .line 6
    return-wide p1
.end method

.method public final b(J)D
    .locals 2

    .line 1
    long-to-double p1, p1

    .line 2
    const/16 v0, 0x400

    .line 3
    .line 4
    int-to-double v0, v0

    .line 5
    div-double/2addr p1, v0

    .line 6
    return-wide p1
.end method

.method public final c(J)D
    .locals 2

    .line 1
    long-to-double p1, p1

    .line 2
    const/high16 v0, 0x100000

    .line 3
    .line 4
    int-to-double v0, v0

    .line 5
    div-double/2addr p1, v0

    .line 6
    return-wide p1
.end method

.method public final d(J)Lt2/c;
    .locals 2
    .annotation runtime Ls7/b;
    .end annotation

    .line 1
    const-wide/16 v0, 0x0

    .line 2
    .line 3
    cmp-long v0, p1, v0

    .line 4
    .line 5
    if-gtz v0, :cond_0

    .line 6
    .line 7
    sget-object p1, Lt2/c$b;->KB:Lt2/c$b;

    .line 8
    .line 9
    const-wide/16 v0, 0x0

    .line 10
    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const-wide/16 v0, 0x400

    .line 13
    .line 14
    cmp-long v0, p1, v0

    .line 15
    .line 16
    if-gez v0, :cond_1

    .line 17
    .line 18
    sget-object p1, Lt2/c$b;->KB:Lt2/c$b;

    .line 19
    .line 20
    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    .line 21
    .line 22
    goto :goto_0

    .line 23
    :cond_1
    const-wide/32 v0, 0x100000

    .line 24
    .line 25
    .line 26
    cmp-long v0, p1, v0

    .line 27
    .line 28
    if-gez v0, :cond_2

    .line 29
    .line 30
    invoke-virtual {p0, p1, p2}, Lt2/c$a;->b(J)D

    .line 31
    .line 32
    .line 33
    move-result-wide v0

    .line 34
    sget-object p1, Lt2/c$b;->KB:Lt2/c$b;

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    const-wide/32 v0, 0x40000000

    .line 38
    .line 39
    .line 40
    cmp-long v0, p1, v0

    .line 41
    .line 42
    if-gez v0, :cond_3

    .line 43
    .line 44
    invoke-virtual {p0, p1, p2}, Lt2/c$a;->c(J)D

    .line 45
    .line 46
    .line 47
    move-result-wide v0

    .line 48
    sget-object p1, Lt2/c$b;->MB:Lt2/c$b;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    invoke-virtual {p0, p1, p2}, Lt2/c$a;->a(J)D

    .line 52
    .line 53
    .line 54
    move-result-wide v0

    .line 55
    sget-object p1, Lt2/c$b;->GB:Lt2/c$b;

    .line 56
    .line 57
    :goto_0
    new-instance p2, Lt2/c;

    .line 58
    .line 59
    invoke-direct {p2, v0, v1, p1}, Lt2/c;-><init>(DLt2/c$b;)V

    .line 60
    .line 61
    .line 62
    return-object p2
.end method
