.class public final Lo2/O$s$a;
.super Lkotlin/jvm/internal/r;
.source "LowLevelSettingActions.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/O$s;->invoke()V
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
.field public final synthetic e:Lo2/O$e;

.field public final synthetic i:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic j:Ly4/b;

.field public final synthetic k:LC5/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LC5/c<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;"
        }
    .end annotation
.end field

.field public final synthetic l:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lo2/O$e;Lt7/a;Ly4/b;LC5/c;Landroid/content/Context;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lo2/O$e;",
            "Lt7/a<",
            "Le7/E;",
            ">;",
            "Ly4/b;",
            "LC5/c<",
            "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lo2/O$s$a;->e:Lo2/O$e;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/O$s$a;->i:Lt7/a;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/O$s$a;->j:Ly4/b;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/O$s$a;->k:LC5/c;

    .line 8
    .line 9
    iput-object p5, p0, Lo2/O$s$a;->l:Landroid/content/Context;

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
    invoke-virtual {p0}, Lo2/O$s$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Lo2/O$s$a;->e:Lo2/O$e;

    if-nez v0, :cond_1

    .line 3
    iget-object v0, p0, Lo2/O$s$a;->i:Lt7/a;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 4
    :cond_0
    iget-object v0, p0, Lo2/O$s$a;->j:Ly4/b;

    invoke-interface {v0}, Ly4/d;->dismiss()V

    goto :goto_0

    .line 5
    :cond_1
    iget-object v0, p0, Lo2/O$s$a;->k:LC5/c;

    invoke-virtual {v0}, LC5/c;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;

    if-eqz v0, :cond_2

    iget-object v1, p0, Lo2/O$s$a;->l:Landroid/content/Context;

    iget-object v2, p0, Lo2/O$s$a;->e:Lo2/O$e;

    invoke-virtual {v2}, Lo2/O$e;->b()I

    move-result v2

    iget-object v3, p0, Lo2/O$s$a;->e:Lo2/O$e;

    invoke-virtual {v3}, Lo2/O$e;->a()Ljava/util/List;

    move-result-object v3

    const/4 v4, 0x0

    .line 6
    new-array v4, v4, [Ljava/lang/Object;

    invoke-interface {v3, v4}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v3

    .line 7
    array-length v4, v3

    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Landroid/content/Context;->getString(I[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "getString(...)"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;->z(Ljava/lang/CharSequence;I)V

    :cond_2
    :goto_0
    return-void
.end method
