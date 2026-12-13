.class public final Lcom/adguard/android/management/filtering/b$s;
.super Lkotlin/jvm/internal/r;
.source "FilteringManagerImpl.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/management/filtering/b;->o3(Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Le7/E;",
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
.field public final synthetic e:Lcom/adguard/android/management/filtering/b;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/b;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/management/filtering/b$s;->e:Lcom/adguard/android/management/filtering/b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/management/filtering/b$s;->i:Ljava/lang/String;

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
    invoke-virtual {p0}, Lcom/adguard/android/management/filtering/b$s;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    invoke-static {}, Lcom/adguard/android/management/filtering/b;->A5()Lcom/adguard/android/management/filtering/b$d;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adguard/android/management/filtering/b$d;->a()LC3/n;

    move-result-object v0

    const-string v1, "Request \'provide filter info\' received"

    invoke-interface {v0, v1}, LC3/n;->info(Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/adguard/android/management/filtering/b$s;->e:Lcom/adguard/android/management/filtering/b;

    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$s;->i:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lcom/adguard/android/management/filtering/b;->g7(Ljava/lang/String;)LD/a;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$s;->e:Lcom/adguard/android/management/filtering/b;

    invoke-static {v1}, Lcom/adguard/android/management/filtering/b;->S2(Lcom/adguard/android/management/filtering/b;)Lm3/e;

    move-result-object v1

    new-instance v2, LD/b;

    invoke-direct {v2, v0}, LD/b;-><init>(LD/a;)V

    .line 5
    const-class v0, LD/b;

    invoke-static {v0}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    move-result-object v0

    invoke-interface {v1, v0, v2}, Lm3/e;->a(Ljava/lang/Object;Ljava/lang/Object;)V

    return-void
.end method
