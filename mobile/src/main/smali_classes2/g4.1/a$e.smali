.class public final Lg4/a$e;
.super Lkotlin/jvm/internal/r;
.source "PreferencesAdapterBootstrapDecorator.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg4/a;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "<anonymous>",
        "",
        "invoke",
        "()Ljava/lang/Boolean;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final synthetic e:Lg4/a;

.field public final synthetic i:Le4/c;

.field public final synthetic j:Ljava/lang/Boolean;


# direct methods
.method public constructor <init>(Lg4/a;Le4/c;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg4/a$e;->e:Lg4/a;

    .line 2
    .line 3
    iput-object p2, p0, Lg4/a$e;->i:Le4/c;

    .line 4
    .line 5
    iput-object p3, p0, Lg4/a$e;->j:Ljava/lang/Boolean;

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
.method public final invoke()Ljava/lang/Boolean;
    .locals 3

    .line 1
    iget-object v0, p0, Lg4/a$e;->e:Lg4/a;

    invoke-static {v0}, Lg4/a;->u(Lg4/a;)Lo4/b;

    move-result-object v0

    iget-object v1, p0, Lg4/a$e;->i:Le4/c;

    iget-object v2, p0, Lg4/a$e;->j:Ljava/lang/Boolean;

    invoke-interface {v0, v1, v2}, Lo4/b;->s(Le4/c;Ljava/lang/Boolean;)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 2
    invoke-virtual {p0}, Lg4/a$e;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
