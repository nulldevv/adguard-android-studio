.class public final LR0/d$b;
.super Lkotlin/jvm/internal/r;
.source "PromotionManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR0/d;-><init>(LD1/h;La1/a;LD1/a;LF5/f;LR0/b;LQ3/a;LX3/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LS0/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LS0/b;",
        "a",
        "()LS0/b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LR0/d;


# direct methods
.method public constructor <init>(LR0/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR0/d$b;->e:LR0/d;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()LS0/b;
    .locals 3

    .line 1
    :try_start_0
    iget-object v0, p0, LR0/d$b;->e:LR0/d;

    .line 2
    .line 3
    invoke-static {v0}, LR0/d;->f(LR0/d;)LS0/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    goto :goto_0

    .line 8
    :catchall_0
    move-exception v0

    .line 9
    invoke-static {}, LR0/d;->c()LC3/n;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    const-string v2, "The promotion campaign cannot be requested, let\'s show no campaign"

    .line 14
    .line 15
    invoke-interface {v1, v2, v0}, LC3/n;->warn(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 16
    .line 17
    .line 18
    const/4 v0, 0x0

    .line 19
    :goto_0
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LR0/d$b;->a()LS0/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
