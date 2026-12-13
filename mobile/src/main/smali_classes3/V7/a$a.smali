.class public final LV7/a$a;
.super Lkotlin/jvm/internal/r;
.source "context.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LV7/a;->c(LV7/g;LJ7/g;LZ7/z;I)LV7/g;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LS7/y;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LV7/g;

.field public final synthetic i:LJ7/g;


# direct methods
.method public constructor <init>(LV7/g;LJ7/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LV7/a$a;->e:LV7/g;

    .line 2
    .line 3
    iput-object p2, p0, LV7/a$a;->i:LJ7/g;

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
.method public final a()LS7/y;
    .locals 2

    .line 1
    iget-object v0, p0, LV7/a$a;->e:LV7/g;

    .line 2
    .line 3
    iget-object v1, p0, LV7/a$a;->i:LJ7/g;

    .line 4
    .line 5
    invoke-interface {v1}, LK7/a;->getAnnotations()LK7/g;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-static {v0, v1}, LV7/a;->g(LV7/g;LK7/g;)LS7/y;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LV7/a$a;->a()LS7/y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
