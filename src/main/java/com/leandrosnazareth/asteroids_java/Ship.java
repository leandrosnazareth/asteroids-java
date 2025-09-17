package com.leandrosnazareth.asteroids_java;
import org.lwjgl.opengl.GL11;

public class Ship {
    private float x = 400, y = 300, angle = 0;
    private float vx = 0, vy = 0;

    public void update() {
        x += vx;
        y += vy;
        // Atrito
        vx *= 0.99f;
        vy *= 0.99f;
        // Wrap around
        if (x < 0) x = 800;
        if (x > 800) x = 0;
        if (y < 0) y = 600;
        if (y > 600) y = 0;
    }

    public void rotate(float delta) {
        angle += delta;
    }

    public void thrust() {
        vx += (float) Math.cos(angle) * 0.05f;
        vy += (float) Math.sin(angle) * 0.05f;
    }

    public void reverse() {
        vx -= (float) Math.cos(angle) * 0.05f;
        vy -= (float) Math.sin(angle) * 0.05f;
    }

    public float getX() { return x; }
    public float getY() { return y; }
    public float getAngle() { return angle; }

    public void render() {
        GL11.glPushMatrix();
        GL11.glTranslatef(x, y, 0);
        GL11.glRotatef((float) Math.toDegrees(angle) - 90, 0, 0, 1);

        // Triângulo preenchido
        GL11.glBegin(GL11.GL_TRIANGLES);
        GL11.glVertex2f(0, 20);   // Ponta (bico)
        GL11.glVertex2f(-15, -15); // Base esquerda
        GL11.glVertex2f(15, -15);  // Base direita
        GL11.glEnd();

        // Contorno branco
        GL11.glColor3f(1, 1, 1);
        GL11.glBegin(GL11.GL_LINE_LOOP);
        GL11.glVertex2f(0, 20);
        GL11.glVertex2f(-15, -15);
        GL11.glVertex2f(15, -15);
        GL11.glEnd();

        GL11.glPopMatrix();
    }
}
