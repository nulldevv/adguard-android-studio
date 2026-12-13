.class public final synthetic LZ1/g;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements LD4/i;


# instance fields
.field public final synthetic a:Lkotlin/jvm/internal/G;

.field public final synthetic b:Lkotlin/jvm/internal/G;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Ljava/lang/String;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LZ1/g;->a:Lkotlin/jvm/internal/G;

    .line 5
    .line 6
    iput-object p2, p0, LZ1/g;->b:Lkotlin/jvm/internal/G;

    .line 7
    .line 8
    iput-object p3, p0, LZ1/g;->c:Ljava/lang/String;

    .line 9
    .line 10
    iput-boolean p4, p0, LZ1/g;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;Ly4/d;)V
    .locals 6

    .line 1
    iget-object v0, p0, LZ1/g;->a:Lkotlin/jvm/internal/G;

    .line 2
    .line 3
    iget-object v1, p0, LZ1/g;->b:Lkotlin/jvm/internal/G;

    .line 4
    .line 5
    iget-object v2, p0, LZ1/g;->c:Ljava/lang/String;

    .line 6
    .line 7
    iget-boolean v3, p0, LZ1/g;->d:Z

    .line 8
    .line 9
    move-object v5, p2

    .line 10
    check-cast v5, Ly4/b;

    .line 11
    .line 12
    move-object v4, p1

    .line 13
    invoke-static/range {v0 .. v5}, Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$r$a;->a(Lkotlin/jvm/internal/G;Lkotlin/jvm/internal/G;Ljava/lang/String;ZLandroid/view/View;Ly4/b;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method
