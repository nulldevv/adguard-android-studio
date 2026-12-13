.class public final LD4/s;
.super Ljava/lang/Object;
.source "ViewConfiguration.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<D::",
        "Ly4/d<",
        "TD;>;>",
        "Ljava/lang/Object;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0007\u0018\u0000*\u000e\u0008\u0000\u0010\u0002*\u0008\u0012\u0004\u0012\u00028\u00000\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001b\u0010\u000b\u001a\u00020\n2\u000c\u0010\t\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00028\u00000\rH\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0010R*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00088\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u000e\u0010\u0011\u001a\u0004\u0008\u0012\u0010\u0013\"\u0004\u0008\u0014\u0010\u000cR\"\u0010\u001c\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0017\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\"\u0004\u0008\u0017\u0010\u001b\u00a8\u0006\u001d"
    }
    d2 = {
        "LD4/s;",
        "Ly4/d;",
        "D",
        "",
        "",
        "layoutId",
        "<init>",
        "(I)V",
        "LD4/i;",
        "listener",
        "Le7/E;",
        "a",
        "(LD4/i;)V",
        "LD4/r;",
        "b",
        "()LD4/r;",
        "I",
        "LD4/i;",
        "getConfigViewListener",
        "()LD4/i;",
        "setConfigViewListener",
        "configViewListener",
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

.field public b:LD4/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LD4/i<",
            "TD;>;"
        }
    .end annotation
.end field

.field public c:Z


# direct methods
.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LD4/s;->a:I

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public final a(LD4/i;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD4/i<",
            "TD;>;)V"
        }
    .end annotation

    .line 1
    const-string v0, "listener"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, LD4/s;->b:LD4/i;

    .line 7
    .line 8
    return-void
.end method

.method public final b()LD4/r;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LD4/r<",
            "TD;>;"
        }
    .end annotation

    .line 1
    new-instance v0, LD4/r;

    .line 2
    .line 3
    iget v1, p0, LD4/s;->a:I

    .line 4
    .line 5
    iget-object v2, p0, LD4/s;->b:LD4/i;

    .line 6
    .line 7
    iget-boolean v3, p0, LD4/s;->c:Z

    .line 8
    .line 9
    invoke-direct {v0, v1, v2, v3}, LD4/r;-><init>(ILD4/i;Z)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public final c(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, LD4/s;->c:Z

    .line 2
    .line 3
    return-void
.end method
