.class public final Lcom/adguard/android/receiver/WidgetProvider$c;
.super Lkotlin/jvm/internal/r;
.source "WidgetProvider.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adguard/android/receiver/WidgetProvider;->onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V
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
.field public final synthetic e:Lcom/adguard/android/receiver/WidgetProvider;

.field public final synthetic i:Landroid/content/Context;


# direct methods
.method public constructor <init>(Lcom/adguard/android/receiver/WidgetProvider;Landroid/content/Context;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/adguard/android/receiver/WidgetProvider$c;->e:Lcom/adguard/android/receiver/WidgetProvider;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/adguard/android/receiver/WidgetProvider$c;->i:Landroid/content/Context;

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
    invoke-virtual {p0}, Lcom/adguard/android/receiver/WidgetProvider$c;->invoke()V

    sget-object v0, Le7/E;->a:Le7/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lcom/adguard/android/receiver/WidgetProvider$c;->e:Lcom/adguard/android/receiver/WidgetProvider;

    iget-object v1, p0, Lcom/adguard/android/receiver/WidgetProvider$c;->i:Landroid/content/Context;

    const-string v2, "android.appwidget.action.APPWIDGET_UPDATE_OPTIONS"

    invoke-static {v0, v1, v2}, Lcom/adguard/android/receiver/WidgetProvider;->a(Lcom/adguard/android/receiver/WidgetProvider;Landroid/content/Context;Ljava/lang/String;)V

    return-void
.end method
