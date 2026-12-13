.class public final Lb2/a$f;
.super Lkotlin/jvm/internal/r;
.source "TvAboutLicenseViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/a;->j()V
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
.field public final synthetic e:Lb2/a;


# direct methods
.method public constructor <init>(Lb2/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/a$f;->e:Lb2/a;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb2/a$f;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 6

    .line 2
    iget-object v0, p0, Lb2/a$f;->e:Lb2/a;

    invoke-static {v0}, Lb2/a;->b(Lb2/a;)LE0/a;

    move-result-object v0

    invoke-interface {v0}, LE0/a;->L1()LH0/i;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lb2/a$f;->e:Lb2/a;

    invoke-virtual {v1}, Lb2/a;->f()Lc4/h;

    move-result-object v1

    iget-object v2, p0, Lb2/a$f;->e:Lb2/a;

    invoke-static {v2, v0}, Lb2/a;->c(Lb2/a;LH0/i;)Lb2/a$c;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    .line 4
    iget-object v0, p0, Lb2/a$f;->e:Lb2/a;

    invoke-static {v0}, Lb2/a;->b(Lb2/a;)LE0/a;

    move-result-object v0

    .line 5
    sget-object v1, LE0/a$a$b$b;->a:LE0/a$a$b$b;

    .line 6
    new-instance v2, LE0/a$e$c;

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct {v2, v5, v3, v4}, LE0/a$e$c;-><init>(IILkotlin/jvm/internal/h;)V

    .line 7
    invoke-interface {v0, v1, v2}, LE0/a;->Y0(LE0/a$a;LE0/a$e;)LH0/i;

    move-result-object v0

    .line 8
    iget-object v1, p0, Lb2/a$f;->e:Lb2/a;

    invoke-virtual {v1}, Lb2/a;->f()Lc4/h;

    move-result-object v1

    iget-object v2, p0, Lb2/a$f;->e:Lb2/a;

    invoke-static {v2, v0}, Lb2/a;->c(Lb2/a;LH0/i;)Lb2/a$c;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
