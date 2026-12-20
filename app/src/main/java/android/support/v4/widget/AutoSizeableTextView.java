package android.support.v4.widget;

public interface AutoSizeableTextView {
    void setAutoSizeTextTypeUniformWithConfiguration(int autoSizeMinTextSize, int autoSizeMaxTextSize, int autoSizeStepGranularity, int unit);
    void setAutoSizeTextTypeUniformWithPresetSizes(int[] presetSizes, int unit);
    int getAutoSizeTextType();
}
