.class public final Lb2/x$a;
.super Lkotlin/jvm/internal/r;
.source "TvLogInLicenseKeyViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/x;->b(Ljava/lang/String;)V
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
.field public final synthetic e:Lb2/x;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lb2/x;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/x$a;->e:Lb2/x;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/x$a;->i:Ljava/lang/String;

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
    invoke-virtual {p0}, Lb2/x$a;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lb2/x$a;->e:Lb2/x;

    invoke-virtual {v0}, Lb2/x;->c()Lc4/h;

    move-result-object v0

    iget-object v1, p0, Lb2/x$a;->e:Lb2/x;

    invoke-static {v1}, Lb2/x;->a(Lb2/x;)LE0/a;

    move-result-object v1

    iget-object v2, p0, Lb2/x$a;->i:Ljava/lang/String;

    invoke-interface {v1, v2}, LE0/a;->O(Ljava/lang/String;)LH0/d;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroidx/lifecycle/MutableLiveData;->postValue(Ljava/lang/Object;)V

    return-void
.end method
