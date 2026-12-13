.class public final Lo2/x0$e$a;
.super Lkotlin/jvm/internal/r;
.source "SettingConfirmations.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/x0$e;->invoke()V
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

.field public final synthetic i:Lo2/w0$g;

.field public final synthetic j:Z

.field public final synthetic k:Z

.field public final synthetic l:Lo2/x0;


# direct methods
.method public constructor <init>(Lo2/z0;Lo2/w0$g;ZZLo2/x0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/x0$e$a;->e:Lo2/z0;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/x0$e$a;->i:Lo2/w0$g;

    .line 4
    .line 5
    iput-boolean p3, p0, Lo2/x0$e$a;->j:Z

    .line 6
    .line 7
    iput-boolean p4, p0, Lo2/x0$e$a;->k:Z

    .line 8
    .line 9
    iput-object p5, p0, Lo2/x0$e$a;->l:Lo2/x0;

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
    invoke-virtual {p0}, Lo2/x0$e$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 10

    .line 2
    sget-object v0, Lo2/O;->a:Lo2/O;

    .line 3
    iget-object v1, p0, Lo2/x0$e$a;->e:Lo2/z0;

    .line 4
    iget-object v2, p0, Lo2/x0$e$a;->i:Lo2/w0$g;

    invoke-virtual {v2}, Lo2/w0$g;->b()Ljava/lang/String;

    move-result-object v2

    .line 5
    iget-boolean v3, p0, Lo2/x0$e$a;->j:Z

    .line 6
    iget-boolean v4, p0, Lo2/x0$e$a;->k:Z

    .line 7
    new-instance v5, Lo2/x0$e$a$a;

    iget-object v6, p0, Lo2/x0$e$a;->l:Lo2/x0;

    invoke-direct {v5, v6}, Lo2/x0$e$a$a;-><init>(Lo2/x0;)V

    new-instance v6, Lo2/x0$e$a$b;

    iget-object v7, p0, Lo2/x0$e$a;->l:Lo2/x0;

    iget-object v8, p0, Lo2/x0$e$a;->e:Lo2/z0;

    invoke-direct {v6, v7, v8}, Lo2/x0$e$a$b;-><init>(Lo2/x0;Lo2/z0;)V

    const/16 v8, 0x40

    const/4 v9, 0x0

    const/4 v7, 0x0

    invoke-static/range {v0 .. v9}, Lo2/O;->o(Lo2/O;Lo2/z0;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;Lt7/a;Landroid/view/View;ILjava/lang/Object;)V

    return-void
.end method
