package ru.mipt.bit.platformer.entities;

public enum Direction {
    UP(0, 1, 90f),
    RIGHT(1, 0, 0f),
    DOWN(0, -1, -90f),
    LEFT(-1, 0, -180f);

    private final int dx;
    private final int dy;
    private final float rotation;

    Direction(int dx, int dy, float rotation) {
        this.dx = dx;
        this.dy = dy;
        this.rotation = rotation;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    public float getRotation() {
        return rotation;
    }

    public static Direction fromKeys(boolean up, boolean right, boolean down, boolean left) {
        if (up) return UP;
        if (right) return RIGHT;
        if (down) return DOWN;
        if (left) return LEFT;
        return null;
    }
}
