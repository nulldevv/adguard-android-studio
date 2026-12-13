.class public final Lj2/b$g;
.super Lkotlin/jvm/internal/r;
.source "IntegrationEmbryo.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lj2/b;->d2(Ljava/lang/String;ZLjava/lang/String;)V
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
.field public final synthetic e:Ljava/lang/String;

.field public final synthetic i:Lj2/b;

.field public final synthetic j:Z

.field public final synthetic k:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lj2/b;ZLjava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lj2/b$g;->e:Ljava/lang/String;

    .line 2
    .line 3
    iput-object p2, p0, Lj2/b$g;->i:Lj2/b;

    .line 4
    .line 5
    iput-boolean p3, p0, Lj2/b$g;->j:Z

    .line 6
    .line 7
    iput-object p4, p0, Lj2/b$g;->k:Ljava/lang/String;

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
    invoke-virtual {p0}, Lj2/b$g;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 2

    .line 2
    invoke-static {}, Lj2/b;->Z1()LF2/n;

    move-result-object v0

    const-string v1, "Request \'react to package event\' is starting to process..."

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lj2/b$g;->e:Ljava/lang/String;

    iget-object v1, p0, Lj2/b$g;->i:Lj2/b;

    invoke-static {v1}, Lj2/b;->z0(Lj2/b;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {}, Lj2/b;->Z1()LF2/n;

    move-result-object v0

    const-string v1, "We\'re not interested in this package, do nothing"

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    iget-boolean v0, p0, Lj2/b$g;->j:Z

    if-eqz v0, :cond_1

    invoke-static {}, Lj2/b;->Z1()LF2/n;

    move-result-object v0

    const-string v1, "App is being reinstalled, do nothing"

    invoke-interface {v0, v1}, LF2/n;->info(Ljava/lang/String;)V

    return-void

    .line 5
    :cond_1
    iget-object v0, p0, Lj2/b$g;->k:Ljava/lang/String;

    const-string v1, "android.intent.action.PACKAGE_ADDED"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lj2/b$g;->i:Lj2/b;

    invoke-virtual {v0}, Lj2/b;->g2()Lj2/d;

    :cond_2
    return-void
.end method
