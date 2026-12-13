.class public final Lt2/c;
.super Ljava/lang/Object;
.source "Traffic.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lt2/c$a;,
        Lt2/c$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0002\u0008\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\u0008\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\u000b\u0010\r\u00a8\u0006\u000f"
    }
    d2 = {
        "Lt2/c;",
        "",
        "",
        "traffic",
        "Lt2/c$b;",
        "unit",
        "<init>",
        "(DLt2/c$b;)V",
        "a",
        "D",
        "()D",
        "b",
        "Lt2/c$b;",
        "()Lt2/c$b;",
        "c",
        "base_mobileRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final c:Lt2/c$a;


# instance fields
.field public final a:D

.field public final b:Lt2/c$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lt2/c$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lt2/c$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lt2/c;->c:Lt2/c$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(DLt2/c$b;)V
    .locals 1

    .line 1
    const-string v0, "unit"

    .line 2
    .line 3
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-wide p1, p0, Lt2/c;->a:D

    .line 10
    .line 11
    iput-object p3, p0, Lt2/c;->b:Lt2/c$b;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()D
    .locals 2

    .line 1
    iget-wide v0, p0, Lt2/c;->a:D

    .line 2
    .line 3
    return-wide v0
.end method

.method public final b()Lt2/c$b;
    .locals 1

    .line 1
    iget-object v0, p0, Lt2/c;->b:Lt2/c$b;

    .line 2
    .line 3
    return-object v0
.end method
