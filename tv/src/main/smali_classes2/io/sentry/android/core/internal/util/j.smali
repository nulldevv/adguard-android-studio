.class public final synthetic Lio/sentry/android/core/internal/util/j;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# instance fields
.field public final synthetic e:Lio/sentry/android/core/internal/util/k;

.field public final synthetic i:Landroid/view/View;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/internal/util/k;Landroid/view/View;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/internal/util/j;->e:Lio/sentry/android/core/internal/util/k;

    .line 5
    .line 6
    iput-object p2, p0, Lio/sentry/android/core/internal/util/j;->i:Landroid/view/View;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onGlobalLayout()V
    .locals 2

    .line 1
    iget-object v0, p0, Lio/sentry/android/core/internal/util/j;->e:Lio/sentry/android/core/internal/util/k;

    .line 2
    .line 3
    iget-object v1, p0, Lio/sentry/android/core/internal/util/j;->i:Landroid/view/View;

    .line 4
    .line 5
    invoke-static {v0, v1}, Lio/sentry/android/core/internal/util/k;->a(Lio/sentry/android/core/internal/util/k;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
