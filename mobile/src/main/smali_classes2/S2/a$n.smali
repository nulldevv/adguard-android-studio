.class public final LS2/a$n;
.super Lkotlin/jvm/internal/r;
.source "HttpsExclusionsViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS2/a;->r(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V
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
.field public final synthetic e:LS2/a;

.field public final synthetic i:Lcom/adguard/android/management/https/HttpsFilteringMode;

.field public final synthetic j:Ljava/lang/String;

.field public final synthetic k:Z


# direct methods
.method public constructor <init>(LS2/a;Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, LS2/a$n;->e:LS2/a;

    .line 2
    .line 3
    iput-object p2, p0, LS2/a$n;->i:Lcom/adguard/android/management/https/HttpsFilteringMode;

    .line 4
    .line 5
    iput-object p3, p0, LS2/a$n;->j:Ljava/lang/String;

    .line 6
    .line 7
    iput-boolean p4, p0, LS2/a$n;->k:Z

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
    invoke-virtual {p0}, LS2/a$n;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    .line 2
    iget-object v0, p0, LS2/a$n;->e:LS2/a;

    invoke-virtual {v0}, LS2/a;->h()LJ/i;

    move-result-object v0

    iget-object v1, p0, LS2/a$n;->i:Lcom/adguard/android/management/https/HttpsFilteringMode;

    iget-object v2, p0, LS2/a$n;->j:Ljava/lang/String;

    iget-boolean v3, p0, LS2/a$n;->k:Z

    invoke-interface {v0, v1, v2, v3}, LJ/i;->W7(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;Z)V

    return-void
.end method
