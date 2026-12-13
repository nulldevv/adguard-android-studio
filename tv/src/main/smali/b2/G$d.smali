.class public final Lb2/G$d;
.super Lkotlin/jvm/internal/r;
.source "TvUserRulesViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/G;->i(Ljava/lang/String;ZLc2/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lb2/G$d$a;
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

.field public final synthetic i:Z

.field public final synthetic j:Lb2/G;

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lc2/a;ZLb2/G;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/G$d;->e:Lc2/a;

    .line 2
    .line 3
    iput-boolean p2, p0, Lb2/G$d;->i:Z

    .line 4
    .line 5
    iput-object p3, p0, Lb2/G$d;->j:Lb2/G;

    .line 6
    .line 7
    iput-object p4, p0, Lb2/G$d;->k:Ljava/lang/String;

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
    invoke-virtual {p0}, Lb2/G$d;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lb2/G$d;->e:Lc2/a;

    sget-object v1, Lb2/G$d$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-boolean v0, p0, Lb2/G$d;->i:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lb2/G$d;->j:Lb2/G;

    invoke-static {v0}, Lb2/G;->a(Lb2/G;)Lw/b;

    move-result-object v0

    iget-object v1, p0, Lb2/G$d;->k:Ljava/lang/String;

    invoke-interface {v0, v1}, Lw/b;->H(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lb2/G$d;->j:Lb2/G;

    invoke-static {v0}, Lb2/G;->a(Lb2/G;)Lw/b;

    move-result-object v0

    iget-object v1, p0, Lb2/G$d;->k:Ljava/lang/String;

    invoke-interface {v0, v1}, Lw/b;->D(Ljava/lang/String;)V

    goto :goto_0

    .line 4
    :cond_2
    iget-boolean v0, p0, Lb2/G$d;->i:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, Lb2/G$d;->j:Lb2/G;

    invoke-static {v0}, Lb2/G;->b(Lb2/G;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, Lb2/G$d;->k:Ljava/lang/String;

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->H(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    iget-object v0, p0, Lb2/G$d;->j:Lb2/G;

    invoke-static {v0}, Lb2/G;->b(Lb2/G;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-object v1, p0, Lb2/G$d;->k:Ljava/lang/String;

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->D(Ljava/lang/String;)V

    :goto_0
    return-void
.end method
