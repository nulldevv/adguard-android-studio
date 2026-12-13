.class public final Lo2/t$o;
.super Lkotlin/jvm/internal/r;
.source "FiltersCatalog.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lo2/t;->a()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Ljava/lang/Boolean;",
        "LX4/a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "",
        "<anonymous parameter 0>",
        "LX4/a;",
        "a",
        "(Z)LX4/a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:Lo2/t;

.field public final synthetic i:Lcom/adguard/android/model/filter/FilterGroup;

.field public final synthetic j:Z


# direct methods
.method public constructor <init>(Lo2/t;Lcom/adguard/android/model/filter/FilterGroup;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo2/t$o;->e:Lo2/t;

    .line 2
    .line 3
    iput-object p2, p0, Lo2/t$o;->i:Lcom/adguard/android/model/filter/FilterGroup;

    .line 4
    .line 5
    iput-boolean p3, p0, Lo2/t$o;->j:Z

    .line 6
    .line 7
    const/4 p1, 0x1

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final a(Z)LX4/a;
    .locals 3

    .line 1
    iget-object p1, p0, Lo2/t$o;->e:Lo2/t;

    .line 2
    .line 3
    invoke-static {p1}, Lo2/t;->i(Lo2/t;)Lcom/adguard/android/management/filtering/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lo2/t$o;->i:Lcom/adguard/android/model/filter/FilterGroup;

    .line 8
    .line 9
    iget-boolean v2, p0, Lo2/t$o;->j:Z

    .line 10
    .line 11
    invoke-static {p1, v0, v1, v2}, Lo2/t;->d(Lo2/t;Lcom/adguard/android/management/filtering/a;Lcom/adguard/android/model/filter/FilterGroup;Z)LX4/a;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Ljava/lang/Boolean;

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    invoke-virtual {p0, p1}, Lo2/t$o;->a(Z)LX4/a;

    .line 8
    .line 9
    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
