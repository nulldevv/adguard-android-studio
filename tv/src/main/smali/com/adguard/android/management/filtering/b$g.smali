.class public final Lcom/adguard/android/management/filtering/b$g;
.super Lkotlin/jvm/internal/r;
.source "FilteringManagerImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/management/filtering/b;-><init>(Landroid/content/Context;Lt1/r;Lt1/t;LD/b;Lh/d;LB4/f;Lp2/e;LC/d;LC/f;LT2/a;Lp2/M;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lcom/adguard/android/management/filtering/b$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "Lcom/adguard/android/management/filtering/b$c;",
        "a",
        "()Lcom/adguard/android/management/filtering/b$c;"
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


# direct methods
.method public constructor <init>(Lcom/adguard/android/management/filtering/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/management/filtering/b$g;->e:Lcom/adguard/android/management/filtering/b;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()Lcom/adguard/android/management/filtering/b$c;
    .locals 4

    .line 1
    new-instance v0, Lcom/adguard/android/management/filtering/b$c;

    .line 2
    .line 3
    iget-object v1, p0, Lcom/adguard/android/management/filtering/b$g;->e:Lcom/adguard/android/management/filtering/b;

    .line 4
    .line 5
    invoke-static {v1}, Lcom/adguard/android/management/filtering/b;->Y1(Lcom/adguard/android/management/filtering/b;)Landroid/content/Context;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Lcom/adguard/android/management/filtering/b$g;->e:Lcom/adguard/android/management/filtering/b;

    .line 10
    .line 11
    invoke-static {v2}, Lcom/adguard/android/management/filtering/b;->c2(Lcom/adguard/android/management/filtering/b;)LB4/f;

    .line 12
    .line 13
    .line 14
    move-result-object v2

    .line 15
    iget-object v3, p0, Lcom/adguard/android/management/filtering/b$g;->e:Lcom/adguard/android/management/filtering/b;

    .line 16
    .line 17
    invoke-static {v3}, Lcom/adguard/android/management/filtering/b;->W1(Lcom/adguard/android/management/filtering/b;)Lp2/e;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-direct {v0, v1, v2, v3}, Lcom/adguard/android/management/filtering/b$c;-><init>(Landroid/content/Context;LB4/f;Lp2/e;)V

    .line 22
    .line 23
    .line 24
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adguard/android/management/filtering/b$g;->a()Lcom/adguard/android/management/filtering/b$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
