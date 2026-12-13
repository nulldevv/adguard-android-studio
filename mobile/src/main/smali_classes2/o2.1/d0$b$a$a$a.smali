.class public final Lo2/d0$b$a$a$a;
.super Lkotlin/jvm/internal/r;
.source "PreferencesCatalog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/d0$b$a$a;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Boolean;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "neverAskAgain",
        "Le7/E;",
        "a",
        "(Ljava/lang/Boolean;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Z

.field public final synthetic i:Lo2/d0;

.field public final synthetic j:Landroid/view/View;


# direct methods
.method public constructor <init>(ZLo2/d0;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lo2/d0$b$a$a$a;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, Lo2/d0$b$a$a$a;->i:Lo2/d0;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/d0$b$a$a$a;->j:Landroid/view/View;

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
.method public final a(Ljava/lang/Boolean;)V
    .locals 5

    .line 1
    sget-object v0, Lo2/o;->a:Lo2/o;

    .line 2
    .line 3
    invoke-virtual {v0}, Lo2/o;->b()Lm3/L;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    new-instance v1, Lo2/d0$b$a$a$a$a;

    .line 8
    .line 9
    iget-boolean v2, p0, Lo2/d0$b$a$a$a;->e:Z

    .line 10
    .line 11
    iget-object v3, p0, Lo2/d0$b$a$a$a;->i:Lo2/d0;

    .line 12
    .line 13
    iget-object v4, p0, Lo2/d0$b$a$a$a;->j:Landroid/view/View;

    .line 14
    .line 15
    invoke-direct {v1, v2, v3, p1, v4}, Lo2/d0$b$a$a$a$a;-><init>(ZLo2/d0;Ljava/lang/Boolean;Landroid/view/View;)V

    .line 16
    .line 17
    .line 18
    invoke-interface {v0, v1}, Lm3/P;->d(Lt7/a;)V

    .line 19
    .line 20
    .line 21
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lo2/d0$b$a$a$a;->a(Ljava/lang/Boolean;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
