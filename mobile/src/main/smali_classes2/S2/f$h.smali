.class public final LS2/f$h;
.super Lkotlin/jvm/internal/r;
.source "ProxyServerEditViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/f;->k(LI0/c;Z)V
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
.field public final synthetic e:LS2/f;

.field public final synthetic i:LI0/c;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(LS2/f;LI0/c;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/f$h;->e:LS2/f;

    .line 2
    .line 3
    iput-object p2, p0, LS2/f$h;->i:LI0/c;

    .line 4
    .line 5
    iput-boolean p3, p0, LS2/f$h;->j:Z

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LS2/f$h;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LS2/f$h;->e:LS2/f;

    invoke-static {v0}, LS2/f;->a(LS2/f;)LI0/d;

    move-result-object v0

    iget-object v1, p0, LS2/f$h;->i:LI0/c;

    iget-boolean v2, p0, LS2/f$h;->j:Z

    invoke-interface {v0, v1, v2}, LI0/d;->E7(LI0/c;Z)V

    return-void
.end method
