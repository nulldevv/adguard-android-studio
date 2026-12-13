.class public final Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a$c;
.super Lkotlin/jvm/internal/r;
.source "AbstractDialogActivity.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ly4/o;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0007\u001a\u00020\u0006\"\u000e\u0008\u0000\u0010\u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u0000\"\u000e\u0008\u0001\u0010\u0003*\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\n\u00a2\u0006\u0004\u0008\u0007\u0010\u0008"
    }
    d2 = {
        "Ly4/d;",
        "D",
        "LI4/a;",
        "VM",
        "Ly4/o;",
        "requestResult",
        "Le7/E;",
        "a",
        "(Ly4/o;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a<",
            "TD;TVM;>;"
        }
    .end annotation
.end field

.field public final synthetic i:Ly4/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TD;"
        }
    .end annotation
.end field

.field public final synthetic j:Lg5/b$a;


# direct methods
.method public constructor <init>(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;Ly4/d;Lg5/b$a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a<",
            "TD;TVM;>;TD;",
            "Lg5/b$a;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a$c;->e:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a$c;->i:Ly4/d;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a$c;->j:Lg5/b$a;

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Ly4/o;)V
    .locals 3

    .line 1
    const-string v0, "requestResult"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a$c;->e:Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a;->W()LI4/a;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v0}, LI4/a;->f()Ly4/d$e;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    if-eqz v0, :cond_0

    .line 17
    .line 18
    iget-object v1, p0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a$c;->i:Ly4/d;

    .line 19
    .line 20
    iget-object v2, p0, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a$c;->j:Lg5/b$a;

    .line 21
    .line 22
    invoke-interface {v0, v1, v2, p1}, Ly4/d$e;->a(Ly4/d;Lg5/b$a;Ly4/o;)V

    .line 23
    .line 24
    .line 25
    :cond_0
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ly4/o;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/a$c;->a(Ly4/o;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
