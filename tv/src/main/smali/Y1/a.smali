.class public final LY1/a;
.super Ljava/lang/Object;
.source "PlusStateProviderImpl.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\tR\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR \u0010\u0013\u001a\u0008\u0012\u0004\u0012\u00020\u000f0\u000e8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0011\u001a\u0004\u0008\u0008\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "LY1/a;",
        "",
        "LE0/a;",
        "plusManager",
        "Lp2/M;",
        "threading",
        "<init>",
        "(LE0/a;Lp2/M;)V",
        "a",
        "LE0/a;",
        "Lp2/K;",
        "b",
        "Lp2/K;",
        "singleThread",
        "Lc4/h;",
        "",
        "c",
        "Lc4/h;",
        "()Lc4/h;",
        "fullFunctionalityAvailableLiveData",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final a:LE0/a;

.field public final b:Lp2/K;

.field public final c:Lc4/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lc4/h<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LE0/a;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "plusManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string/jumbo v0, "threading"

    .line 7
    .line 8
    .line 9
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    .line 14
    .line 15
    iput-object p1, p0, LY1/a;->a:LE0/a;

    .line 16
    .line 17
    const-string p1, "plus-state-provider-impl"

    .line 18
    .line 19
    invoke-interface {p2, p1}, Lp2/M;->b(Ljava/lang/String;)Lp2/K;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    iput-object p1, p0, LY1/a;->b:Lp2/K;

    .line 24
    .line 25
    new-instance p1, Lc4/h;

    .line 26
    .line 27
    invoke-direct {p1}, Lc4/h;-><init>()V

    .line 28
    .line 29
    .line 30
    iput-object p1, p0, LY1/a;->c:Lc4/h;

    .line 31
    .line 32
    return-void
.end method


# virtual methods
.method public a()Lc4/h;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lc4/h<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LY1/a;->c:Lc4/h;

    .line 2
    .line 3
    return-object v0
.end method
