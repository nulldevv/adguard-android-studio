.class public final synthetic LN1/p;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/webkit/ValueCallback;


# instance fields
.field public final synthetic a:Landroid/webkit/CookieManager;

.field public final synthetic b:Lt7/a;


# direct methods
.method public synthetic constructor <init>(Landroid/webkit/CookieManager;Lt7/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LN1/p;->a:Landroid/webkit/CookieManager;

    .line 5
    .line 6
    iput-object p2, p0, LN1/p;->b:Lt7/a;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onReceiveValue(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, LN1/p;->a:Landroid/webkit/CookieManager;

    .line 2
    .line 3
    iget-object v1, p0, LN1/p;->b:Lt7/a;

    .line 4
    .line 5
    check-cast p1, Ljava/lang/Boolean;

    .line 6
    .line 7
    invoke-static {v0, v1, p1}, Lcom/adguard/android/ui/activity/PrivateBrowserActivity;->J(Landroid/webkit/CookieManager;Lt7/a;Ljava/lang/Boolean;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
