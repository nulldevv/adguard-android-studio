.class public final LI2/n;
.super LM5/a;
.source "BackgroundWorkStoryViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\r\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\r\u001a\u00020\n\u00a2\u0006\u0004\u0008\r\u0010\u000cJ\u0017\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015R\u001d\u0010\u001b\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u00168\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u0018\u001a\u0004\u0008\u0019\u0010\u001a\u00a8\u0006\u001c"
    }
    d2 = {
        "LI2/n;",
        "LM5/a;",
        "Lo/a;",
        "androidPermissionManager",
        "LJ3/t;",
        "eventsManager",
        "Lm3/N;",
        "threading",
        "<init>",
        "(Lo/a;LJ3/t;Lm3/N;)V",
        "Lm3/H;",
        "f",
        "()Lm3/H;",
        "g",
        "",
        "reportOutcome",
        "d",
        "(Z)Lm3/H;",
        "b",
        "Lo/a;",
        "c",
        "Lm3/N;",
        "Lg5/l;",
        "Le7/E;",
        "Lg5/l;",
        "e",
        "()Lg5/l;",
        "closeRequest",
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
.field public final b:Lo/a;

.field public final c:Lm3/N;

.field public final d:Lg5/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lg5/l<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lo/a;LJ3/t;Lm3/N;)V
    .locals 1

    .line 1
    const-string v0, "androidPermissionManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "eventsManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "threading"

    .line 12
    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-direct {p0, p2}, LM5/a;-><init>(LJ3/t;)V

    .line 17
    .line 18
    .line 19
    iput-object p1, p0, LI2/n;->b:Lo/a;

    .line 20
    .line 21
    iput-object p3, p0, LI2/n;->c:Lm3/N;

    .line 22
    .line 23
    new-instance p1, Lg5/l;

    .line 24
    .line 25
    invoke-direct {p1}, Lg5/l;-><init>()V

    .line 26
    .line 27
    .line 28
    iput-object p1, p0, LI2/n;->d:Lg5/l;

    .line 29
    .line 30
    return-void
.end method

.method public static final synthetic c(LI2/n;)Lo/a;
    .locals 0

    .line 1
    iget-object p0, p0, LI2/n;->b:Lo/a;

    .line 2
    .line 3
    return-object p0
.end method


# virtual methods
.method public final d(Z)Lm3/H;
    .locals 4

    .line 1
    iget-object v0, p0, LI2/n;->c:Lm3/N;

    .line 2
    .line 3
    invoke-interface {v0}, Lm3/N;->getBackground()Lm3/P;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, LI2/n$a;

    .line 8
    .line 9
    invoke-direct {v1, p0, p1}, LI2/n$a;-><init>(LI2/n;Z)V

    .line 10
    .line 11
    .line 12
    const-wide/16 v2, 0x0

    .line 13
    .line 14
    invoke-interface {v0, v2, v3, v1}, Lm3/P;->a(JLt7/a;)Lm3/H;

    .line 15
    .line 16
    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public final e()Lg5/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lg5/l<",
            "Le7/E;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, LI2/n;->d:Lg5/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public final f()Lm3/H;
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-virtual {p0, v0}, LI2/n;->d(Z)Lm3/H;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method

.method public final g()Lm3/H;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, LI2/n;->d(Z)Lm3/H;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    return-object v0
.end method
