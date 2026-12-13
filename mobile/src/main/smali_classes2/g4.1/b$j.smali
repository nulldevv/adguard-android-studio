.class public final Lg4/b$j;
.super Lkotlin/jvm/internal/r;
.source "UserFileSystemAdapterBootstrapDecoratorAndroidImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg4/b;->r(Ll4/e;)Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Ljava/util/List<",
        "+",
        "Ll4/e;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "",
        "Ll4/e;",
        "invoke",
        "()Ljava/util/List;",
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
.field public final synthetic e:Lg4/b;

.field public final synthetic i:Ll4/e;


# direct methods
.method public constructor <init>(Lg4/b;Ll4/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lg4/b$j;->e:Lg4/b;

    .line 2
    .line 3
    iput-object p2, p0, Lg4/b$j;->i:Ll4/e;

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
    invoke-virtual {p0}, Lg4/b$j;->invoke()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final invoke()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ll4/e;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lg4/b$j;->e:Lg4/b;

    invoke-virtual {v0}, Lg4/c;->z()Lq4/a;

    move-result-object v0

    iget-object v1, p0, Lg4/b$j;->i:Ll4/e;

    invoke-interface {v0, v1}, Ll4/c;->r(Ll4/e;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method
