.class public final LQ2/a;
.super Ljava/lang/Object;
.source "PlusStateProviderImpl.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000fR \u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00120\u00118\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0013\u001a\u0004\u0008\u000e\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "LQ2/a;",
        "",
        "LK0/a;",
        "plusManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(LK0/a;Lm3/N;)V",
        "Le7/E;",
        "c",
        "()V",
        "a",
        "LK0/a;",
        "Lm3/L;",
        "b",
        "Lm3/L;",
        "singleThread",
        "Lg5/l;",
        "",
        "Lg5/l;",
        "()Lg5/l;",
        "fullFunctionalityAvailableLiveData",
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
.field public final a:LK0/a;

.field public final b:Lm3/L;

.field public final c:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LK0/a;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "plusManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "threading"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, LQ2/a;->a:LK0/a;

    .line 15
    .line 16
    const-string p1, "plus-state-provider-impl"

    .line 17
    .line 18
    invoke-interface {p2, p1}, Lm3/N;->b(Ljava/lang/String;)Lm3/L;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    iput-object p1, p0, LQ2/a;->b:Lm3/L;

    .line 23
    .line 24
    new-instance p1, Lg5/l;

    .line 25
    .line 26
    invoke-direct {p1}, Lg5/l;-><init>()V

    .line 27
    .line 28
    .line 29
    iput-object p1, p0, LQ2/a;->c:Lg5/l;

    .line 30
    .line 31
    return-void
.end method

.method public static final synthetic a(LQ2/a;)LK0/a;
    .locals 0

    .line 1
    iget-object p0, p0, LQ2/a;->a:LK0/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public b()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LQ2/a;->c:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()V
    .locals 2

    .line 1
    iget-object v0, p0, LQ2/a;->b:Lm3/L;

    .line 2
    .line 3
    new-instance v1, LQ2/a$a;

    .line 4
    .line 5
    invoke-direct {v1, p0}, LQ2/a$a;-><init>(LQ2/a;)V

    .line 6
    .line 7
    .line 8
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method
