.class public final Lg2/b$d$b;
.super Lkotlin/jvm/internal/r;
.source "RelatedToPrivateBrowserDialogsExtensions.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg2/b$d;->b(LC4/b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LD4/g;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LD4/g;",
        "Le7/E;",
        "a",
        "(LD4/g;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Z

.field public final synthetic i:Landroid/webkit/JsResult;

.field public final synthetic j:Lkotlin/jvm/internal/D;

.field public final synthetic k:Lt7/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lt7/a<",
            "Le7/E;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZLandroid/webkit/JsResult;Lkotlin/jvm/internal/D;Lt7/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Landroid/webkit/JsResult;",
            "Lkotlin/jvm/internal/D;",
            "Lt7/a<",
            "Le7/E;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-boolean p1, p0, Lg2/b$d$b;->e:Z

    .line 2
    .line 3
    iput-object p2, p0, Lg2/b$d$b;->i:Landroid/webkit/JsResult;

    .line 4
    .line 5
    iput-object p3, p0, Lg2/b$d$b;->j:Lkotlin/jvm/internal/D;

    .line 6
    .line 7
    iput-object p4, p0, Lg2/b$d$b;->k:Lt7/a;

    .line 8
    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a(LD4/g;)V
    .locals 5

    .line 1
    const-string v0, "$this$buttons"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    invoke-virtual {p1, v0}, LD4/g;->w(Z)V

    .line 8
    .line 9
    .line 10
    new-instance v0, Lg2/b$d$b$a;

    .line 11
    .line 12
    iget-boolean v1, p0, Lg2/b$d$b;->e:Z

    .line 13
    .line 14
    iget-object v2, p0, Lg2/b$d$b;->i:Landroid/webkit/JsResult;

    .line 15
    .line 16
    iget-object v3, p0, Lg2/b$d$b;->j:Lkotlin/jvm/internal/D;

    .line 17
    .line 18
    iget-object v4, p0, Lg2/b$d$b;->k:Lt7/a;

    .line 19
    .line 20
    invoke-direct {v0, v1, v2, v3, v4}, Lg2/b$d$b$a;-><init>(ZLandroid/webkit/JsResult;Lkotlin/jvm/internal/D;Lt7/a;)V

    .line 21
    .line 22
    .line 23
    invoke-virtual {p1, v0}, LD4/g;->m(Lkotlin/jvm/functions/Function1;)Z

    .line 24
    .line 25
    .line 26
    new-instance v0, Lg2/b$d$b$b;

    .line 27
    .line 28
    iget-boolean v1, p0, Lg2/b$d$b;->e:Z

    .line 29
    .line 30
    invoke-direct {v0, v1}, Lg2/b$d$b$b;-><init>(Z)V

    .line 31
    .line 32
    .line 33
    invoke-virtual {p1, v0}, LD4/g;->o(Lkotlin/jvm/functions/Function1;)Z

    .line 34
    .line 35
    .line 36
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LD4/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lg2/b$d$b;->a(LD4/g;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
