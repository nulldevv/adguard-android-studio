.class public final LE4/e;
.super Ljava/lang/Object;
.source "ActViewConfiguration.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0000\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u000eR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\u000fR\"\u0010\u0017\u001a\u00020\u00118\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0012\u0010\u0016\u00a8\u0006\u0018"
    }
    d2 = {
        "LE4/e;",
        "",
        "",
        "layoutId",
        "<init>",
        "(I)V",
        "LE4/f;",
        "listener",
        "Le7/E;",
        "a",
        "(LE4/f;)V",
        "LE4/d;",
        "b",
        "()LE4/d;",
        "I",
        "LE4/f;",
        "configActViewListener",
        "",
        "c",
        "Z",
        "getScrollable",
        "()Z",
        "(Z)V",
        "scrollable",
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
.field public final a:I

.field public b:LE4/f;

.field public c:Z


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LE4/e;->a:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LE4/f;)V
    .locals 1

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LE4/e;->b:LE4/f;

    .line 7
    .line 8
    return-void
.end method

.method public final b()LE4/d;
    .locals 4

    .line 1
    new-instance v0, LE4/d;

    .line 2
    .line 3
    iget v1, p0, LE4/e;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LE4/e;->b:LE4/f;

    .line 6
    .line 7
    iget-boolean v3, p0, LE4/e;->c:Z

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, LE4/d;-><init>(ILE4/f;Z)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final c(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LE4/e;->c:Z

    .line 2
    .line 3
    return-void
.end method
