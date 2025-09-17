package com.leandrosnazareth.asteroids_java;
import java.util.Random;

import org.lwjgl.opengl.GL11;

public class Asteroid {
    private float x, y, vx, vy;
    private float[] points;
    private Random rand = new Random();

    public Asteroid() {
        x = rand.nextFloat() * 800;
        y = rand.nextFloat() * 600;
        vx = (rand.nextFloat() - 0.5f) * 2;
        vy = (rand.nextFloat() - 0.5f) * 2;
        points = new float[16];
        for (int i = 0; i < points.length; i += 2) {
            double angle = Math.PI * 2 * i / points.length;
            float radius = 18 + rand.nextFloat() * 8;
            points[i] = (float) Math.cos(angle) * radius;
            points[i + 1] = (float) Math.sin(angle) * radius;
        }
    }

    public void update() {
        x += vx;
        y += vy;
        int width = com.leandrosnazareth.asteroids_java.Game.width;
        int height = com.leandrosnazareth.asteroids_java.Game.height;
        if (x < 0) x = width;
        if (x > width) x = 0;
        if (y < 0) y = height;
        if (y > height) y = 0;
    }

    public void render() {
        GL11.glPushMatrix();
        GL11.glTranslatef(x, y, 0);
        GL11.glBegin(GL11.GL_POLYGON);
        for (int i = 0; i < points.length; i += 2) {
            GL11.glVertex2f(points[i], points[i + 1]);
        }
        GL11.glEnd();
        GL11.glPopMatrix();
    }
    public float getX() { return x; }
    public float getY() { return y; }
}
