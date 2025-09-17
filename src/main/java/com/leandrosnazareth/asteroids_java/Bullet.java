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
        GL11.glPushMatrix();
        GL11.glTranslatef(x, y, 0);
        GL11.glBegin(GL11.GL_TRIANGLE_FAN);
        GL11.glVertex2f(0, 0);
        for (int i = 0; i <= 12; i++) {
            double angle = i * Math.PI * 2 / 12;
            GL11.glVertex2f((float) Math.cos(angle) * 3, (float) Math.sin(angle) * 3);
        }
        GL11.glEnd();
        GL11.glPopMatrix();
    }
    public float getX() { return x; }
    public float getY() { return y; }
}
