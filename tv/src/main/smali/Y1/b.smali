.class public LY1/b;
.super LI4/a;
.source "PlusStateViewModel.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0006\u0008\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR \u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u000f8\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "LY1/b;",
        "LI4/a;",
        "",
        "LE0/a;",
        "plusManager",
        "LM2/s;",
        "eventsManager",
        "Lp2/M;",
        "threading",
        "<init>",
        "(LE0/a;LM2/s;Lp2/M;)V",
        "LY1/a;",
        "b",
        "LY1/a;",
        "provider",
        "Lc4/h;",
        "",
        "c",
        "Lc4/h;",
        "getFullFunctionalityAvailableLiveData",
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
.field public final b:LY1/a;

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
.method public constructor <init>(LE0/a;LM2/s;Lp2/M;)V
    .locals 1

    .line 1
    const-string v0, "plusManager"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "eventsManager"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string/jumbo v0, "threading"

    .line 12
    .line 13
    .line 14
    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    invoke-direct {p0, p2}, LI4/a;-><init>(LM2/s;)V

    .line 18
    .line 19
    .line 20
    new-instance p2, LY1/a;

    .line 21
    .line 22
    invoke-direct {p2, p1, p3}, LY1/a;-><init>(LE0/a;Lp2/M;)V

    .line 23
    .line 24
    .line 25
    iput-object p2, p0, LY1/b;->b:LY1/a;

    .line 26
    .line 27
    invoke-virtual {p2}, LY1/a;->a()Lc4/h;

    .line 28
    .line 29
    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, LY1/b;->c:Lc4/h;

    .line 32
    .line 33
    return-void
.end method
