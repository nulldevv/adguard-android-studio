.class public final Lo2/d0$b$a$a;
.super Lkotlin/jvm/internal/r;
.source "PreferencesCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/d0$b$a;->invoke()V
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
.field public final synthetic e:Lo2/z0;

.field public final synthetic i:Landroid/view/View;

.field public final synthetic j:Z

.field public final synthetic k:Lo2/d0;


# direct methods
.method public constructor <init>(Lo2/z0;Landroid/view/View;ZLo2/d0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/d0$b$a$a;->e:Lo2/z0;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/d0$b$a$a;->i:Landroid/view/View;

    .line 4
    .line 5
    iput-boolean p3, p0, Lo2/d0$b$a$a;->j:Z

    .line 6
    .line 7
    iput-object p4, p0, Lo2/d0$b$a$a;->k:Lo2/d0;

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
    invoke-virtual {p0}, Lo2/d0$b$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 7

    .line 2
    sget-object v0, Lo2/l0;->a:Lo2/l0;

    .line 3
    iget-object v1, p0, Lo2/d0$b$a$a;->e:Lo2/z0;

    .line 4
    iget-object v2, p0, Lo2/d0$b$a$a;->i:Landroid/view/View;

    .line 5
    iget-boolean v3, p0, Lo2/d0$b$a$a;->j:Z

    .line 6
    new-instance v4, Lo2/d0$b$a$a$a;

    iget-object v5, p0, Lo2/d0$b$a$a;->k:Lo2/d0;

    invoke-direct {v4, v3, v5, v2}, Lo2/d0$b$a$a$a;-><init>(ZLo2/d0;Landroid/view/View;)V

    new-instance v5, Lo2/d0$b$a$a$b;

    iget-object v6, p0, Lo2/d0$b$a$a;->k:Lo2/d0;

    invoke-direct {v5, v6}, Lo2/d0$b$a$a$b;-><init>(Lo2/d0;)V

    invoke-virtual/range {v0 .. v5}, Lo2/l0;->b(Lo2/z0;Landroid/view/View;ZLkotlin/jvm/functions/Function1;Lt7/a;)V

    return-void
.end method
