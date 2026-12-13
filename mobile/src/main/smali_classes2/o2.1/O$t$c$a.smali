.class public final Lo2/O$t$c$a;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingActions.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O$t$c;->b(LD4/s;)V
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
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u00020\u0001\"\u0004\u0008\u0000\u0010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "T",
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
.field public final synthetic e:LC5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/c<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic i:Lo2/O$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lo2/O$b<",
            "TT;>;"
        }
    .end annotation
.end field

.field public final synthetic j:Ly4/b;

.field public final synthetic k:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Landroid/app/Activity;


# direct methods
.method public constructor <init>(LC5/c;Lo2/O$b;Ly4/b;Lt7/a;Landroid/app/Activity;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC5/c<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Lo2/O$b<",
            "TT;>;",
            "Ly4/b;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Landroid/app/Activity;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/O$t$c$a;->e:LC5/c;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/O$t$c$a;->i:Lo2/O$b;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/O$t$c$a;->j:Ly4/b;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/O$t$c$a;->k:Lt7/a;

    .line 8
    .line 9
    iput-object p5, p0, Lo2/O$t$c$a;->l:Landroid/app/Activity;

    .line 10
    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 13
    .line 14
    .line 15
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/O$t$c$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 9

    .line 2
    iget-object v0, p0, Lo2/O$t$c$a;->e:LC5/c;

    invoke-virtual {v0}, LC5/c;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->getTrimmedText()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    :goto_0
    move-object v2, v0

    goto :goto_2

    :cond_1
    :goto_1
    const-string v0, ""

    goto :goto_0

    .line 3
    :goto_2
    sget-object v1, Lo2/O;->a:Lo2/O;

    iget-object v0, p0, Lo2/O$t$c$a;->i:Lo2/O$b;

    invoke-virtual {v0}, Lo2/O$b;->e()Lkotlin/jvm/functions/Function1;

    move-result-object v3

    iget-object v0, p0, Lo2/O$t$c$a;->i:Lo2/O$b;

    invoke-virtual {v0}, Lo2/O$b;->g()Lkotlin/jvm/functions/Function1;

    move-result-object v4

    iget-object v5, p0, Lo2/O$t$c$a;->e:LC5/c;

    iget-object v6, p0, Lo2/O$t$c$a;->j:Ly4/b;

    iget-object v7, p0, Lo2/O$t$c$a;->k:Lt7/a;

    iget-object v8, p0, Lo2/O$t$c$a;->l:Landroid/app/Activity;

    invoke-static/range {v1 .. v8}, Lo2/O;->c(Lo2/O;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;LC5/c;Ly4/b;Lt7/a;Landroid/content/Context;)V

    return-void
.end method
