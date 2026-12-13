.class public final LL2/e$d;
.super Lkotlin/jvm/internal/r;
.source "DnsProviderDetailsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LL2/e;->j(Lw3/e;)V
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
.field public final synthetic e:LL2/e;

.field public final synthetic i:Lw3/e;


# direct methods
.method public constructor <init>(LL2/e;Lw3/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LL2/e$d;->e:LL2/e;

    .line 2
    .line 3
    iput-object p2, p0, LL2/e$d;->i:Lw3/e;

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
    invoke-virtual {p0}, LL2/e$d;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, LL2/e$d;->e:LL2/e;

    invoke-static {v0}, LL2/e;->c(LL2/e;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    .line 3
    iget-object v1, p0, LL2/e$d;->e:LL2/e;

    iget-object v2, p0, LL2/e$d;->i:Lw3/e;

    invoke-virtual {v2}, Lw3/e;->a()Lw3/c;

    move-result-object v2

    invoke-static {v1, v0, v2}, LL2/e;->e(LL2/e;ILw3/c;)V

    :cond_0
    return-void
.end method
