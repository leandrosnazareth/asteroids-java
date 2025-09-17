package com.leandrosnazareth.asteroids_java;
import java.util.Random;

import org.lwjgl.opengl.GL11;

public class Asteroid {
    private float x, y, vx, vy;
    private Random rand = new Random();

    public Asteroid() {
        x = rand.nextFloat() * 800;
        y = rand.nextFloat() * 600;
        vx = (rand.nextFloat() - 0.5f) * 2;
        vy = (rand.nextFloat() - 0.5f) * 2;
    }

    public void update() {
        x += vx;
        y += vy;
        // Wrap around screen
        if (x < 0) x = 800;
        if (x > 800) x = 0;
        if (y < 0) y = 600;
        if (y > 600) y = 0;
    }

    public void render() {
        GL11.glBegin(GL11.GL_QUADS);
        GL11.glVertex2f(x - 20, y - 20);
        GL11.glVertex2f(x + 20, y - 20);
        GL11.glVertex2f(x + 20, y + 20);
        GL11.glVertex2f(x - 20, y + 20);
        GL11.glEnd();
    }
    public float getX() { return x; }
    public float getY() { return y; }
}
