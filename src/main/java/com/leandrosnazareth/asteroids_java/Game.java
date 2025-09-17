package com.leandrosnazareth.asteroids_java;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

import org.lwjgl.glfw.GLFW;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL11;

public class Game {
    private long window;
    private Ship ship;
    private List<Asteroid> asteroids;
    private List<Bullet> bullets;
    private int score = 0;
    private int shootCooldown = 0;
    public static int width = 800;
    public static int height = 600;

    public void run() {
        init();
        loop();
        score = 0; // Zera o placar ao finalizar
        GLFW.glfwTerminate();
    }

    private void init() {
        String os = System.getProperty("os.name").toLowerCase();
        System.out.println("Detected OS: " + os);
        GLFW.glfwInit();
        window = GLFW.glfwCreateWindow(800, 600, "Asteroids", 0, 0);
        GLFW.glfwMakeContextCurrent(window);
        GL.createCapabilities();
        GL11.glViewport(0, 0, 800, 600);
        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glLoadIdentity();
        GL11.glOrtho(0, 800, 0, 600, -1, 1);
        GL11.glMatrixMode(GL11.GL_MODELVIEW);
        GL11.glClearColor(0, 0, 0, 1); // Fundo preto
        ship = new Ship();
        asteroids = new ArrayList<>();
        bullets = new ArrayList<>();
        // Adicione asteroides iniciais
        for (int i = 0; i < 5; i++) {
            asteroids.add(new Asteroid());
        }
    }

    private void loop() {
        while (!GLFW.glfwWindowShouldClose(window)) {
            // Atualiza tamanho da janela
            int[] fbWidth = new int[1];
            int[] fbHeight = new int[1];
            GLFW.glfwGetFramebufferSize(window, fbWidth, fbHeight);
            width = fbWidth[0];
            height = fbHeight[0];

            // Sempre atualiza viewport e projeção
            GL11.glViewport(0, 0, width, height);
            GL11.glMatrixMode(GL11.GL_PROJECTION);
            GL11.glLoadIdentity();
            GL11.glOrtho(0, width, 0, height, -1, 1);
            GL11.glMatrixMode(GL11.GL_MODELVIEW);

            GL11.glClear(GL11.GL_COLOR_BUFFER_BIT);
            update();
            render();
            GLFW.glfwSwapBuffers(window);
            GLFW.glfwPollEvents();
        }
        score = 0; // Zera o placar ao fechar a janela
    }

    private void update() {
        // Polling de teclas para ações contínuas
        if (GLFW.glfwGetKey(window, GLFW.GLFW_KEY_LEFT) == GLFW.GLFW_PRESS) ship.rotate(0.05f);
        if (GLFW.glfwGetKey(window, GLFW.GLFW_KEY_RIGHT) == GLFW.GLFW_PRESS) ship.rotate(-0.05f);
        if (GLFW.glfwGetKey(window, GLFW.GLFW_KEY_UP) == GLFW.GLFW_PRESS) ship.thrust();
        if (GLFW.glfwGetKey(window, GLFW.GLFW_KEY_DOWN) == GLFW.GLFW_PRESS) ship.reverse();
        if (shootCooldown > 0) shootCooldown--;
        if (GLFW.glfwGetKey(window, GLFW.GLFW_KEY_SPACE) == GLFW.GLFW_PRESS && shootCooldown == 0) {
            bullets.add(new Bullet(ship.getX(), ship.getY(), ship.getAngle()));
            shootCooldown = 10; // Cooldown de 10 frames
        }
        ship.update();
        for (Asteroid a : asteroids) a.update();
        for (Bullet b : bullets) b.update();
        // Colisões
        Iterator<Asteroid> asteroidIter = asteroids.iterator();
        while (asteroidIter.hasNext()) {
            Asteroid a = asteroidIter.next();
            Iterator<Bullet> bulletIter = bullets.iterator();
            while (bulletIter.hasNext()) {
                Bullet b = bulletIter.next();
                if (Math.abs(a.getX() - b.getX()) < 20 && Math.abs(a.getY() - b.getY()) < 20) {
                    asteroidIter.remove();
                    bulletIter.remove();
                    score += 10;
                    break;
                }
            }
        }
        // Colisão nave x asteroide
        for (Asteroid a : asteroids) {
            if (Math.abs(a.getX() - ship.getX()) < 20 && Math.abs(a.getY() - ship.getY()) < 20) {
                score = 0; // Zera o placar ao bater
                // Adicione aqui a lógica para o que acontece quando a nave colide com um asteroide
            }
        }
        // Adicione novos asteroides se necessário
        if (asteroids.isEmpty()) {
            for (int i = 0; i < 5; i++) asteroids.add(new Asteroid());
        }
    }

    private void render() {
        // Nave azul
        GL11.glColor3f(0.2f, 0.6f, 1.0f);
        ship.render();

        // Asteroides cinza
        GL11.glColor3f(0.7f, 0.7f, 0.7f);
        for (Asteroid a : asteroids) a.render();

        // Tiros vermelhos
        GL11.glColor3f(1.0f, 0.2f, 0.2f);
        for (Bullet b : bullets) b.render();

        // Placar - exibe "Score: X"
        GL11.glPushMatrix();
        GL11.glLoadIdentity();
        GL11.glColor3f(1, 1, 0);
        drawScore(30, height - 60, "Score: " + score);
        GL11.glPopMatrix();
    }

    // Método simples para desenhar texto usando bitmap (apenas números/letras básicas)
    private void drawScore(int x, int y, String text) {
        GL11.glRasterPos2i(x, y);
        for (char c : text.toCharArray()) {
            drawCharOrDigit(c);
        }
    }

    // Desenha quadrados para letras e dígitos
    private void drawCharOrDigit(char c) {
        if (Character.isDigit(c) || Character.isLetter(c) || c == ':' || c == ' ') {
            GL11.glBegin(GL11.GL_QUADS);
            GL11.glVertex2f(0, 0);
            GL11.glVertex2f(16, 0);
            GL11.glVertex2f(16, 24);
            GL11.glVertex2f(0, 24);
            GL11.glEnd();
        }
        GL11.glTranslatef(18, 0, 0); // Avança para próximo caractere
    }
}
