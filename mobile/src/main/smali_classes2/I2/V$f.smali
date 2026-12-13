.class public final LI2/V$f;
.super Lkotlin/jvm/internal/r;
.source "ProxyServerViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/V;->i(LI0/c;)V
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
.field public final synthetic e:LI2/V;

.field public final synthetic i:LI0/c;


# direct methods
.method public constructor <init>(LI2/V;LI0/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/V$f;->e:LI2/V;

    .line 2
    .line 3
    iput-object p2, p0, LI2/V$f;->i:LI0/c;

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
    invoke-virtual {p0}, LI2/V$f;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, LI2/V$f;->e:LI2/V;

    invoke-static {v0}, LI2/V;->a(LI2/V;)LI0/d;

    move-result-object v0

    iget-object v1, p0, LI2/V$f;->i:LI0/c;

    invoke-virtual {v1}, LI0/c;->e()Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, LI0/d;->w1(Ljava/lang/Integer;)V

    .line 3
    iget-object v0, p0, LI2/V$f;->e:LI2/V;

    invoke-static {v0}, LI2/V;->b(LI2/V;)V

    return-void
.end method
