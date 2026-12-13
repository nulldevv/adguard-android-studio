.class public final LX1/b$c;
.super Lkotlin/jvm/internal/r;
.source "TvLicenseOrTrialExpiredViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX1/b;->i()V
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
.field public final synthetic e:LX1/b;


# direct methods
.method public constructor <init>(LX1/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX1/b$c;->e:LX1/b;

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
    invoke-virtual {p0}, LX1/b$c;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 1

    .line 2
    iget-object v0, p0, LX1/b$c;->e:LX1/b;

    invoke-static {v0}, LX1/b;->c(LX1/b;)LN0/g;

    move-result-object v0

    invoke-virtual {v0}, LN0/g;->d1()V

    .line 3
    iget-object v0, p0, LX1/b$c;->e:LX1/b;

    invoke-static {v0}, LX1/b;->b(LX1/b;)LE0/a;

    move-result-object v0

    invoke-interface {v0}, LE0/a;->B0()LH0/i;

    return-void
.end method
