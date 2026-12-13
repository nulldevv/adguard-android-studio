.class public final Lb2/b$c;
.super Lkotlin/jvm/internal/r;
.source "TvAdBlockingViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/b;->d(Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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
.field public final synthetic e:Lb2/b;

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(Lb2/b;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/b$c;->e:Lb2/b;

    .line 2
    .line 3
    iput-boolean p2, p0, Lb2/b$c;->i:Z

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb2/b$c;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    iget-object v0, p0, Lb2/b$c;->e:Lb2/b;

    invoke-static {v0}, Lb2/b;->a(Lb2/b;)Lcom/adguard/android/management/filtering/a;

    move-result-object v0

    iget-boolean v1, p0, Lb2/b$c;->i:Z

    invoke-interface {v0, v1}, Lcom/adguard/android/management/filtering/a;->N0(Z)V

    return-void
.end method
