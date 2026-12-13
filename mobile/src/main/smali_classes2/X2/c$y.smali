.class public final LX2/c$y;
.super Lkotlin/jvm/internal/r;
.source "UserRulesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX2/c;->N(Lw3/e;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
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
.field public final synthetic e:LX2/c;

.field public final synthetic i:Lw3/e;


# direct methods
.method public constructor <init>(LX2/c;Lw3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX2/c$y;->e:LX2/c;

    .line 2
    .line 3
    iput-object p2, p0, LX2/c$y;->i:Lw3/e;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LX2/c$y;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LX2/c$y;->e:LX2/c;

    invoke-static {v0}, LX2/c;->l(LX2/c;)LX2/a;

    move-result-object v0

    sget-object v1, LX2/a;->DnsFilter:LX2/a;

    if-eq v0, v1, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, LX2/c$y;->e:LX2/c;

    iget-object v1, p0, LX2/c$y;->i:Lw3/e;

    invoke-virtual {v1}, Lw3/e;->a()Lw3/c;

    move-result-object v1

    invoke-static {v0, v1}, LX2/c;->n(LX2/c;Lw3/c;)V

    return-void
.end method
