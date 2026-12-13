.class public final Lp2/N$d;
.super Lkotlin/jvm/internal/r;
.source "ThrottleDebouncer.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp2/N;->j(Lp2/N$b;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lp2/N;

.field public final synthetic i:Lp2/N$b;

.field public final synthetic j:Z

.field public final synthetic k:Lkotlin/jvm/internal/D;


# direct methods
.method public constructor <init>(Lp2/N;Lp2/N$b;ZLkotlin/jvm/internal/D;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp2/N$d;->e:Lp2/N;

    .line 2
    .line 3
    iput-object p2, p0, Lp2/N$d;->i:Lp2/N$b;

    .line 4
    .line 5
    iput-boolean p3, p0, Lp2/N$d;->j:Z

    .line 6
    .line 7
    iput-object p4, p0, Lp2/N$d;->k:Lkotlin/jvm/internal/D;

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lp2/N$d;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lp2/N$d;->e:Lp2/N;

    iget-object v1, p0, Lp2/N$d;->k:Lkotlin/jvm/internal/D;

    .line 3
    invoke-static {v0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    move-result-object v2

    invoke-virtual {v2}, Lp2/v;->b()V

    const/4 v2, 0x1

    .line 4
    :try_start_0
    iput-boolean v2, v1, Lkotlin/jvm/internal/D;->e:Z

    sget-object v1, Lm6/E;->a:Lm6/E;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    invoke-static {v0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    move-result-object v0

    invoke-virtual {v0}, Lp2/v;->d()V

    .line 6
    iget-object v0, p0, Lp2/N$d;->e:Lp2/N;

    iget-object v1, p0, Lp2/N$d;->i:Lp2/N$b;

    iget-boolean v2, p0, Lp2/N$d;->j:Z

    invoke-static {v0, v1, v2}, Lp2/N;->e(Lp2/N;Lp2/N$b;Z)V

    return-void

    :catchall_0
    move-exception v1

    .line 7
    invoke-static {v0}, Lp2/N;->c(Lp2/N;)Lp2/v;

    move-result-object v0

    invoke-virtual {v0}, Lp2/v;->d()V

    throw v1
.end method
