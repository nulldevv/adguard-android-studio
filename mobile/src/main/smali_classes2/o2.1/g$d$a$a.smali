.class public final Lo2/g$d$a$a;
.super Lkotlin/jvm/internal/r;
.source "AutomationSettingsCatalog.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/g$d$a;->invoke()V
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

.field public final synthetic i:Lo2/g;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Landroid/view/View;


# direct methods
.method public constructor <init>(Lo2/z0;Lo2/g;Ljava/lang/String;Landroid/view/View;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/g$d$a$a;->e:Lo2/z0;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/g$d$a$a;->i:Lo2/g;

    .line 4
    .line 5
    iput-object p3, p0, Lo2/g$d$a$a;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/g$d$a$a;->k:Landroid/view/View;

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
    invoke-virtual {p0}, Lo2/g$d$a$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    sget-object v0, Lo2/d;->a:Lo2/d;

    iget-object v1, p0, Lo2/g$d$a$a;->e:Lo2/z0;

    iget-object v2, p0, Lo2/g$d$a$a;->i:Lo2/g;

    invoke-static {v2}, Lo2/g;->c(Lo2/g;)Lm/b;

    move-result-object v2

    iget-object v3, p0, Lo2/g$d$a$a;->j:Ljava/lang/String;

    iget-object v4, p0, Lo2/g$d$a$a;->k:Landroid/view/View;

    invoke-virtual {v0, v1, v2, v3, v4}, Lo2/d;->c(Lo2/z0;Lm/b;Ljava/lang/String;Landroid/view/View;)V

    return-void
.end method
