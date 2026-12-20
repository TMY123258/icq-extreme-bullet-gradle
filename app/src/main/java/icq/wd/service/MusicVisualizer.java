package com.icq.wd.service;

import android.media.audiofx.Visualizer;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.media3.extractor.DtsUtil;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: MusicVisualizer.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0014H\u0002J\u0018\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/icq/wd/service/MusicVisualizer;", "", "<init>", "()V", "BAR_COUNT", "", "levels", "Landroidx/compose/runtime/MutableState;", "", "getLevels", "()Landroidx/compose/runtime/MutableState;", "visualizer", "Landroid/media/audiofx/Visualizer;", "attachedSession", "lastFailedSession", "smoothed", "attach", "", "sessionId", "detach", "", "releaseInternal", "onFft", "fft", "", "samplingRate", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class MusicVisualizer {
    public static final int BAR_COUNT = 36;
    private static Visualizer visualizer;
    public static final MusicVisualizer INSTANCE = new MusicVisualizer();
    private static final MutableState<float[]> levels = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(new float[36], null, 2, null);
    private static int attachedSession = -1;
    private static int lastFailedSession = -1;
    private static final float[] smoothed = new float[36];
    public static final int $stable = 8;

    private MusicVisualizer() {
    }

    public final MutableState<float[]> getLevels() {
        return levels;
    }

    public final synchronized boolean attach(int sessionId) {
        boolean z = false;
        if (sessionId <= 0) {
            return false;
        }
        if (attachedSession == sessionId && visualizer != null) {
            return true;
        }
        releaseInternal();
        try {
            Visualizer visualizer2 = new Visualizer(sessionId);
            visualizer2.setEnabled(false);
            visualizer2.setDataCaptureListener(new Visualizer.OnDataCaptureListener() { // from class: com.icq.wd.service.MusicVisualizer$attach$1
                @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
                public void onWaveFormDataCapture(Visualizer visualizer3, byte[] waveform, int samplingRate) {
                    Intrinsics.checkNotNullParameter(visualizer3, "visualizer");
                    Intrinsics.checkNotNullParameter(waveform, "waveform");
                }

                @Override // android.media.audiofx.Visualizer.OnDataCaptureListener
                public void onFftDataCapture(Visualizer visualizer3, byte[] fft, int samplingRate) {
                    Intrinsics.checkNotNullParameter(visualizer3, "visualizer");
                    Intrinsics.checkNotNullParameter(fft, "fft");
                    MusicVisualizer.INSTANCE.onFft(fft, samplingRate);
                }
            }, Visualizer.getMaxCaptureRate(), false, true);
            visualizer2.setEnabled(true);
            visualizer = visualizer2;
            attachedSession = sessionId;
            Logger.INSTANCE.i("MusicVisualizer 已附着 session=" + sessionId);
            lastFailedSession = -1;
            z = true;
        } catch (Throwable th) {
            if (lastFailedSession != sessionId) {
                Logger.INSTANCE.w("MusicVisualizer 附着失败，降级为律动动画: " + th.getMessage());
                lastFailedSession = sessionId;
            }
            releaseInternal();
        }
        return z;
    }

    public final synchronized void detach() {
        if (visualizer == null) {
            return;
        }
        releaseInternal();
        levels.setValue(new float[36]);
    }

    private final void releaseInternal() {
        try {
            Visualizer visualizer2 = visualizer;
            if (visualizer2 != null) {
                visualizer2.setEnabled(false);
            }
            Visualizer visualizer3 = visualizer;
            if (visualizer3 != null) {
                visualizer3.release();
            }
        } catch (Throwable unused) {
        }
        visualizer = null;
        attachedSession = -1;
        int length = smoothed.length;
        for (int i = 0; i < length; i++) {
            smoothed[i] = 0.0f;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFft(byte[] fft, int samplingRate) {
        float f;
        float f2;
        int i = samplingRate;
        int length = fft.length;
        int i2 = length / 2;
        if (i2 < 8) {
            return;
        }
        if (i >= 1000000) {
            i /= 1000;
        }
        float coerceIn = RangesKt.coerceIn(i, 8000, DtsUtil.DTS_MAX_RATE_BYTES_PER_SECOND);
        float f3 = coerceIn / length;
        double coerceAtLeast = RangesKt.coerceAtLeast((coerceIn / 2.0f) * 0.92f, 110.0f) / 55.0f;
        float[] fArr = new float[36];
        int i3 = 0;
        while (i3 < 36) {
            int pow = (int) (Math.pow(coerceAtLeast, i3 / 36.0d) * 55.0d);
            int i4 = i3 + 1;
            int i5 = i3;
            int coerceAtLeast2 = RangesKt.coerceAtLeast((int) (55.0d * Math.pow(coerceAtLeast, i4 / 36.0d)), pow + 1);
            int i6 = i2 - 1;
            int coerceIn2 = RangesKt.coerceIn((int) (pow / f3), 1, i6);
            int coerceIn3 = RangesKt.coerceIn((int) ((coerceAtLeast2 - 1) / f3), coerceIn2, i6);
            double d = 0.0d;
            int i7 = 0;
            if (coerceIn2 <= coerceIn3) {
                while (true) {
                    int i8 = coerceIn2 * 2;
                    byte b = fft[i8];
                    byte b2 = fft[i8 + 1];
                    d += (b * b) + (b2 * b2);
                    i7++;
                    if (coerceIn2 == coerceIn3) {
                        break;
                    } else {
                        coerceIn2++;
                    }
                }
            }
            if (i7 > 0) {
                fArr[i5] = (float) RangesKt.coerceIn(Math.log10(Math.sqrt(d / i7) + 1.0d) / 2.4d, 0.0d, 1.0d);
            }
            i3 = i4;
        }
        for (int i9 = 0; i9 < 36; i9++) {
            float f4 = fArr[i9];
            float[] fArr2 = smoothed;
            float f5 = fArr2[i9];
            if (f4 >= f5) {
                f = f5 * 0.35f;
                f2 = 0.65f;
            } else {
                f = f5 * 0.82f;
                f2 = 0.18f;
            }
            fArr2[i9] = f + (f4 * f2);
        }
        MutableState<float[]> mutableState = levels;
        float[] fArr3 = smoothed;
        float[] copyOf = Arrays.copyOf(fArr3, fArr3.length);
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        mutableState.setValue(copyOf);
    }
}
