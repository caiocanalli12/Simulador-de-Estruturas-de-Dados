package template;

import br.com.davidbuzatto.jsge.core.engine.EngineFrame;
import static br.com.davidbuzatto.jsge.core.engine.EngineFrame.BLACK;
import br.com.davidbuzatto.jsge.geom.Rectangle;
import br.com.davidbuzatto.jsge.image.Image;
import br.com.davidbuzatto.jsge.imgui.GuiButton;
import br.com.davidbuzatto.jsge.imgui.GuiInputDialog;
import br.com.davidbuzatto.jsge.math.Vector2;
import java.awt.Color;

public class Deque extends EngineFrame {

    private int[] elementos;
    private int next;      // base
    private int top;       // topo
    private int contador;

    private GuiInputDialog inputPush;
    private GuiButton enqueue;
    private GuiButton dequeue;
    private GuiButton push;             //deque = pilha + fila
    private GuiButton pop;

    private Rectangle contorno;
    private Rectangle rec;
    private Color corFundo;

    private boolean inserindoPush = false;
    private boolean inserindoEnqueue = false;

    public Deque() {
        super(800, 450, "Deque", 60, true);
    }

    @Override
    public void create() {

        corFundo = new Color(255, 153, 153);

        elementos = new int[10];
        contador = 0;
        next = 0;
        top = 0;

        push = new GuiButton(150, 350, 100, 50, "Inserir topo", this);
        pop = new GuiButton(300, 350, 100, 50, "Remover topo", this);

        enqueue = new GuiButton(450, 350, 100, 50, "Inserir base", this);
        dequeue = new GuiButton(600, 350, 100, 50, "Remover base", this);

        inputPush = new GuiInputDialog("Inserir número", "", "Cancelar", true, this);

        contorno = new Rectangle(150, 50, 100, 250);
        rec = new Rectangle(contorno.x - 5, contorno.y - 5,
                contorno.width + 10, contorno.height + 10);
    }

    @Override
    public void update(double delta) {

        push.update(delta);
        pop.update(delta);
        enqueue.update(delta);
        dequeue.update(delta);
        inputPush.update(delta);

        
        if (push.isMousePressed()) {
            inserindoPush = true;
            inserindoEnqueue = false;
            inputPush.setText("");
            inputPush.show();
        }

        
        if (enqueue.isMousePressed()) {
            inserindoPush = false;
            inserindoEnqueue = true;
            inputPush.setText("");
            inputPush.show();
        }

        
        if (inputPush.isCloseButtonPressed() || inputPush.isCancelButtonPressed()) {
            inserindoPush = false;
            inserindoEnqueue = false;
            inputPush.hide();
            inputPush.setText("");
        }

        // push/enqueue
        if ((inputPush.isOkButtonPressed() || inputPush.isEnterKeyPressed()) && inputPush.isVisible()) {
            String valor = inputPush.getValue();
            if (valor != null) {
                valor = valor.trim();
                try {
                    int numero = Integer.parseInt(valor);

                    if (contador < elementos.length) {
                        if (inserindoPush) {

                            elementos[contador] = numero;
                            contador++;
                            top = numero;
                            if (contador == 1) {
                                next = numero;
                            }
                        } else if (inserindoEnqueue) {

                            for (int i = contador; i > 0; i--) {
                                elementos[i] = elementos[i - 1];
                            }
                            elementos[0] = numero;
                            contador++;
                            next = elementos[0];
                            top = elementos[contador - 1];
                        }
                        inputPush.hide();
                        inserindoPush = false;
                        inserindoEnqueue = false;
                    } else {
                        inputPush.setText("⚠️ Deque cheio!");
                    }

                } catch (NumberFormatException e) {
                    inputPush.setText("⚠️ Precisa ser um número inteiro");
                }
            }
        }

        // pop
        if (pop.isMousePressed()) {
            if (contador > 0) {
                contador--;
                if (contador > 0) {
                    top = elementos[contador - 1];
                    next = elementos[0];
                } else {
                    top = 0;
                    next = 0;
                }
            } else {
                inputPush.setText("⚠️ Deque vazio!");
                inputPush.show();
            }
        }
        
        //dequeue
        if (dequeue.isMousePressed()) {

            if (contador > 0) {

                for (int i = 0; i < contador - 1; i++) {
                    elementos[i] = elementos[i + 1];
                }
                contador--;

                if (contador > 0) {
                    next = elementos[0];
                    top = elementos[contador - 1];
                } else {
                    next = 0;
                    top = 0;
                }
            } else {

                inputPush.setText("⚠️ Deque vazio!");
                inputPush.show();
            }
        }
    }

    @Override
    public void draw() {

        clearBackground(corFundo);

        push.draw();
        pop.draw();
        enqueue.draw();
        dequeue.draw();
        inputPush.draw();

        drawRectangle(rec, BLACK);
        desenharDeque(contorno, elementos);

        drawText("DEQUE DE 10 ELEMENTOS", 400, 100, 30, BLACK);
        drawText("Caio Canalli\nOrientação e Engine: Prof. Dr. David Buzatto", 10, 430, 10, BLACK);
    }

    private void desenharDeque(Rectangle contorno, int[] array) {
        contorno.draw(this, BLACK);
        double tamanhoElemento = contorno.height / elementos.length;

        //de baixo para cima
        for (int i = 0; i < contador; i++) {
            double yPos = contorno.y + contorno.height - (i + 1) * tamanhoElemento;
            double xPos = contorno.x;

            drawRectangle(new Rectangle(xPos, yPos, contorno.width, tamanhoElemento), BLACK);

            drawText(Integer.toString(elementos[i]),
                    new Vector2(xPos + 10, yPos + (tamanhoElemento / 2) - 5),
                    20, BLACK);
        }

        if (contador > 0) {
            drawText("Base: " + next,
                    new Vector2(contorno.x + contorno.width + 20, contorno.y + contorno.height - 20),
                    20, BLACK);

            drawText("Topo: " + top,
                    new Vector2(contorno.x + contorno.width + 20, contorno.y + 20),
                    20, BLACK);
        }
    }

    public static void main(String[] args) {
        new Deque();
    }
}
