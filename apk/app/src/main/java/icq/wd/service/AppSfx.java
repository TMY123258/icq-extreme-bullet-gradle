package com.icq.wd.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Handler;
import android.os.Looper;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import cd.m1;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DebugKt;

/* compiled from: AppSfx.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020!J\u0006\u00100\u001a\u00020.J\u0006\u00101\u001a\u00020.J\u0010\u00102\u001a\u00020.2\b\b\u0002\u00103\u001a\u00020\u001dJ\u000e\u00104\u001a\u00020.2\u0006\u00105\u001a\u00020\u0005J\u000e\u00106\u001a\u00020.2\u0006\u00105\u001a\u00020\u0005J\u000e\u00107\u001a\u00020.2\u0006\u00108\u001a\u00020\u0015J\u001c\u00109\u001a\u00020.2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020.0;H\u0002J\u0018\u0010=\u001a\u00020.2\u0006\u0010>\u001a\u00020&2\u0006\u0010?\u001a\u00020@H\u0002R+\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\bR+\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00058B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0010\u0010\b\"\u0004\b\u0011\u0010\nR\u0011\u0010\u0013\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\bR+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00158F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\u001c\u001a\u00020\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010$\u001a\u001e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&0%j\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020&`'X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020*X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020,X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/icq/wd/service/AppSfx;", "", "<init>", "()V", "<set-?>", "", "keyOnState", "getKeyOnState", "()Z", "setKeyOnState", "(Z)V", "keyOnState$delegate", "Landroidx/compose/runtime/MutableState;", "keyOn", "getKeyOn", "successOnState", "getSuccessOnState", "setSuccessOnState", "successOnState$delegate", "successOn", "getSuccessOn", "", "packId", "getPackId", "()Ljava/lang/String;", "setPackId", "(Ljava/lang/String;)V", "packId$delegate", "pack", "Lcom/icq/wd/service/SfxPack;", "getPack", "()Lcom/icq/wd/service/SfxPack;", "app", "Landroid/content/Context;", "pool", "Landroid/media/SoundPool;", "soundIds", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "inited", "lastKeyNanos", "", "mainHandler", "Landroid/os/Handler;", "init", "", "context", "playKey", "playSuccess", "preview", m1.k, "setKeyOn", DebugKt.DEBUG_PROPERTY_VALUE_ON, "setSuccessOn", "setPack", TtmlNode.ATTR_ID, "persist", "edit", "Lkotlin/Function1;", "Landroid/content/SharedPreferences$Editor;", "playRes", "res", "volume", ""}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AppSfx {
    private static Context app;
    private static volatile boolean inited;
    private static volatile long lastKeyNanos;
    private static SoundPool pool;
    public static final AppSfx INSTANCE = new AppSfx();

    /* renamed from: keyOnState$delegate, reason: from kotlin metadata */
    private static final MutableState keyOnState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* renamed from: successOnState$delegate, reason: from kotlin metadata */
    private static final MutableState successOnState = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);

    /* renamed from: packId$delegate, reason: from kotlin metadata */
    private static final MutableState packId = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(SfxPack.ARCADE.getId(), null, 2, null);
    private static final HashMap<Integer, Integer> soundIds = new HashMap<>();
    private static final Handler mainHandler = new Handler(Looper.getMainLooper());
    public static final int $stable = 8;

    private AppSfx() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getKeyOnState() {
        return ((Boolean) keyOnState.getValue()).booleanValue();
    }

    private final void setKeyOnState(boolean z) {
        keyOnState.setValue(Boolean.valueOf(z));
    }

    public final boolean getKeyOn() {
        return getKeyOnState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean getSuccessOnState() {
        return ((Boolean) successOnState.getValue()).booleanValue();
    }

    private final void setSuccessOnState(boolean z) {
        successOnState.setValue(Boolean.valueOf(z));
    }

    public final boolean getSuccessOn() {
        return getSuccessOnState();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String getPackId() {
        return (String) packId.getValue();
    }

    public final void setPackId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        packId.setValue(str);
    }

    public final SfxPack getPack() {
        return SfxPack.INSTANCE.fromId(getPackId());
    }

    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (inited) {
            return;
        }
        inited = true;
        Context applicationContext = context.getApplicationContext();
        app = applicationContext;
        try {
            SharedPreferences sharedPreferences = applicationContext.getSharedPreferences("quanjianq_autopak", 0);
            SharedPreferences sharedPreferences2 = applicationContext.getSharedPreferences("float_prefs", 0);
            setKeyOnState(sharedPreferences.getBoolean("sfx_key_on", sharedPreferences2.getBoolean("sfx_key_on", false)));
            setSuccessOnState(sharedPreferences.getBoolean("sfx_success_on", sharedPreferences2.getBoolean("sfx_success_on", false)));
            setPackId(SfxPack.INSTANCE.fromId(sharedPreferences.contains("sfx_pack") ? sharedPreferences.getString("sfx_pack", null) : sharedPreferences2.getString("sfx_pack", null)).getId());
        } catch (Throwable unused) {
        }
        try {
            SoundPool build = new SoundPool.Builder().setMaxStreams(4).setAudioAttributes(new AudioAttributes.Builder().setUsage(13).setContentType(4).build()).build();
            for (SfxPack sfxPack : SfxPack.getEntries()) {
                HashMap<Integer, Integer> hashMap = soundIds;
                hashMap.put(Integer.valueOf(sfxPack.getPressRes()), Integer.valueOf(build.load(applicationContext, sfxPack.getPressRes(), 1)));
                hashMap.put(Integer.valueOf(sfxPack.getSuccessRes()), Integer.valueOf(build.load(applicationContext, sfxPack.getSuccessRes(), 1)));
            }
            pool = build;
        } catch (Throwable unused2) {
        }
    }

    public final void playKey() {
        if (getKeyOnState()) {
            long nanoTime = System.nanoTime();
            if (nanoTime - lastKeyNanos < 45000000) {
                return;
            }
            lastKeyNanos = nanoTime;
            playRes(getPack().getPressRes(), 0.75f);
        }
    }

    public final void playSuccess() {
        if (getSuccessOnState()) {
            playRes(getPack().getSuccessRes(), 1.0f);
        }
    }

    public static /* synthetic */ void preview$default(AppSfx appSfx, SfxPack sfxPack, int i, Object obj) {
        if ((i & 1) != 0) {
            sfxPack = appSfx.getPack();
        }
        appSfx.preview(sfxPack);
    }

    public final void preview(final SfxPack target) {
        Intrinsics.checkNotNullParameter(target, "target");
        long nanoTime = System.nanoTime();
        if (getKeyOnState() && nanoTime - lastKeyNanos >= 45000000) {
            lastKeyNanos = nanoTime;
            playRes(target.getPressRes(), 0.75f);
        }
        if (getSuccessOnState()) {
            mainHandler.postDelayed(new Runnable() { // from class: com.icq.wd.service.AppSfx$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    AppSfx.INSTANCE.playRes(SfxPack.this.getSuccessRes(), 1.0f);
                }
            }, 280L);
        }
    }

    public final void setKeyOn(final boolean on) {
        setKeyOnState(on);
        persist(new Function1() { // from class: com.icq.wd.service.AppSfx$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppSfx.setKeyOn$lambda$2(on, (SharedPreferences.Editor) obj);
            }
        });
    }

    static final Unit setKeyOn$lambda$2(boolean z, SharedPreferences.Editor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.putBoolean("sfx_key_on", z);
        return Unit.INSTANCE;
    }

    public final void setSuccessOn(final boolean on) {
        setSuccessOnState(on);
        persist(new Function1() { // from class: com.icq.wd.service.AppSfx$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppSfx.setSuccessOn$lambda$3(on, (SharedPreferences.Editor) obj);
            }
        });
    }

    static final Unit setSuccessOn$lambda$3(boolean z, SharedPreferences.Editor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.putBoolean("sfx_success_on", z);
        return Unit.INSTANCE;
    }

    public final void setPack(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        setPackId(SfxPack.INSTANCE.fromId(id).getId());
        persist(new Function1() { // from class: com.icq.wd.service.AppSfx$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AppSfx.setPack$lambda$4((SharedPreferences.Editor) obj);
            }
        });
    }

    static final Unit setPack$lambda$4(SharedPreferences.Editor it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.putString("sfx_pack", INSTANCE.getPackId());
        return Unit.INSTANCE;
    }

    private final void persist(Function1<? super SharedPreferences.Editor, Unit> edit) {
        try {
            Context context = app;
            if (context == null) {
                return;
            }
            SharedPreferences.Editor edit2 = context.getSharedPreferences("quanjianq_autopak", 0).edit();
            Intrinsics.checkNotNull(edit2);
            edit.invoke(edit2);
            edit2.apply();
            SharedPreferences.Editor edit3 = context.getSharedPreferences("float_prefs", 0).edit();
            Intrinsics.checkNotNull(edit3);
            edit.invoke(edit3);
            edit3.apply();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playRes(int res, float volume) {
        Integer num;
        SoundPool soundPool = pool;
        if (soundPool == null || (num = soundIds.get(Integer.valueOf(res))) == null) {
            return;
        }
        try {
            soundPool.play(num.intValue(), volume, volume, 1, 0, 1.0f);
        } catch (Throwable unused) {
        }
    }
}
