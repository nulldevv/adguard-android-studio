.class public final Lj3/a$f;
.super Lkotlin/jvm/internal/r;
.source "PreferencesAdapterBootstrapDecorator.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj3/a;->i(Lh3/c;Lt4/e;Lkotlin/jvm/functions/Function1;)Lt4/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "TT;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u0004\u0018\u00018\u0000\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lt4/e;",
        "T",
        "a",
        "()Lt4/e;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lj3/a;

.field public final synthetic i:Lh3/c;

.field public final synthetic j:Lt4/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public final synthetic k:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Integer;",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lj3/a;Lh3/c;Lt4/e;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj3/a;",
            "Lh3/c;",
            "TT;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Integer;",
            "+TT;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lj3/a$f;->e:Lj3/a;

    .line 2
    .line 3
    iput-object p2, p0, Lj3/a$f;->i:Lh3/c;

    .line 4
    .line 5
    iput-object p3, p0, Lj3/a$f;->j:Lt4/e;

    .line 6
    .line 7
    iput-object p4, p0, Lj3/a$f;->k:Lkotlin/jvm/functions/Function1;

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
.method public final a()Lt4/e;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lj3/a$f;->e:Lj3/a;

    .line 2
    .line 3
    invoke-static {v0}, Lj3/a;->u(Lj3/a;)Lr3/b;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lj3/a$f;->i:Lh3/c;

    .line 8
    .line 9
    iget-object v2, p0, Lj3/a$f;->j:Lt4/e;

    .line 10
    .line 11
    iget-object v3, p0, Lj3/a$f;->k:Lkotlin/jvm/functions/Function1;

    .line 12
    .line 13
    invoke-interface {v0, v1, v2, v3}, Lr3/b;->i(Lh3/c;Lt4/e;Lkotlin/jvm/functions/Function1;)Lt4/e;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lj3/a$f;->a()Lt4/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
