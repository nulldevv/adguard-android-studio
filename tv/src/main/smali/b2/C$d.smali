.class public final Lb2/C$d;
.super Lkotlin/jvm/internal/r;
.source "TvRemoveUserRuleViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/C;->i(Ljava/lang/String;Lc2/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/C$d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lm6/E;",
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
.field public final synthetic e:Lc2/a;

.field public final synthetic i:Lb2/C;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc2/a;Lb2/C;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/C$d;->e:Lc2/a;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/C$d;->i:Lb2/C;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/C$d;->j:Ljava/lang/String;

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
    invoke-virtual {p0}, Lb2/C$d;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lb2/C$d;->e:Lc2/a;

    sget-object v1, Lb2/C$d$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lb2/C$d;->i:Lb2/C;

    invoke-static {v0}, Lb2/C;->a(Lb2/C;)Lw/b;

    move-result-object v0

    iget-object v1, p0, Lb2/C$d;->j:Ljava/lang/String;

    invoke-interface {v0, v1}, Lw/b;->j0(Ljava/lang/String;)V

    goto :goto_0

    .line 4
    :cond_1
    iget-object v0, p0, Lb2/C$d;->i:Lb2/C;

    invoke-static {v0}, Lb2/C;->b(Lb2/C;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, Lb2/C$d;->j:Ljava/lang/String;

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->j0(Ljava/lang/String;)V

    .line 5
    :goto_0
    iget-object v0, p0, Lb2/C$d;->i:Lb2/C;

    iget-object v1, p0, Lb2/C$d;->e:Lc2/a;

    invoke-static {v0, v1}, Lb2/C;->c(Lb2/C;Lc2/a;)V

    return-void
.end method
