package com.icq.wd.service;

import androidx.media3.extractor.text.ttml.TtmlNode;
import com.icq.wd.R;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: AppSfx.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\u0081\u0002\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001eB1\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001d¨\u0006\u001f"}, d2 = {"Lcom/icq/wd/service/SfxPack;", "", TtmlNode.ATTR_ID, "", "label", "desc", "pressRes", "", "successRes", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;II)V", "getId", "()Ljava/lang/String;", "getLabel", "getDesc", "getPressRes", "()I", "getSuccessRes", "ARCADE", "GLASS", "MINIMAL", "SOFT", "SCIFI", "MECHANICAL", "RUBBER", "ZEN", "ORGANIC", "DREAMY", "CINEMATIC", "KENNEY", "Companion", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class SfxPack {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SfxPack[] $VALUES;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private final String desc;
    private final String id;
    private final String label;
    private final int pressRes;
    private final int successRes;
    public static final SfxPack ARCADE = new SfxPack("ARCADE", 0, "arcade", "街机", "金币通关那味", R.raw.sfx_press_arcade, R.raw.sfx_success_arcade);
    public static final SfxPack GLASS = new SfxPack("GLASS", 1, "glass", "玻璃", "清脆透亮", R.raw.sfx_press_glass, R.raw.sfx_success_glass);
    public static final SfxPack MINIMAL = new SfxPack("MINIMAL", 2, "minimal", "极简", "干净利落", R.raw.sfx_press_minimal, R.raw.sfx_success_minimal);
    public static final SfxPack SOFT = new SfxPack("SOFT", 3, "soft", "柔和", "圆润温和", R.raw.sfx_press_soft, R.raw.sfx_success_soft);
    public static final SfxPack SCIFI = new SfxPack("SCIFI", 4, "scifi", "科幻", "全息提示音", R.raw.sfx_press_scifi, R.raw.sfx_success_scifi);
    public static final SfxPack MECHANICAL = new SfxPack("MECHANICAL", 5, "mechanical", "机械", "段落开关感", R.raw.sfx_press_mechanical, R.raw.sfx_success_mechanical);
    public static final SfxPack RUBBER = new SfxPack("RUBBER", 6, "rubber", "Q弹", "弹性质感", R.raw.sfx_press_rubber, R.raw.sfx_success_rubber);
    public static final SfxPack ZEN = new SfxPack("ZEN", 7, "zen", "禅意", "纸木风铃", R.raw.sfx_press_zen, R.raw.sfx_success_zen);
    public static final SfxPack ORGANIC = new SfxPack("ORGANIC", 8, "organic", "自然", "木石水声", R.raw.sfx_press_organic, R.raw.sfx_success_organic);
    public static final SfxPack DREAMY = new SfxPack("DREAMY", 9, "dreamy", "梦幻", "空气闪烁", R.raw.sfx_press_dreamy, R.raw.sfx_success_dreamy);
    public static final SfxPack CINEMATIC = new SfxPack("CINEMATIC", 10, "cinematic", "影院", "深沉冲击", R.raw.sfx_press_cinematic, R.raw.sfx_success_cinematic);
    public static final SfxPack KENNEY = new SfxPack("KENNEY", 11, "kenney", "经典", "Kenney 录制", R.raw.sfx_press_kenney, R.raw.sfx_success_kenney);

    private static final /* synthetic */ SfxPack[] $values() {
        return new SfxPack[]{ARCADE, GLASS, MINIMAL, SOFT, SCIFI, MECHANICAL, RUBBER, ZEN, ORGANIC, DREAMY, CINEMATIC, KENNEY};
    }

    public static EnumEntries<SfxPack> getEntries() {
        return $ENTRIES;
    }

    public static SfxPack valueOf(String str) {
        return (SfxPack) Enum.valueOf(SfxPack.class, str);
    }

    public static SfxPack[] values() {
        return (SfxPack[]) $VALUES.clone();
    }

    private SfxPack(String str, int i, String str2, String str3, String str4, int i2, int i3) {
        this.id = str2;
        this.label = str3;
        this.desc = str4;
        this.pressRes = i2;
        this.successRes = i3;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final int getPressRes() {
        return this.pressRes;
    }

    public final int getSuccessRes() {
        return this.successRes;
    }

    static {
        SfxPack[] $values = $values();
        $VALUES = $values;
        $ENTRIES = EnumEntriesKt.enumEntries($values);
        INSTANCE = new Companion(null);
    }

    /* compiled from: AppSfx.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, d2 = {"Lcom/icq/wd/service/SfxPack$Companion;", "", "<init>", "()V", "fromId", "Lcom/icq/wd/service/SfxPack;", TtmlNode.ATTR_ID, "", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final SfxPack fromId(String id) {
            Object obj;
            Iterator<E> it = SfxPack.getEntries().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (Intrinsics.areEqual(((SfxPack) obj).getId(), id)) {
                    break;
                }
            }
            SfxPack sfxPack = (SfxPack) obj;
            return sfxPack == null ? SfxPack.ARCADE : sfxPack;
        }
    }
}
