.class public abstract Lt6/d;
.super Lt6/a;
.source "ContinuationImpl.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008!\u0018\u00002\u00020\u0001B#\u0012\u0010\u0010\u0004\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u0012\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008B\u001b\u0008\u0016\u0012\u0010\u0010\u0004\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\tJ\u0015\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0014\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0006\u0010\u000fR \u0010\n\u001a\u000c\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00058VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Lt6/d;",
        "Lt6/a;",
        "Lr6/d;",
        "",
        "completion",
        "Lr6/g;",
        "_context",
        "<init>",
        "(Lr6/d;Lr6/g;)V",
        "(Lr6/d;)V",
        "intercepted",
        "()Lr6/d;",
        "Lm6/E;",
        "releaseIntercepted",
        "()V",
        "Lr6/g;",
        "Lr6/d;",
        "getContext",
        "()Lr6/g;",
        "context",
        "kotlin-stdlib"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field private final _context:Lr6/g;

.field private transient intercepted:Lr6/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr6/d<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lr6/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr6/d<",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Lr6/d;->getContext()Lr6/g;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-direct {p0, p1, v0}, Lt6/d;-><init>(Lr6/d;Lr6/g;)V

    return-void
.end method

.method public constructor <init>(Lr6/d;Lr6/g;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr6/d<",
            "Ljava/lang/Object;",
            ">;",
            "Lr6/g;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lt6/a;-><init>(Lr6/d;)V

    .line 2
    iput-object p2, p0, Lt6/d;->_context:Lr6/g;

    return-void
.end method


# virtual methods
.method public getContext()Lr6/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lt6/d;->_context:Lr6/g;

    .line 2
    .line 3
    invoke-static {v0}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public final intercepted()Lr6/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lr6/d<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lt6/d;->intercepted:Lr6/d;

    .line 2
    .line 3
    if-nez v0, :cond_2

    .line 4
    .line 5
    invoke-virtual {p0}, Lt6/d;->getContext()Lr6/g;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    sget-object v1, Lr6/e;->h:Lr6/e$b;

    .line 10
    .line 11
    invoke-interface {v0, v1}, Lr6/g;->get(Lr6/g$c;)Lr6/g$b;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    check-cast v0, Lr6/e;

    .line 16
    .line 17
    if-eqz v0, :cond_0

    .line 18
    .line 19
    invoke-interface {v0, p0}, Lr6/e;->interceptContinuation(Lr6/d;)Lr6/d;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    if-nez v0, :cond_1

    .line 24
    .line 25
    :cond_0
    move-object v0, p0

    .line 26
    :cond_1
    iput-object v0, p0, Lt6/d;->intercepted:Lr6/d;

    .line 27
    .line 28
    :cond_2
    return-object v0
.end method

.method public releaseIntercepted()V
    .locals 3

    .line 1
    iget-object v0, p0, Lt6/d;->intercepted:Lr6/d;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    if-eq v0, p0, :cond_0

    .line 6
    .line 7
    invoke-virtual {p0}, Lt6/d;->getContext()Lr6/g;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    sget-object v2, Lr6/e;->h:Lr6/e$b;

    .line 12
    .line 13
    invoke-interface {v1, v2}, Lr6/g;->get(Lr6/g$c;)Lr6/g$b;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-static {v1}, Lkotlin/jvm/internal/p;->c(Ljava/lang/Object;)V

    .line 18
    .line 19
    .line 20
    check-cast v1, Lr6/e;

    .line 21
    .line 22
    invoke-interface {v1, v0}, Lr6/e;->releaseInterceptedContinuation(Lr6/d;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    sget-object v0, Lt6/c;->e:Lt6/c;

    .line 26
    .line 27
    iput-object v0, p0, Lt6/d;->intercepted:Lr6/d;

    .line 28
    .line 29
    return-void
.end method
