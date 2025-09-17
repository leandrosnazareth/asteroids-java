package com.leandrosnazareth.asteroids_java;
import org.lwjgl.opengl.GL11;

public class Bullet {
    private float x, y, vx, vy;

    public Bullet(float startX, float startY, float angle) {
        float offset = 20; // Distância da ponta da nave
        x = startX + (float) Math.cos(angle) * offset;
        y = startY + (float) Math.sin(angle) * offset;
        vx = (float) Math.cos(angle) * 3;
        vy = (float) Math.sin(angle) * 3;
    }

    public void update() {
        x += vx;
        y += vy;
    }

    public void render() {
        GL11.glPointSize(5.0f); // Aumenta o tamanho do ponto
        GL11.glBegin(GL11.GL_POINTS);
        GL11.glVertex2f(x, y);
        GL11.glEnd();
    }
    public float getX() { return x; }
    public float getY() { return y; }
}
