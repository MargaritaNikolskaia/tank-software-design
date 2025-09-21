package ru.mipt.bit.platformer.util.utils;

import static com.badlogic.gdx.math.MathUtils.clamp;

public final class AnimationUtils {

    private AnimationUtils() {
    }

    public static float continueProgress(float previousProgress, float deltaTime, float speed) {
        return clamp(previousProgress + deltaTime / speed, 0f, 1f);
    }

    public static boolean isProgressComplete(float progress) {
        return progress >= 0.999f;
    }
}
