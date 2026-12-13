.class public final LC/h$g;
.super Lkotlin/jvm/internal/r;
.source "ExtensionsManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC/h;->z()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/n<",
        "+",
        "LC/f;",
        "+",
        "Ljava/lang/Boolean;",
        ">;>;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Le7/n;",
        "LC/f;",
        "",
        "invoke",
        "()Le7/n;",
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
.field public final synthetic e:LC/h;

.field public final synthetic i:LC/h$d;

.field public final synthetic j:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LC/h;LC/h$d;Ljava/util/HashMap;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LC/h;",
            "LC/h$d;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LC/h$g;->e:LC/h;

    .line 2
    .line 3
    iput-object p2, p0, LC/h$g;->i:LC/h$d;

    .line 4
    .line 5
    iput-object p3, p0, LC/h$g;->j:Ljava/util/HashMap;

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
.method public final invoke()Le7/n;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Le7/n<",
            "LC/f;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, LC/h$g;->e:LC/h;

    iget-object v1, p0, LC/h$g;->i:LC/h$d;

    invoke-virtual {v1}, LC/h$d;->d()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LC/h$g;->i:LC/h$d;

    invoke-virtual {v2}, LC/h$d;->c()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LC/h$g;->i:LC/h$d;

    invoke-virtual {v3}, LC/h$d;->a()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, LC/h$g;->i:LC/h$d;

    invoke-virtual {v4}, LC/h$d;->b()Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v1, v2, v3, v4}, LC/h;->O2(LC/h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LC/b$c;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 3
    iget-object v1, p0, LC/h$g;->j:Ljava/util/HashMap;

    iget-object v2, p0, LC/h$g;->i:LC/h$d;

    invoke-virtual {v2}, LC/h$d;->b()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, LC/b$c;->a()LC/b$b;

    move-result-object v3

    sget-object v4, LC/b$b;->AllOkay:LC/b$b;

    if-ne v3, v4, :cond_1

    invoke-virtual {v0}, LC/b$c;->b()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v0}, LN8/o;->y(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x0

    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    :cond_2
    iget-object v0, p0, LC/h$g;->j:Ljava/util/HashMap;

    new-instance v1, LC/f;

    invoke-direct {v1, v0}, LC/f;-><init>(Ljava/util/Map;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v0}, Le7/t;->a(Ljava/lang/Object;Ljava/lang/Object;)Le7/n;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LC/h$g;->invoke()Le7/n;

    move-result-object v0

    return-object v0
.end method
