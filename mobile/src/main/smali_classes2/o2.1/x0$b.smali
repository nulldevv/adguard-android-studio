.class public final Lo2/x0$b;
.super Lkotlin/jvm/internal/r;
.source "SettingConfirmations.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/x0;->l(ILo2/z0;)V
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
.field public final synthetic e:Lo2/x0;

.field public final synthetic i:I

.field public final synthetic j:Lo2/z0;


# direct methods
.method public constructor <init>(Lo2/x0;ILo2/z0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/x0$b;->e:Lo2/x0;

    .line 2
    .line 3
    iput p2, p0, Lo2/x0$b;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Lo2/x0$b;->j:Lo2/z0;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lo2/x0$b;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 8

    .line 2
    iget-object v0, p0, Lo2/x0$b;->e:Lo2/x0;

    invoke-static {v0}, Lo2/x0;->c(Lo2/x0;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget v1, p0, Lo2/x0$b;->i:I

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->L3(I)Lp1/d;

    move-result-object v3

    .line 3
    iget-object v0, p0, Lo2/x0$b;->e:Lo2/x0;

    invoke-static {v0}, Lo2/x0;->e(Lo2/x0;)LD1/h;

    move-result-object v0

    invoke-interface {v0}, LD1/h;->i()Ljava/lang/String;

    move-result-object v6

    .line 4
    iget-object v0, p0, Lo2/x0$b;->e:Lo2/x0;

    invoke-static {v0}, Lo2/x0;->i(Lo2/x0;)Lm3/N;

    move-result-object v0

    invoke-interface {v0}, Lm3/N;->a()Lm3/L;

    move-result-object v0

    new-instance v1, Lo2/x0$b$a;

    iget-object v4, p0, Lo2/x0$b;->j:Lo2/z0;

    iget-object v5, p0, Lo2/x0$b;->e:Lo2/x0;

    iget v7, p0, Lo2/x0$b;->i:I

    move-object v2, v1

    invoke-direct/range {v2 .. v7}, Lo2/x0$b$a;-><init>(Lp1/d;Lo2/z0;Lo2/x0;Ljava/lang/String;I)V

    invoke-static {v0, v1}, Lm3/M;->a(Lm3/L;Lt7/a;)V

    return-void
.end method
