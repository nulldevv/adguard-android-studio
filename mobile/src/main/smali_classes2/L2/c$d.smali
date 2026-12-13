.class public final LL2/c$d;
.super Lkotlin/jvm/internal/r;
.source "DnsFilterViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL2/c;->i(Lo1/b;ILjava/lang/String;)V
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
.field public final synthetic e:LL2/c;

.field public final synthetic i:Lo1/b;

.field public final synthetic j:I

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public constructor <init>(LL2/c;Lo1/b;ILjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL2/c$d;->e:LL2/c;

    .line 2
    .line 3
    iput-object p2, p0, LL2/c$d;->i:Lo1/b;

    .line 4
    .line 5
    iput p3, p0, LL2/c$d;->j:I

    .line 6
    .line 7
    iput-object p4, p0, LL2/c$d;->k:Ljava/lang/String;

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
    invoke-virtual {p0}, LL2/c$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LL2/c$d;->e:LL2/c;

    invoke-static {v0}, LL2/c;->d(LL2/c;)Ly/c;

    move-result-object v0

    iget-object v1, p0, LL2/c$d;->i:Lo1/b;

    iget v2, p0, LL2/c$d;->j:I

    iget-object v3, p0, LL2/c$d;->k:Ljava/lang/String;

    invoke-interface {v0, v1, v2, v3}, Ly/c;->r6(Lo1/b;ILjava/lang/String;)Lo1/b;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, LL2/c$d;->e:LL2/c;

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {v0, v2, v1, v2}, LL2/c;->s(LL2/c;Lw3/c;ILjava/lang/Object;)V

    :cond_0
    return-void
.end method
