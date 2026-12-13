.class public final Lo2/x0$b$a;
.super Lkotlin/jvm/internal/r;
.source "SettingConfirmations.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/x0$b;->invoke()V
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
.field public final synthetic e:Lp1/d;

.field public final synthetic i:Lo2/z0;

.field public final synthetic j:Lo2/x0;

.field public final synthetic k:Ljava/lang/String;

.field public final synthetic l:I


# direct methods
.method public constructor <init>(Lp1/d;Lo2/z0;Lo2/x0;Ljava/lang/String;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/x0$b$a;->e:Lp1/d;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/x0$b$a;->i:Lo2/z0;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/x0$b$a;->j:Lo2/x0;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/x0$b$a;->k:Ljava/lang/String;

    .line 8
    .line 9
    iput p5, p0, Lo2/x0$b$a;->l:I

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
    invoke-virtual {p0}, Lo2/x0$b$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 13

    .line 2
    iget-object v0, p0, Lo2/x0$b$a;->e:Lp1/d;

    if-nez v0, :cond_0

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lo2/x0$b$a;->i:Lo2/z0;

    invoke-interface {v0}, Lo2/z0;->k()Landroid/app/Activity;

    move-result-object v0

    if-nez v0, :cond_1

    return-void

    .line 4
    :cond_1
    iget-object v1, p0, Lo2/x0$b$a;->i:Lo2/z0;

    invoke-interface {v1}, Lo2/z0;->i()Landroid/view/View;

    move-result-object v7

    if-nez v7, :cond_2

    return-void

    .line 5
    :cond_2
    iget-object v2, p0, Lo2/x0$b$a;->j:Lo2/x0;

    .line 6
    new-instance v3, LC5/c;

    invoke-direct {v3, v0}, LC5/c;-><init>(Ljava/lang/Object;)V

    .line 7
    iget-object v0, p0, Lo2/x0$b$a;->e:Lp1/d;

    invoke-static {v0}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    .line 8
    iget-object v5, p0, Lo2/x0$b$a;->k:Ljava/lang/String;

    .line 9
    iget-object v0, p0, Lo2/x0$b$a;->j:Lo2/x0;

    invoke-static {v0}, Lo2/x0;->f(Lo2/x0;)Lp0/a;

    move-result-object v6

    .line 10
    sget-object v8, Lo2/x0$b$a$a;->e:Lo2/x0$b$a$a;

    sget-object v9, Lo2/x0$b$a$b;->e:Lo2/x0$b$a$b;

    new-instance v10, Lo2/x0$b$a$c;

    iget-object v0, p0, Lo2/x0$b$a;->j:Lo2/x0;

    iget v1, p0, Lo2/x0$b$a;->l:I

    iget-object v11, p0, Lo2/x0$b$a;->e:Lp1/d;

    iget-object v12, p0, Lo2/x0$b$a;->i:Lo2/z0;

    invoke-direct {v10, v0, v1, v11, v12}, Lo2/x0$b$a$c;-><init>(Lo2/x0;ILp1/d;Lo2/z0;)V

    invoke-static/range {v2 .. v10}, Lu2/g;->e(Lu2/f;LC5/c;Ljava/util/List;Ljava/lang/String;Lp0/a;Landroid/view/View;Lt7/a;Lt7/a;Lt7/a;)V

    return-void
.end method
