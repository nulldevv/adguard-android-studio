.class public final Lc5/r;
.super Ljava/lang/Object;
.source "StoryViewerIntegration.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\r\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0008\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u000e\u001a\u0004\u0008\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0011\u001a\u0004\u0008\n\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lc5/r;",
        "",
        "Ld5/c;",
        "dataSource",
        "Ld5/d;",
        "observer",
        "Le5/d;",
        "config",
        "<init>",
        "(Ld5/c;Ld5/d;Le5/d;)V",
        "a",
        "Ld5/c;",
        "b",
        "()Ld5/c;",
        "Ld5/d;",
        "c",
        "()Ld5/d;",
        "Le5/d;",
        "()Le5/d;",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:Ld5/c;

.field public final b:Ld5/d;

.field public final c:Le5/d;


# direct methods
.method public constructor <init>(Ld5/c;Ld5/d;Le5/d;)V
    .locals 1

    const-string v0, "dataSource"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lc5/r;->a:Ld5/c;

    .line 3
    iput-object p2, p0, Lc5/r;->b:Ld5/d;

    .line 4
    iput-object p3, p0, Lc5/r;->c:Le5/d;

    return-void
.end method

.method public synthetic constructor <init>(Ld5/c;Ld5/d;Le5/d;ILkotlin/jvm/internal/h;)V
    .locals 6

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    .line 5
    new-instance p3, Le5/d;

    const/4 v4, 0x3

    const/4 v5, 0x0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    move-object v0, p3

    invoke-direct/range {v0 .. v5}, Le5/d;-><init>(JZILkotlin/jvm/internal/h;)V

    .line 6
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lc5/r;-><init>(Ld5/c;Ld5/d;Le5/d;)V

    return-void
.end method


# virtual methods
.method public final a()Le5/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lc5/r;->c:Le5/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public final b()Ld5/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lc5/r;->a:Ld5/c;

    .line 2
    .line 3
    return-object v0
.end method

.method public final c()Ld5/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lc5/r;->b:Ld5/d;

    .line 2
    .line 3
    return-object v0
.end method
