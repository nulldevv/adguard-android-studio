.class public final Lt5/f$c;
.super Ljava/lang/Object;
.source "View.kt"

# interfaces
.implements Landroid/view/View$OnLayoutChangeListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt5/f;->y(Landroid/view/View;Landroid/view/View;Lk5/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001JW\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010\u00b8\u0006\u0000"
    }
    d2 = {
        "androidx/core/view/ViewKt$doOnNextLayout$1",
        "Landroid/view/View$OnLayoutChangeListener;",
        "Landroid/view/View;",
        "view",
        "",
        "left",
        "top",
        "right",
        "bottom",
        "oldLeft",
        "oldTop",
        "oldRight",
        "oldBottom",
        "Le7/E;",
        "onLayoutChange",
        "(Landroid/view/View;IIIIIIII)V",
        "core-ktx_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic a:Lt5/f;

.field public final synthetic b:Landroid/view/View;

.field public final synthetic c:Landroid/view/View;

.field public final synthetic d:Lk5/f;


# direct methods
.method public constructor <init>(Lt5/f;Landroid/view/View;Landroid/view/View;Lk5/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt5/f$c;->a:Lt5/f;

    .line 2
    .line 3
    iput-object p2, p0, Lt5/f$c;->b:Landroid/view/View;

    .line 4
    .line 5
    iput-object p3, p0, Lt5/f$c;->c:Landroid/view/View;

    .line 6
    .line 7
    iput-object p4, p0, Lt5/f$c;->d:Lk5/f;

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public onLayoutChange(Landroid/view/View;IIIIIIII)V
    .locals 0

    .line 1
    invoke-virtual {p1, p0}, Landroid/view/View;->removeOnLayoutChangeListener(Landroid/view/View$OnLayoutChangeListener;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lt5/f$c;->a:Lt5/f;

    .line 5
    .line 6
    iget-object p2, p0, Lt5/f$c;->b:Landroid/view/View;

    .line 7
    .line 8
    iget-object p3, p0, Lt5/f$c;->c:Landroid/view/View;

    .line 9
    .line 10
    iget-object p4, p0, Lt5/f$c;->d:Lk5/f;

    .line 11
    .line 12
    invoke-static {p1, p2, p3, p4}, Lt5/f;->g(Lt5/f;Landroid/view/View;Landroid/view/View;Lk5/f;)V

    .line 13
    .line 14
    .line 15
    return-void
.end method
