.class public final LK/a$d$b;
.super Lkotlin/jvm/internal/r;
.source "IconsProvider.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK/a$d;->a(Landroid/graphics/drawable/Drawable;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LE5/b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LE5/b;",
        "a",
        "()LE5/b;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LK/a;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LK/a;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK/a$d$b;->e:LK/a;

    .line 2
    .line 3
    iput-object p2, p0, LK/a$d$b;->i:Ljava/lang/String;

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
.method public final a()LE5/b;
    .locals 3

    .line 1
    new-instance v0, LE5/b;

    .line 2
    .line 3
    iget-object v1, p0, LK/a$d$b;->e:LK/a;

    .line 4
    .line 5
    iget-object v2, p0, LK/a$d$b;->i:Ljava/lang/String;

    .line 6
    .line 7
    invoke-static {v1, v2}, LK/a;->a(LK/a;Ljava/lang/String;)Lk5/e;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    invoke-direct {v0, v1}, LE5/b;-><init>(Landroid/graphics/drawable/Drawable;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LK/a$d$b;->a()LE5/b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
