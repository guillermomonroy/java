
package pokemonbatallaconcluida5;


import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JPanel;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Random;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class BatallaPokemon extends JPanel implements Runnable {

    private Pikachu pikachu;
    private Squirtle squirtle;
    private boolean enBatalla = true;
    private boolean esTurnoJugador = true;
    private int vidaPikachu = 100;
    private int vidaSquirtle = 100;
    private Random random = new Random();

    public BatallaPokemon() {
        pikachu = new Pikachu(100, 100);
        squirtle = new Squirtle(300, 100);
        Thread thread = new Thread(this);
        thread.start();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        pikachu.dibujar(g2d);
        squirtle.dibujar(g2d);
        g2d.setColor(Color.BLACK);
        g2d.drawString("Vida Pikachu: " + vidaPikachu, 10, 20);
        g2d.drawString("Vida Squirtle: " + vidaSquirtle, 10, 40);
    }

    @Override
    public void run() {
        while (enBatalla) {
            if (esTurnoJugador) {
                // Turno del jugador
                System.out.println("Turno del jugador. Presione 'A' para atacar con Pikachu.");
                // Simulamos la entrada del jugador
                if (random.nextBoolean()) {
                    atacarConPikachu();
                }
            } else {
                // Turno de la computadora
                System.out.println("Turno de la computadora.");
                atacarConSquirtle();
            }
            esTurnoJugador = !esTurnoJugador;
            repaint();
            try {
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
            if (vidaPikachu <= 0 || vidaSquirtle <= 0) {
                enBatalla = false;
                if (vidaPikachu > 0) {
                    System.out.println("Ganador: Pikachu");
                } else {
                    System.out.println("Ganador: Squirtle");
                }
            }
        }
    }

    private void atacarConPikachu() {
        vidaSquirtle -= 20;
        System.out.println("Pikachu ataca a Squirtle con un rayo eléctrico.");
    }

    private void atacarConSquirtle() {
        vidaPikachu -= 20;
        System.out.println("Squirtle ataca a Pikachu con un chorro de agua.");
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Batalla Pokémon");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new BatallaPokemon());
        frame.setSize(800, 600);
        frame.setVisible(true);
    }
}

class Pikachu {

    private int x;
    private int y;

    public Pikachu(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void dibujar(Graphics2D g2d) {
        g2d.setColor(Color.YELLOW);
        g2d.fillOval(x, y, 50, 50);
    }
}

class Squirtle {

    private int x;
    private int y;

    public Squirtle(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void dibujar(Graphics2D g2d) {
        g2d.setColor(Color.BLUE);
        g2d.fillOval(x, y, 50, 50);
    }
}


