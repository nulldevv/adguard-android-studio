.class public final synthetic Ls/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lio/sentry/r1$a;


# instance fields
.field public final synthetic a:Lkotlin/jvm/functions/Function1;

.field public final synthetic b:LB6/a;


# direct methods
.method public synthetic constructor <init>(Lkotlin/jvm/functions/Function1;LB6/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ls/d;->a:Lkotlin/jvm/functions/Function1;

    .line 5
    .line 6
    iput-object p2, p0, Ls/d;->b:LB6/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/q2;)V
    .locals 2

    .line 1
    iget-object v0, p0, Ls/d;->a:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    iget-object v1, p0, Ls/d;->b:LB6/a;

    .line 4
    .line 5
    check-cast p1, Lio/sentry/android/core/SentryAndroidOptions;

    .line 6
    .line 7
    invoke-static {v0, v1, p1}, Ls/f;->e(Lkotlin/jvm/functions/Function1;LB6/a;Lio/sentry/android/core/SentryAndroidOptions;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
