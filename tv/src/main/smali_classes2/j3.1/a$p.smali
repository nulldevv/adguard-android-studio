.class public final Lj3/a$p;
.super Lkotlin/jvm/internal/r;
.source "PreferencesAdapterBootstrapDecorator.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj3/a;->s(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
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
        "\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002\"\u0008\u0008\u0000\u0010\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "T",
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
.field public final synthetic e:Lj3/a;

.field public final synthetic i:Lh3/c;

.field public final synthetic j:Ljava/lang/Object;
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
            "TT;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lj3/a;Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj3/a;",
            "Lh3/c;",
            "TT;",
            "Lkotlin/jvm/functions/Function1<",
            "-TT;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lj3/a$p;->e:Lj3/a;

    .line 2
    .line 3
    iput-object p2, p0, Lj3/a$p;->i:Lh3/c;

    .line 4
    .line 5
    iput-object p3, p0, Lj3/a$p;->j:Ljava/lang/Object;

    .line 6
    .line 7
    iput-object p4, p0, Lj3/a$p;->k:Lkotlin/jvm/functions/Function1;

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
    invoke-virtual {p0}, Lj3/a$p;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, Lj3/a$p;->e:Lj3/a;

    invoke-static {v0}, Lj3/a;->u(Lj3/a;)Lr3/b;

    move-result-object v0

    iget-object v1, p0, Lj3/a$p;->i:Lh3/c;

    iget-object v2, p0, Lj3/a$p;->j:Ljava/lang/Object;

    iget-object v3, p0, Lj3/a$p;->k:Lkotlin/jvm/functions/Function1;

    invoke-interface {v0, v1, v2, v3}, Lr3/b;->s(Lh3/c;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method
