.class public final LW2/a;
.super Ljava/lang/Object;
.source "AppStatisticsData.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u000f\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0008\u0010\tJ%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000b\u0010\u000cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\r\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000f\u0010\u0011\u001a\u0004\u0008\r\u0010\u0012\"\u0004\u0008\u0013\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010\u0011\u001a\u0004\u0008\u0016\u0010\u0012\"\u0004\u0008\u0017\u0010\u0014R\"\u0010\u0007\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0016\u0010\u0011\u001a\u0004\u0008\u0015\u0010\u0012\"\u0004\u0008\u0018\u0010\u0014\u00a8\u0006\u0019"
    }
    d2 = {
        "LW2/a;",
        "",
        "Lh/d$d;",
        "app",
        "",
        "ads",
        "trackers",
        "requests",
        "<init>",
        "(Lh/d$d;JJJ)V",
        "Le7/E;",
        "e",
        "(JJJ)V",
        "a",
        "Lh/d$d;",
        "b",
        "()Lh/d$d;",
        "J",
        "()J",
        "setAds",
        "(J)V",
        "c",
        "d",
        "setTrackers",
        "setRequests",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Lh/d$d;

.field public b:J

.field public c:J

.field public d:J


# direct methods
.method public constructor <init>(Lh/d$d;JJJ)V
    .locals 1

    .line 1
    const-string v0, "app"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LW2/a;->a:Lh/d$d;

    .line 10
    .line 11
    iput-wide p2, p0, LW2/a;->b:J

    .line 12
    .line 13
    iput-wide p4, p0, LW2/a;->c:J

    .line 14
    .line 15
    iput-wide p6, p0, LW2/a;->d:J

    .line 16
    .line 17
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, LW2/a;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final b()Lh/d$d;
    .locals 1

    .line 1
    iget-object v0, p0, LW2/a;->a:Lh/d$d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()J
    .locals 2

    .line 1
    iget-wide v0, p0, LW2/a;->d:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final d()J
    .locals 2

    .line 1
    iget-wide v0, p0, LW2/a;->c:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final e(JJJ)V
    .locals 2

    .line 1
    iget-wide v0, p0, LW2/a;->b:J

    .line 2
    .line 3
    add-long/2addr v0, p1

    .line 4
    iput-wide v0, p0, LW2/a;->b:J

    .line 5
    .line 6
    iget-wide p1, p0, LW2/a;->c:J

    .line 7
    .line 8
    add-long/2addr p1, p3

    .line 9
    iput-wide p1, p0, LW2/a;->c:J

    .line 10
    .line 11
    iget-wide p1, p0, LW2/a;->d:J

    .line 12
    .line 13
    add-long/2addr p1, p5

    .line 14
    iput-wide p1, p0, LW2/a;->d:J

    .line 15
    .line 16
    return-void
.end method
