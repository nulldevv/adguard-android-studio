.class public final Lo2/x0$b$a$c$a;
.super Lkotlin/jvm/internal/r;
.source "SettingConfirmations.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/x0$b$a$c;->invoke()V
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

.field public final synthetic j:Lp1/d;

.field public final synthetic k:Lo2/z0;


# direct methods
.method public constructor <init>(Lo2/x0;ILp1/d;Lo2/z0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/x0$b$a$c$a;->e:Lo2/x0;

    .line 2
    .line 3
    iput p2, p0, Lo2/x0$b$a$c$a;->i:I

    .line 4
    .line 5
    iput-object p3, p0, Lo2/x0$b$a$c$a;->j:Lp1/d;

    .line 6
    .line 7
    iput-object p4, p0, Lo2/x0$b$a$c$a;->k:Lo2/z0;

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
    invoke-virtual {p0}, Lo2/x0$b$a$c$a;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    :try_start_0
    iget-object v0, p0, Lo2/x0$b$a$c$a;->e:Lo2/x0;

    invoke-static {v0}, Lo2/x0;->c(Lo2/x0;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget v1, p0, Lo2/x0$b$a$c$a;->i:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-static {v1}, Lf7/q;->e(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->L9(Ljava/util/List;)V

    .line 3
    iget-object v0, p0, Lo2/x0$b$a$c$a;->e:Lo2/x0;

    invoke-static {v0}, Lo2/x0;->c(Lo2/x0;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, Lo2/x0$b$a$c$a;->j:Lp1/d;

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Lcom/adguard/android/management/filtering/a;->Y9(Lp1/d;Z)V

    .line 4
    iget-object v0, p0, Lo2/x0$b$a$c$a;->e:Lo2/x0;

    invoke-static {v0}, Lo2/x0;->i(Lo2/x0;)Lm3/N;

    move-result-object v0

    invoke-interface {v0}, Lm3/N;->a()Lm3/L;

    move-result-object v0

    new-instance v1, Lo2/x0$b$a$c$a$a;

    iget v2, p0, Lo2/x0$b$a$c$a;->i:I

    iget-object v3, p0, Lo2/x0$b$a$c$a;->k:Lo2/z0;

    invoke-direct {v1, v2, v3}, Lo2/x0$b$a$c$a$a;-><init>(ILo2/z0;)V

    invoke-static {v0, v1}, Lm3/M;->a(Lm3/L;Lt7/a;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 5
    iget-object v1, p0, Lo2/x0$b$a$c$a;->e:Lo2/x0;

    invoke-static {v1}, Lo2/x0;->i(Lo2/x0;)Lm3/N;

    move-result-object v1

    invoke-interface {v1}, Lm3/N;->a()Lm3/L;

    move-result-object v1

    new-instance v2, Lo2/x0$b$a$c$a$b;

    iget v3, p0, Lo2/x0$b$a$c$a;->i:I

    iget-object v4, p0, Lo2/x0$b$a$c$a;->k:Lo2/z0;

    invoke-direct {v2, v0, v3, v4}, Lo2/x0$b$a$c$a$b;-><init>(Ljava/lang/Throwable;ILo2/z0;)V

    invoke-static {v1, v2}, Lm3/M;->a(Lm3/L;Lt7/a;)V

    :goto_0
    return-void
.end method
